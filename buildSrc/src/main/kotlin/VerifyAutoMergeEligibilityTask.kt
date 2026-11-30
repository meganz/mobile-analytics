package src.main.kotlin

import groovy.json.JsonOutput
import groovy.json.JsonSlurper
import org.gradle.api.DefaultTask
import org.gradle.api.GradleException
import org.gradle.api.file.DirectoryProperty
import org.gradle.api.file.RegularFileProperty
import org.gradle.api.provider.Property
import org.gradle.api.tasks.Input
import org.gradle.api.tasks.Internal
import org.gradle.api.tasks.OutputFile
import org.gradle.api.tasks.TaskAction
import org.gradle.process.ExecOperations
import java.io.File
import javax.inject.Inject

/**
 * Decides whether the merge request commit [mrSha] may be merged into [baselineRef] without a human
 * reviewer, with the rules in `AutoMergeEligibility.kt`. The rules run in order and the first rule
 * that fails decides the result.
 *
 * The task must run from a trusted checkout of the baseline. The merge request commit is only read
 * as git data, and its event sources are processed with the processor and build scripts of HEAD in
 * a temporary worktree. The file allowlist runs before anything of the merge request is built.
 *
 * The task writes:
 * - [reportFile]: `{eligible, reasons, addedEvents}`
 * - [diffFile]: the merge request diff without the identifier JSON files, for the code review
 * - [contextFile]: the existing events that the code review compares the added events with
 *
 * An ineligible merge request is a normal result, so the task fails only when it cannot decide.
 */
abstract class VerifyAutoMergeEligibilityTask : DefaultTask() {

    /** Root of the git repository. */
    @get:Internal
    abstract val repositoryDir: DirectoryProperty

    /** Source directory that holds the event declarations and the identifier JSON files. */
    @get:Internal
    abstract val eventSourceDir: DirectoryProperty

    /** Manifest that [generateTaskPath] writes. */
    @get:Internal
    abstract val manifestFile: RegularFileProperty

    /** Gradle task path that runs the event processor and writes [manifestFile]. */
    @get:Input
    abstract val generateTaskPath: Property<String>

    @get:Input
    abstract val baselineRef: Property<String>

    /** Head commit of the merge request. */
    @get:Input
    abstract val mrSha: Property<String>

    @get:OutputFile
    abstract val reportFile: RegularFileProperty

    @get:OutputFile
    abstract val diffFile: RegularFileProperty

    @get:OutputFile
    abstract val contextFile: RegularFileProperty

    @get:Inject
    abstract val execOperations: ExecOperations

    init {
        group = "verification"
        description = "Decides whether a merge request that only adds events may be merged without a human reviewer"
        baselineRef.convention("origin/main")
        // The result depends on git history, so never treat it as up to date.
        outputs.upToDateWhen { false }
    }

    @TaskAction
    fun verify() {
        val repo = repositoryDir.get().asFile
        listOf(reportFile, diffFile, contextFile).forEach { it.get().asFile.delete() }
        val base = resolveCommit(repo, baselineRef.get())
        val sha = resolveCommit(repo, mrSha.orNull ?: throw GradleException("Set -PautoMergeMrSha=<sha>"))

        val files = parseNameStatus(gitOrFail(repo, "diff", "--name-status", "--find-renames", "$base...$sha"))
        val patch = execOperations.gitRaw(repo, "diff", "--no-color", "--no-ext-diff", "$base...$sha")
            ?: throw GradleException("Cannot diff $base...$sha")
        // The identifier JSON files are single lines that the gate checks, so the review only reads the declarations.
        val reviewPatch = execOperations.gitRaw(
            repo, "diff", "--no-color", "--no-ext-diff", "$base...$sha", "--", ".", ":(exclude)*.json",
        ) ?: throw GradleException("Cannot diff $base...$sha")
        write(diffFile, reviewPatch)

        val result = evaluate(repo, base, sha, files, patch)
        val report = mapOf(
            "eligible" to result.eligible,
            "reasons" to result.reasons,
            "addedEvents" to result.addedEvents.map { it.toMap() },
            "baselineRef" to baselineRef.get(),
            "baselineCommit" to base,
            "mrSha" to sha,
        )
        write(reportFile, JsonOutput.prettyPrint(JsonOutput.toJson(report)) + "\n")

        if (result.eligible) {
            logger.lifecycle("Eligible for auto-merge, adds:\n" + result.addedEvents.joinToString("\n") { "  ${it.type} ${it.name}" })
        } else {
            logger.lifecycle("Not eligible for auto-merge:\n" + result.reasons.joinToString("\n") { "  $it" })
        }
    }

    private fun evaluate(repo: File, base: String, sha: String, files: List<ChangedFile>, patch: String): EligibilityResult {
        fun ineligible(reasons: List<String>, added: List<AddedEvent> = emptyList()) =
            EligibilityResult(eligible = false, reasons = reasons, addedEvents = added)

        checkFileAllowlist(files).ifNotEmpty { return ineligible(it) }

        checkUpToDate(gitOrFail(repo, "merge-base", base, sha), base).ifNotEmpty { return ineligible(it) }

        checkCommitMessages(commits(repo, base, sha)).ifNotEmpty { return ineligible(it) }

        val idFiles = files.map { it.paths.single() }.filter { it.endsWith(".json") }
        val idChanges = idFiles.map { path ->
            val before = readIds(repo, base, path)
            val after = readIds(repo, sha, path)
            if (before == null || after == null) return ineligible(listOf("$path is not a valid identifier JSON file"))
            EventIdFileChange(path.substringAfterLast('/'), before, after)
        }
        checkEventIdFiles(idChanges, addedEventSourceLines(patch)).ifNotEmpty { return ineligible(it) }

        val generator = EventManifestGenerator(
            execOperations = execOperations,
            repositoryDir = repo,
            eventSourceDir = eventSourceDir.get().asFile,
            manifestFile = manifestFile.get().asFile,
            generateTaskPath = generateTaskPath.get(),
        )
        val (baseResult, mrResult) = generator.generate(listOf(base, sha))
        val baseline = when (baseResult) {
            is ManifestResult.Generated -> parseEventManifest(baseResult.json)
            is ManifestResult.Failed -> throw GradleException("Cannot generate the event manifest of $base:\n${baseResult.log}")
        }
        val current = when (mrResult) {
            is ManifestResult.Generated -> parseEventManifest(mrResult.json)
            is ManifestResult.Failed -> return ineligible(listOf("Cannot generate the event manifest of the merge request:\n${mrResult.log}"))
        }
        val diff = compareEventManifests(baseline, current)
        val manifestIds = diff.added.associateWith { (current.getValue(it)["id"] as Number).toInt() }
        val added = diff.added.map { addedEvent(it, manifestIds.getValue(it)) }

        val types = touchedEventTypes(files, baseline.keys.map { it.type }.toSet()) + diff.added.map { it.type }
        write(contextFile, buildReviewContext(baseline, current.filterKeys { it in diff.added }, types))

        val committedIds = diff.added.map { it.type }.distinct().associateWith { type ->
            readIds(repo, sha, "${eventSourceDir.get().asFile.relativeTo(repo).path}/resources/$type.json").orEmpty()
        }
        checkManifestDiff(diff, committedIds, manifestIds).ifNotEmpty { return ineligible(it, added) }

        checkLimits(added.size, countDiffLines(patch)).ifNotEmpty { return ineligible(it, added) }

        return EligibilityResult(eligible = true, reasons = emptyList(), addedEvents = added)
    }

    private fun commits(repo: File, base: String, sha: String): List<CommitInfo> =
        gitOrFail(repo, "log", "--format=%H%x1f%s%x1f%B%x1e", "$base..$sha")
            .split('\u001e')
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .map { record -> record.split('\u001f').let { CommitInfo(it[0], it[1], it[2]) } }

    private fun readIds(repo: File, commit: String, path: String): Map<String, Int>? {
        val json = execOperations.git(repo, "show", "$commit:$path") ?: return null
        return runCatching {
            (JsonSlurper().parseText(json) as Map<*, *>).entries
                .associate { (name, id) -> name.toString() to (id as Number).toInt() }
        }.getOrNull()
    }

    private fun resolveCommit(repo: File, ref: String): String =
        execOperations.git(repo, "rev-parse", "--verify", "$ref^{commit}")
            ?: throw GradleException("Cannot resolve '$ref'. Fetch it first, e.g. `git fetch origin $ref`.")

    private fun gitOrFail(dir: File, vararg args: String): String =
        execOperations.git(dir, *args) ?: throw GradleException("git ${args.joinToString(" ")} failed in $dir")

    private fun write(file: RegularFileProperty, text: String) {
        file.get().asFile.apply {
            parentFile.mkdirs()
            writeText(text)
        }
    }

    private inline fun List<String>.ifNotEmpty(block: (List<String>) -> Unit) {
        if (isNotEmpty()) block(this)
    }
}
