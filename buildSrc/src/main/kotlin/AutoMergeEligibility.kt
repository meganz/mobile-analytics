package src.main.kotlin

/**
 * Rules that decide whether a merge request may be merged without a human reviewer.
 *
 * Each check returns the reasons why the merge request is not eligible, or an empty list. The
 * checks only allow merge requests that add new events. Every merge to main is a release, and an
 * event ID is reserved for good once it is published, so anything else goes to a human.
 */

/** Events that one merge request can add before it goes to a human. */
const val MAX_ADDED_EVENTS = 40

/** Lines of the merge request diff that one merge request can have before it goes to a human. */
const val MAX_DIFF_LINES = 1_500

/** Platform base of the event IDs that Android sends. */
const val ANDROID_ID_BASE = 300_000

/** Platform base of the event IDs that iOS sends. */
const val IOS_ID_BASE = 400_000

/** Commit message marker that allows events to be removed from the identifier JSON files. */
const val ALLOW_EVENT_ID_REMOVAL = "[allow-event-id-removal]"

/**
 * Merge request and commit titles must start with a Jira key followed by a space, or by a colon and
 * a space, because iOS titles use the colon form.
 */
val JIRA_TITLE = Regex("""^[A-Z][A-Z0-9]*-\d+:? """)

/**
 * Offset of each event type in the sent event ID. The values are fixed by the event types in
 * analytics-core. Legacy events are not listed because they have no offset.
 */
val EVENT_TYPE_OFFSETS = mapOf(
    "ScreenViewEvent" to 0,
    "TabSelectedEvent" to 1_000,
    "ButtonPressEvent" to 2_000,
    "DialogDisplayedEvent" to 3_000,
    "NavigationEvent" to 4_000,
    "MenuItemEvent" to 5_000,
    "NotificationEvent" to 6_000,
    "GeneralEvent" to 7_000,
    "ItemSelectedEvent" to 8_000,
    "GestureEvent" to 9_000,
)

/**
 * One line of `git diff --name-status`
 *
 * @property status the status letter, followed by the similarity for a rename or a copy
 * @property paths one path, or the old and the new path for a rename or a copy
 */
data class ChangedFile(val status: String, val paths: List<String>)

/**
 * A commit of the merge request
 *
 * @property sha commit hash
 * @property title first line of the message
 * @property message full message
 */
data class CommitInfo(val sha: String, val title: String, val message: String)

/**
 * One identifier JSON file that the merge request changes
 *
 * @property fileName name of the file, which is the event type followed by `.json`
 * @property before IDs by event name in the baseline
 * @property after IDs by event name in the merge request
 */
data class EventIdFileChange(val fileName: String, val before: Map<String, Int>, val after: Map<String, Int>)

/**
 * An event that the merge request adds
 *
 * @property name event name
 * @property type simple name of the event annotation
 * @property index index in the identifier JSON file
 * @property androidId event ID that Android sends, or null if the type has no offset
 * @property iosId event ID that iOS sends, or null if the type has no offset
 */
data class AddedEvent(val name: String, val type: String, val index: Int, val androidId: Int?, val iosId: Int?) {
    internal fun toMap() = mapOf(
        "name" to name,
        "type" to type,
        "index" to index,
        "androidId" to androidId,
        "iosId" to iosId,
    )
}

/**
 * Result of the gate
 *
 * @property eligible true when every rule passed
 * @property reasons why the merge request is not eligible, from the first rule that failed
 * @property addedEvents events that the merge request adds, if the gate got as far as the manifests
 */
data class EligibilityResult(val eligible: Boolean, val reasons: List<String>, val addedEvents: List<AddedEvent>)

/**
 * Parses the output of `git diff --name-status`
 */
fun parseNameStatus(output: String): List<ChangedFile> = output.lines()
    .filter { it.isNotBlank() }
    .map { line -> line.split('\t').let { ChangedFile(it.first(), it.drop(1)) } }

/**
 * Rule 1: the merge request only modifies event declaration files and identifier JSON files. A new,
 * deleted or renamed file, or any other path, can change the build, the processor or the CI.
 */
fun checkFileAllowlist(files: List<ChangedFile>): List<String> {
    if (files.isEmpty()) return listOf("The merge request changes no files")
    return files.mapNotNull { file ->
        val path = file.paths.joinToString(" -> ")
        when {
            file.status != "M" -> "$path: only modified files are allowed, but the status is ${file.status}"
            !EVENT_SOURCE_FILE.matches(path) && !EVENT_ID_FILE.matches(path) ->
                "$path: only event declaration files and identifier JSON files are allowed"

            else -> null
        }
    }
}

/**
 * Rule 2: the merge request is based on the tip of the baseline. The IDs of a merge request that is
 * behind can collide with IDs that were added to the baseline after it branched.
 */
fun checkUpToDate(mergeBase: String, baselineTip: String): List<String> =
    if (mergeBase == baselineTip) {
        emptyList()
    } else {
        listOf("The merge request is not based on the tip of the baseline ($baselineTip), rebase it first")
    }

/**
 * Rule 3: no commit unlocks a check, and every commit title starts with a Jira key. Without squash,
 * every commit title lands on main, so each one must name its ticket.
 */
fun checkCommitMessages(commits: List<CommitInfo>): List<String> {
    if (commits.isEmpty()) return listOf("The merge request has no commits")
    return commits.flatMap { commit ->
        val short = commit.sha.take(8)
        listOfNotNull(
            "Commit $short contains the event ID removal marker".takeIf { ALLOW_EVENT_ID_REMOVAL in commit.message },
            "Commit $short contains the event API change marker".takeIf { isEventApiChangeAllowed(commit.message) },
            "Commit $short title does not start with a Jira key: ${commit.title}"
                .takeUnless { JIRA_TITLE.containsMatchIn(commit.title) },
        )
    }
}

/**
 * Lists the lines that [patch] adds to event declaration files
 *
 * @param patch output of `git diff`
 */
fun addedEventSourceLines(patch: String): List<String> {
    var inEventSource = false
    val lines = mutableListOf<String>()
    patch.lineSequence().forEach { line ->
        when {
            line.startsWith("diff --git ") -> inEventSource = false
            line.startsWith("+++ ") -> inEventSource = EVENT_SOURCE_FILE.matches(line.removePrefix("+++ b/"))
            inEventSource && line.startsWith("+") -> lines += line.substring(1)
        }
    }
    return lines
}

/**
 * Rule 4: the identifier JSON files only get new entries, each new ID is a generated ID, the legacy
 * file does not change, and no added line excludes an event or declares a legacy event. A legacy
 * event has a fixed ID that the range check does not cover, and an excluded event has no manifest
 * entry that the manifest check can see.
 *
 * @param changes the identifier JSON files that the merge request changes
 * @param addedSourceLines lines that the merge request adds to event declaration files
 */
fun checkEventIdFiles(changes: List<EventIdFileChange>, addedSourceLines: List<String>): List<String> {
    val reasons = mutableListOf<String>()
    changes.forEach { change ->
        if (change.fileName == LEGACY_ID_FILE) {
            if (change.before != change.after) reasons += "$LEGACY_ID_FILE must not change"
            return@forEach
        }
        // Declarations are checked against the manifest in rule 5, so every new key counts as declared here.
        val result = checkEventIds(change.fileName, change.before, change.after, change.after.keys)
        reasons += result.errors + result.removals
    }
    addedSourceLines.filter { EXCLUDED_OR_LEGACY.containsMatchIn(it) }.forEach { line ->
        reasons += "An added line uses @Exclude or @LegacyEvent: ${line.trim()}"
    }
    return reasons
}

/**
 * Rule 5: the manifest of the merge request only adds events, and each added event has the ID
 * that the merge request commits.
 *
 * @param diff difference from the baseline manifest to the manifest of the merge request
 * @param committedIds IDs by event name of each type, from the identifier JSON files of the merge request
 * @param manifestIds ID of each added event in the manifest of the merge request
 */
fun checkManifestDiff(
    diff: EventApiDiff,
    committedIds: Map<String, Map<String, Int>>,
    manifestIds: Map<EventKey, Int>,
): List<String> {
    if (diff.hasBreakingChanges) return describeBreakingChanges(diff).lines()
    if (diff.added.isEmpty()) return listOf("The merge request adds no events")
    return diff.added.mapNotNull { key ->
        val committed = committedIds[key.type]?.get(key.name)
        val generated = manifestIds[key]
        when {
            key.type !in EVENT_TYPE_OFFSETS -> "$key: only events of a generated type can be added"
            committed == null -> "$key: the merge request does not commit its ID in ${key.type}.json"
            committed != generated -> "$key: the committed ID $committed is not the generated ID $generated"
            else -> null
        }
    }
}

/**
 * Rule 6: a large batch goes to a human, because the review is less reliable on a long diff
 */
fun checkLimits(addedEvents: Int, diffLines: Int): List<String> = listOfNotNull(
    "The merge request adds $addedEvents events, more than $MAX_ADDED_EVENTS"
        .takeIf { addedEvents > MAX_ADDED_EVENTS },
    "The merge request diff has $diffLines lines, more than $MAX_DIFF_LINES"
        .takeIf { diffLines > MAX_DIFF_LINES },
)

/**
 * Counts the lines of a `git diff` output
 */
fun countDiffLines(patch: String): Int = patch.lineSequence().count { it.isNotEmpty() }

/**
 * Event ID that a platform sends for an event of the MEGA app, whose app identifier is 0
 *
 * @param platformBase [ANDROID_ID_BASE] or [IOS_ID_BASE]
 * @return the ID, or null if [type] has no offset
 */
fun wireEventId(platformBase: Int, type: String, index: Int): Int? =
    EVENT_TYPE_OFFSETS[type]?.let { platformBase + it + index }

/**
 * Creates an [AddedEvent] with its sent event IDs
 */
fun addedEvent(key: EventKey, index: Int) = AddedEvent(
    name = key.name,
    type = key.type,
    index = index,
    androidId = wireEventId(ANDROID_ID_BASE, key.type, index),
    iosId = wireEventId(IOS_ID_BASE, key.type, index),
)

/**
 * Returns the event types of the event declaration files and identifier JSON files in [files]
 *
 * @param knownTypes event types in the manifest, because a declaration file name does not always
 * match its type
 */
fun touchedEventTypes(files: List<ChangedFile>, knownTypes: Set<String>): Set<String> =
    files.flatMap { it.paths }
        .map { it.substringAfterLast('/') }
        .mapNotNull { name ->
            when {
                name.endsWith("Events.kt") -> name.removeSuffix("s.kt")
                name.endsWith(".json") -> name.removeSuffix(".json")
                else -> null
            }
        }
        .filter { it in knownTypes }
        .toSet()

/**
 * Writes the existing events that the reviewer compares the added events with, to find duplicates
 * and names that do not match their neighbours. The events most related to the added events come
 * first, and the list stops at [maxEvents] events or [maxChars] characters so that the review
 * prompt stays small.
 *
 * @param baseline manifest of the baseline
 * @param added fields of each added event, from the manifest of the merge request
 * @param types event types to list
 */
fun buildReviewContext(
    baseline: Map<EventKey, Map<String, Any?>>,
    added: Map<EventKey, Map<String, Any?>>,
    types: Set<String>,
    maxEvents: Int = 300,
    maxChars: Int = 40_000,
): String {
    val addedArguments = added.values.flatMap { arguments(it).entries.map { (k, v) -> k to v } }.toSet()
    val addedWords = added.keys.map { nameWords(it.name) }
    val candidates = baseline.filterKeys { it.type in types }
    val ranked = candidates.entries
        .map { (key, fields) ->
            val sharedArguments = arguments(fields).entries.count { (k, v) -> (k to v) in addedArguments }
            val sharedWords = addedWords.maxOfOrNull { (it intersect nameWords(key.name)).size } ?: 0
            Triple(key, fields, sharedArguments * 10 + sharedWords)
        }
        .sortedWith(compareByDescending<Triple<EventKey, Map<String, Any?>, Int>> { it.third }.thenBy { it.first })

    val header = buildString {
        appendLine("# Existing events")
        appendLine()
        appendLine(
            "The baseline has ${candidates.size} events of the types that this merge request touches " +
                "(${types.sorted().joinToString().ifEmpty { "none" }}). The events most related to the " +
                "added events come first, by shared annotation arguments and shared words in the name."
        )
        appendLine()
    }
    val body = StringBuilder()
    var listed = 0
    for ((key, fields, _) in ranked) {
        val line = describeEvent(key, fields) + "\n"
        if (listed == maxEvents || header.length + body.length + line.length > maxChars) break
        body.append(line)
        listed++
    }
    val footer = if (listed < ranked.size) "\n${ranked.size - listed} less related events are not listed.\n" else ""
    return header + body + footer
}

private fun describeEvent(key: EventKey, fields: Map<String, Any?>): String {
    val details = arguments(fields).entries.map { (k, v) -> "$k=\"$v\"" } +
        (fields["parameters"] as? List<*>).orEmpty().map { p -> "param ${(p as Map<*, *>)["name"]}: ${p["type"]}" } +
        (fields["staticValues"] as? Map<*, *>).orEmpty().map { (k, v) -> "static $k=\"$v\"" }
    return "- ${key.type} ${key.name}" + if (details.isEmpty()) "" else ": " + details.joinToString(", ")
}

private fun arguments(fields: Map<String, Any?>): Map<String, String> =
    (fields["annotationArguments"] as? Map<*, *>).orEmpty().entries
        .associate { (k, v) -> k.toString() to v.toString() }
        .toSortedMap()

private fun nameWords(name: String): Set<String> =
    Regex("""[A-Z]+(?![a-z])|[A-Z]?[a-z0-9]+""").findAll(name).map { it.value.lowercase() }
        .filter { it.length >= 3 && it !in GENERIC_NAME_WORDS }
        .toSet()

private val EVENT_SOURCE_FILE =
    Regex("""shared/src/commonMain/kotlin/mega/privacy/mobile/analytics/event/[A-Za-z0-9_]+Events\.kt""")
private val EVENT_ID_FILE = Regex("""shared/src/commonMain/resources/[A-Za-z0-9_]+\.json""")
private val EXCLUDED_OR_LEGACY = Regex("""\b(Exclude|LegacyEvent)\b""")
private const val LEGACY_ID_FILE = "LegacyEvent.json"
private val GENERIC_NAME_WORDS = setOf("button", "pressed", "press", "screen", "event", "dialog", "displayed", "menu", "item", "selected", "view", "tab")
