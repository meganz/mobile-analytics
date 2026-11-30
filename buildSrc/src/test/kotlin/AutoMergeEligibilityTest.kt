package src.main.kotlin

import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class AutoMergeEligibilityTest {

    private val eventSource = "shared/src/commonMain/kotlin/mega/privacy/mobile/analytics/event/ButtonPressEvents.kt"
    private val eventIds = "shared/src/commonMain/resources/ButtonPressEvent.json"

    @Test
    fun `test that checkFileAllowlist accepts modified event declaration and identifier files`() {
        val files = parseNameStatus("M\t$eventSource\nM\t$eventIds\n")

        assertEquals(emptyList(), checkFileAllowlist(files))
    }

    @Test
    fun `test that checkFileAllowlist rejects a file when it is outside the event directories`() {
        val reasons = checkFileAllowlist(parseNameStatus("M\t$eventSource\nM\tbuildSrc/build.gradle.kts"))

        assertEquals(
            listOf("buildSrc/build.gradle.kts: only event declaration files and identifier JSON files are allowed"),
            reasons,
        )
    }

    @Test
    fun `test that checkFileAllowlist rejects a file when it is added deleted or renamed`() {
        val newFile = "shared/src/commonMain/kotlin/mega/privacy/mobile/analytics/event/NewEvents.kt"
        val reasons = checkFileAllowlist(
            parseNameStatus("A\t$newFile\nD\t$eventIds\nR100\t$eventSource\t$newFile")
        )

        assertEquals(
            listOf(
                "$newFile: only modified files are allowed, but the status is A",
                "$eventIds: only modified files are allowed, but the status is D",
                "$eventSource -> $newFile: only modified files are allowed, but the status is R100",
            ),
            reasons,
        )
    }

    @Test
    fun `test that checkFileAllowlist rejects a file when it is in a subdirectory of the event directory`() {
        val nested = "shared/src/commonMain/kotlin/mega/privacy/mobile/analytics/event/api/TrackerEvents.kt"

        assertEquals(1, checkFileAllowlist(parseNameStatus("M\t$nested")).size)
    }

    @Test
    fun `test that checkFileAllowlist rejects the merge request when it changes no files`() {
        assertEquals(listOf("The merge request changes no files"), checkFileAllowlist(emptyList()))
    }

    @Test
    fun `test that checkUpToDate accepts the merge request when the merge base is the baseline tip`() {
        assertEquals(emptyList(), checkUpToDate("abc", "abc"))
    }

    @Test
    fun `test that checkUpToDate rejects the merge request when it is behind the baseline`() {
        assertEquals(1, checkUpToDate("abc", "def").size)
    }

    @Test
    fun `test that checkCommitMessages accepts commits when the titles start with a Jira key`() {
        val commits = listOf(
            commit("AND-1 Add the events"),
            commit("IOS-22 Add more events"),
            commit("IOS-11135: Upgrade to Pro Events"),
            commit("CC2-7 Add the events"),
        )

        assertEquals(emptyList(), checkCommitMessages(commits))
    }

    @Test
    fun `test that checkCommitMessages rejects a commit when its title has no Jira key`() {
        val reasons = checkCommitMessages(
            listOf(
                commit("Fix review"),
                commit("AND-1Foo Add the events"),
                commit("AND-1:Add the events"),
                commit("and-1 Add the events"),
                commit("1AND-1 Add the events"),
            )
        )

        assertEquals(
            listOf(
                "Commit 00000000 title does not start with a Jira key: Fix review",
                "Commit 00000000 title does not start with a Jira key: AND-1Foo Add the events",
                "Commit 00000000 title does not start with a Jira key: AND-1:Add the events",
                "Commit 00000000 title does not start with a Jira key: and-1 Add the events",
                "Commit 00000000 title does not start with a Jira key: 1AND-1 Add the events",
            ),
            reasons,
        )
    }

    @Test
    fun `test that checkCommitMessages rejects a commit when it contains an unlock marker`() {
        val reasons = checkCommitMessages(
            listOf(
                commit("AND-1 Remove", body = "\n\n$ALLOW_EVENT_ID_REMOVAL"),
                commit("AND-2 Change", body = "\n\n$ALLOW_EVENT_API_CHANGE"),
            )
        )

        assertEquals(
            listOf(
                "Commit 00000000 contains the event ID removal marker",
                "Commit 00000000 contains the event API change marker",
            ),
            reasons,
        )
    }

    @Test
    fun `test that checkCommitMessages rejects the merge request when it has no commits`() {
        assertEquals(1, checkCommitMessages(emptyList()).size)
    }

    @Test
    fun `test that checkEventIdFiles accepts new entries when they are in range`() {
        val change = EventIdFileChange("ButtonPressEvent.json", mapOf("A" to 0), mapOf("A" to 0, "B" to 1))

        assertEquals(emptyList(), checkEventIdFiles(listOf(change), listOf("@ButtonPressEvent(buttonName = \"b\")")))
    }

    @Test
    fun `test that checkEventIdFiles rejects the change when an entry is removed or changed`() {
        val change = EventIdFileChange("ButtonPressEvent.json", mapOf("A" to 0, "B" to 1), mapOf("A" to 2))

        assertEquals(
            listOf("ButtonPressEvent.json: A changed from 0 to 2", "ButtonPressEvent.json: B (1) was removed"),
            checkEventIdFiles(listOf(change), emptyList()),
        )
    }

    @Test
    fun `test that checkEventIdFiles rejects a new entry when its id is outside the range`() {
        val change = EventIdFileChange("ButtonPressEvent.json", emptyMap(), mapOf("A" to 1_000))

        assertEquals(
            listOf("ButtonPressEvent.json: A has ID 1000, outside 0..999"),
            checkEventIdFiles(listOf(change), emptyList()),
        )
    }

    @Test
    fun `test that checkEventIdFiles rejects the change when the legacy file changes`() {
        val change = EventIdFileChange("LegacyEvent.json", mapOf("A" to 99_309), mapOf("A" to 99_309, "B" to 99_400))

        assertEquals(listOf("LegacyEvent.json must not change"), checkEventIdFiles(listOf(change), emptyList()))
    }

    @Test
    fun `test that checkEventIdFiles rejects the change when an added line uses Exclude or LegacyEvent`() {
        val reasons = checkEventIdFiles(
            emptyList(),
            listOf("@Exclude", "@file:Exclude", "@LegacyEvent(eventId = 99_400)", "interface ExcludedFolderPressed"),
        )

        assertEquals(
            listOf(
                "An added line uses @Exclude or @LegacyEvent: @Exclude",
                "An added line uses @Exclude or @LegacyEvent: @file:Exclude",
                "An added line uses @Exclude or @LegacyEvent: @LegacyEvent(eventId = 99_400)",
            ),
            reasons,
        )
    }

    @Test
    fun `test that addedEventSourceLines returns only the added lines of event declaration files`() {
        val patch = """
            diff --git a/$eventSource b/$eventSource
            --- a/$eventSource
            +++ b/$eventSource
            @@ -1,2 +1,3 @@
             interface Old
            -interface Removed
            +@Exclude
            diff --git a/$eventIds b/$eventIds
            --- a/$eventIds
            +++ b/$eventIds
            +{"Exclude": 1}
        """.trimIndent()

        assertEquals(listOf("@Exclude"), addedEventSourceLines(patch))
    }

    @Test
    fun `test that checkManifestDiff accepts added events when the committed ids match the manifest`() {
        val key = EventKey("ButtonPressEvent", "B")

        val reasons = checkManifestDiff(
            EventApiDiff(added = listOf(key), removed = emptyList(), modified = emptyList()),
            committedIds = mapOf("ButtonPressEvent" to mapOf("B" to 5)),
            manifestIds = mapOf(key to 5),
        )

        assertEquals(emptyList(), reasons)
    }

    @Test
    fun `test that checkManifestDiff rejects the merge request when an event is removed or modified`() {
        val diff = EventApiDiff(
            added = listOf(EventKey("ButtonPressEvent", "New")),
            removed = listOf(EventKey("ButtonPressEvent", "Old")),
            modified = listOf(ModifiedEvent(EventKey("GeneralEvent", "G"), listOf("id changed from 1 to 2"))),
        )

        assertEquals(
            listOf("ButtonPressEvent Old was removed", "GeneralEvent G: id changed from 1 to 2"),
            checkManifestDiff(diff, emptyMap(), emptyMap()),
        )
    }

    @Test
    fun `test that checkManifestDiff rejects an added event when its committed id differs or is missing`() {
        val b = EventKey("ButtonPressEvent", "B")
        val c = EventKey("ButtonPressEvent", "C")

        val reasons = checkManifestDiff(
            EventApiDiff(added = listOf(b, c), removed = emptyList(), modified = emptyList()),
            committedIds = mapOf("ButtonPressEvent" to mapOf("B" to 4)),
            manifestIds = mapOf(b to 5, c to 6),
        )

        assertEquals(
            listOf(
                "ButtonPressEvent B: the committed ID 4 is not the generated ID 5",
                "ButtonPressEvent C: the merge request does not commit its ID in ButtonPressEvent.json",
            ),
            reasons,
        )
    }

    @Test
    fun `test that checkManifestDiff rejects an added event when its type has no offset`() {
        val key = EventKey("LegacyEvent", "L")

        val reasons = checkManifestDiff(
            EventApiDiff(added = listOf(key), removed = emptyList(), modified = emptyList()),
            committedIds = mapOf("LegacyEvent" to mapOf("L" to 99_400)),
            manifestIds = mapOf(key to 99_400),
        )

        assertEquals(listOf("LegacyEvent L: only events of a generated type can be added"), reasons)
    }

    @Test
    fun `test that checkManifestDiff rejects the merge request when it adds no events`() {
        val reasons = checkManifestDiff(EventApiDiff(emptyList(), emptyList(), emptyList()), emptyMap(), emptyMap())

        assertEquals(listOf("The merge request adds no events"), reasons)
    }

    @Test
    fun `test that checkLimits accepts the merge request when it is at the limits`() {
        assertEquals(emptyList(), checkLimits(MAX_ADDED_EVENTS, MAX_DIFF_LINES))
    }

    @Test
    fun `test that checkLimits rejects the merge request when it is over the limits`() {
        assertEquals(2, checkLimits(MAX_ADDED_EVENTS + 1, MAX_DIFF_LINES + 1).size)
    }

    @Test
    fun `test that addedEvent computes the Android and iOS ids when the type has an offset`() {
        val event = addedEvent(EventKey("ButtonPressEvent", "B"), 123)

        assertEquals(AddedEvent("B", "ButtonPressEvent", 123, androidId = 302_123, iosId = 402_123), event)
    }

    @Test
    fun `test that addedEvent has no ids when the type is legacy`() {
        val event = addedEvent(EventKey("LegacyEvent", "L"), 99_400)

        assertEquals(null, event.androidId)
        assertEquals(null, event.iosId)
    }

    @Test
    fun `test that touchedEventTypes maps file names to known event types`() {
        val files = parseNameStatus(
            "M\t$eventSource\n" +
                "M\tshared/src/commonMain/kotlin/mega/privacy/mobile/analytics/event/MenuItemPressedEvents.kt\n" +
                "M\tshared/src/commonMain/resources/MenuItemEvent.json"
        )

        assertEquals(
            setOf("ButtonPressEvent", "MenuItemEvent"),
            touchedEventTypes(files, setOf("ButtonPressEvent", "MenuItemEvent", "GeneralEvent")),
        )
    }

    @Test
    fun `test that buildReviewContext lists the most related events first`() {
        val baseline = mapOf(
            manifestEntry("AlbumDeletePressed", screen = "Albums"),
            manifestEntry("ChatFabPressed", screen = "Chat"),
            manifestEntry("ChatArchivePressed", screen = "Archive"),
        )
        val added = mapOf(manifestEntry("ChatNewMeetingPressed", screen = "Chat"))

        val lines = buildReviewContext(baseline, added, setOf("ButtonPressEvent")).lines()
            .filter { it.startsWith("- ") }

        assertEquals(
            listOf(
                "- ButtonPressEvent ChatFabPressed: buttonName=\"b\", screen=\"Chat\"",
                "- ButtonPressEvent ChatArchivePressed: buttonName=\"b\", screen=\"Archive\"",
                "- ButtonPressEvent AlbumDeletePressed: buttonName=\"b\", screen=\"Albums\"",
            ),
            lines,
        )
    }

    @Test
    fun `test that buildReviewContext stops listing when the event limit is reached`() {
        val baseline = (1..5).associate { manifestEntry("Event$it", screen = "S") }

        val context = buildReviewContext(baseline, emptyMap(), setOf("ButtonPressEvent"), maxEvents = 2)

        assertEquals(2, context.lines().count { it.startsWith("- ") })
        assertTrue(context.contains("3 less related events are not listed."))
    }

    private fun commit(title: String, body: String = "") = CommitInfo("0".repeat(40), title, title + body)

    private fun manifestEntry(name: String, screen: String) = EventKey("ButtonPressEvent", name) to mapOf(
        "name" to name,
        "type" to "ButtonPressEvent",
        "annotationArguments" to mapOf("buttonName" to "b", "screen" to screen),
        "parameters" to emptyList<Any>(),
        "staticValues" to emptyMap<String, String>(),
    )
}
