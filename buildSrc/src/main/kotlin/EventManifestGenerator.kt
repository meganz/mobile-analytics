package src.main.kotlin

import org.gradle.api.GradleException
import org.gradle.process.ExecOperations
import java.io.ByteArrayOutputStream
import java.io.File
import java.nio.file.Files

/**
 * Generates the event manifest of the event sources of other commits with the processor and build
 * scripts of HEAD.
 *
 * Only [eventSourceDir] is taken from the other commit, in a temporary git worktree of HEAD. Then a
 * difference between two manifests comes only from the event declarations, a commit from before
 * the manifest existed can also be used, and no build logic of the other commit runs.
 *
 * @property execOperations runs git and Gradle
 * @property repositoryDir root of the git repository
 * @property eventSourceDir source directory to take from the other commit
 * @property manifestFile manifest that [generateTaskPath] writes, as a path in [repositoryDir]
 * @property generateTaskPath Gradle task path that runs the event processor
 */
class EventManifestGenerator(
    private val execOperations: ExecOperations,
    private val repositoryDir: File,
    private val eventSourceDir: File,
    private val manifestFile: File,
    private val generateTaskPath: String,
) {

    /**
     * Generates the manifest for each commit in one temporary worktree, so that the nested Gradle
     * build compiles buildSrc and the processor only once
     *
     * @param commits commits whose [eventSourceDir] is used
     * @return the result for each commit, in the order of [commits]
     */
    fun generate(commits: List<String>): List<ManifestResult> {
        val worktree = Files.createTempDirectory("event-manifest").toFile()
        val sources = eventSourceDir.relativeTo(repositoryDir).path
        try {
            gitOrFail(repositoryDir, "worktree", "add", "--detach", worktree.path, "HEAD")
            File(repositoryDir, "local.properties").takeIf { it.exists() }
                ?.copyTo(File(worktree, "local.properties"))
            val manifest = File(worktree, manifestFile.relativeTo(repositoryDir).path)
            return commits.map { commit ->
                File(worktree, sources).deleteRecursively()
                gitOrFail(worktree, "checkout", commit, "--", sources)
                manifest.delete()

                val output = ByteArrayOutputStream()
                val result = execOperations.exec {
                    workingDir = worktree
                    commandLine = listOf("./gradlew", "--console=plain", "-q", generateTaskPath)
                    standardOutput = output
                    errorOutput = output
                    isIgnoreExitValue = true
                }
                if (result.exitValue == 0 && manifest.exists()) {
                    ManifestResult.Generated(manifest.readText())
                } else {
                    ManifestResult.Failed(output.toString().takeLast(4_000))
                }
            }
        } finally {
            execOperations.git(repositoryDir, "worktree", "remove", "--force", worktree.path)
            worktree.deleteRecursively()
        }
    }

    private fun gitOrFail(dir: File, vararg args: String): String =
        execOperations.git(dir, *args) ?: throw GradleException("git ${args.joinToString(" ")} failed in $dir")
}

/**
 * Result of [EventManifestGenerator.generate] for one commit
 */
sealed interface ManifestResult {

    /** @property json the manifest */
    data class Generated(val json: String) : ManifestResult

    /** @property log the end of the Gradle output */
    data class Failed(val log: String) : ManifestResult
}

/**
 * Runs git in [dir]
 *
 * @return the trimmed standard output, or null if git fails
 */
fun ExecOperations.git(dir: File, vararg args: String): String? = gitRaw(dir, *args)?.trim()

/**
 * Runs git in [dir]
 *
 * @return the standard output as it is, or null if git fails
 */
fun ExecOperations.gitRaw(dir: File, vararg args: String): String? {
    val output = ByteArrayOutputStream()
    val result = exec {
        workingDir = dir
        commandLine = listOf("git") + args
        standardOutput = output
        errorOutput = ByteArrayOutputStream()
        isIgnoreExitValue = true
    }
    return if (result.exitValue == 0) output.toString(Charsets.UTF_8) else null
}
