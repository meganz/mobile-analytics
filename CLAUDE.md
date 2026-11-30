# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## What This Project Is

A Kotlin Multiplatform (KMP) library that provides type-safe analytics event definitions for MEGA's mobile apps (Android, iOS, macOS, Windows). Events are defined via annotations and processed at compile time by a KSP annotation processor to generate event classes and stable JSON ID mappings.

## Build Commands

```bash
./gradlew build                        # Full build (includes KSP code generation)
./gradlew jvmTest                      # Run JVM tests in all modules
./gradlew :analytics-processor:jvmTest # Run processor tests only (JUnit 5)
./gradlew :analytics-core:allTests     # Run core module tests on all host-supported targets
./gradlew clean build                  # Clean rebuild
```

### Verification checks (also run by the MR pipeline in `jenkinsfile/build_status.groovy`)

```bash
./gradlew :shared:verifyEventIdStability             # Existing event IDs unchanged vs the tip of origin/main
./gradlew :shared:verifyEventApiStability            # Existing events' annotation, parameters and payload unchanged
./gradlew -p buildSrc test                           # Tests of the verification tasks (not run by the main build)
./gradlew publishAllPublicationsToVerifyRepository   # Publishing tasks against build/verify-repo, no upload
./gradlew createSwiftPackage :shared:verifySwiftPackageEvents  # Every declared event is in the XCFramework
(cd ios-smoke-tests && swift test)                   # Swift Testing smoke tests against the generated package
```

`verifyEventIdStability` fails on removed events unless run with `-PallowEventIdRemoval=true`; in CI, put `[allow-event-id-removal]` in a commit message on the branch. Changed or reused IDs, IDs outside 0..999 (except `LegacyEvent.json`) and new JSON keys without a declared event always fail.

`verifyEventApiStability` generates the event manifest (`shared/build/eventManifest.json`) for the baseline in a temporary git worktree and compares it with HEAD. It fails on a removed or modified event (annotation arguments, constructor parameters, `@StaticValue` entries or ID) unless a commit message in `<baseline>..HEAD` contains `[allow-event-api-change]` (locally: `-PallowEventApiChange=true`). It always writes `shared/build/reports/eventApiDiff.json`.

Both checks compare with the tip of the baseline (`-PeventIdBaseline`, default `origin/main`), not the merge base, so a branch that is behind `main` must be rebased first.

Running Gradle needs JDK 17 or newer (Android Studio's bundled JBR works). Toolchain versions (Gradle 9.6, AGP 9.4, Kotlin 2.4, KSP 2.3) are kept in step with the MEGA android app repo, except Kotlin, which is on 2.4.21 for the fix to KT-86443 (2.4.0 crashed iOS consumers in `-[KotlinBase description]`). The Android targets use the `com.android.kotlin.multiplatform.library` plugin, so Android settings live inside the `kotlin { android { } }` block of each module rather than a top-level `android {}` block.

## Auto-merge of Event MRs

`jenkinsfile/auto_merge.groovy` (Jenkins job `Analytics-Auto-Merge`) runs after a successful MR pipeline, from a checkout of `main`. The deterministic gate decides whether the MR may be merged without a human; the AI review can only veto.

```bash
./gradlew :shared:verifyAutoMergeEligibility -PautoMergeMrSha=<sha>   # Gate; baseline -PeventIdBaseline, default origin/main
```

The gate writes `shared/build/reports/autoMergeEligibility.json` (`eligible`, `reasons`, `addedEvents` with Android and iOS IDs), `autoMergeDiff.patch` (the diff without the JSON files) and `autoMergeContext.md` (related existing events) for the review. An ineligible MR is a normal result, not a failure. The rules, in order: only modified `event/*Events.kt` and `resources/*.json` files; based on the tip of the baseline; no unlock markers and a Jira key at the start of every commit title; JSON additions only, in 0..999, no `LegacyEvent.json` change, no added `@LegacyEvent` or `@Exclude`; the manifest only adds events; at most 40 events and 1,500 diff lines. To replay a commit, run the gate with `-PeventIdBaseline=<sha>^ -PautoMergeMrSha=<sha>`.

Then `codeReview` (megagradle `mega.android.cicd` plugin) reviews the diff with the `analytics-event-review` skill. The plugin is applied only in the separate build `tools/ai-review`, so the main build and its IDE syncs do not download megagradle; run it with `./gradlew -p tools/ai-review codeReview ...` and absolute paths. The plugin version is in `tools/ai-review/build.gradle.kts`. The MR is approved only when the verdict is `approved` with no critical and no major finding. Authors opt out with the `Analytics manual review` label; the job adds `Analytics needs review` when a human must review. Mode `off | shadow | approve | merge`: the `AUTO_MERGE_MODE` job parameter (default `shadow`), overridden by the global env `ANALYTICS_AUTO_MERGE_MODE`.

## Architecture

Four modules:

- **analytics-annotations** — Annotation definitions (`@ButtonPressEvent`, `@ScreenViewEvent`, `@GeneralEvent`, etc.) used to declare events
- **analytics-core** — Base event types (`AnalyticsEvent`, identifiers), event generator, JSON mapping infrastructure
- **analytics-processor** — KSP annotation processor that reads annotated interfaces/classes and generates event code using KotlinPoet. Uses the Visitor pattern (one visitor per annotation type) and a factory-based ID generator
- **shared** — Consumer-facing module containing event definitions (annotated interfaces/classes in `event/`), the `Tracker` API, and generated JSON resource files with event ID mappings

## How to Add a New Event

1. Add an annotated interface or class in `shared/src/commonMain/kotlin/mega/privacy/mobile/analytics/event/` in the appropriate file (e.g., `ButtonPressEvents.kt`)
2. Simple events: use an `interface` — generates a singleton `object`
3. Events with runtime parameters: use a `class` with constructor params — generates a `class` whose params go into `info`. Use `@StaticValue("value")` for compile-time constants in the payload
4. Run `./gradlew build` to trigger KSP generation
5. **Commit both the new annotation and the updated JSON file in `shared/src/commonMain/resources/`** — JSON files contain stable event IDs; if not committed, IDs can change and corrupt analytics data

## Critical: JSON Resource Files

The JSON files in `shared/src/commonMain/resources/` (e.g., `ButtonPressEvent.json`) map event names to unique numeric IDs. These are generated by KSP and **must be committed to version control**. Changing or losing these files corrupts analytics data because event IDs must remain stable.

## Event ID Formula

`platformIdentifier + eventTypeIdentifier + uniqueId + appIdentifier`

Event type offsets: ScreenView=0, TabSelected=1000, ButtonPress=2000, DialogDisplayed=3000, Navigation=4000, MenuItem=5000, Notification=6000, General=7000, ItemSelected=8000, Gesture=9000.

## Annotation Types

| Annotation | Required Params | Optional Params |
|---|---|---|
| `@ButtonPressEvent` | `buttonName` | `screen`, `dialog` |
| `@ScreenViewEvent` | — | — |
| `@TabSelectedEvent` | `screenName`, `tabName` | — |
| `@DialogDisplayedEvent` | `dialog` | `screen` |
| `@NavigationEvent` | `destination`, `navigationElementType` | — |
| `@MenuItemEvent` | `menuItem`, `menuType` | `screen` |
| `@NotificationEvent` | — | — |
| `@GeneralEvent` | — | — |
| `@ItemSelectedEvent` | — | — |
| `@GestureEvent` | — | — |
| `@LegacyEvent` | `eventId` | — |

Use `@Exclude` to skip generation for a class/file.

## Testing

Processor tests use kotlin-compile-testing to verify generated code output. Tests are in `analytics-processor/src/jvmTest/`. Assertions use Google Truth. Mocking via Mockito Kotlin.

## Publishing

Artifacts publish to Artifactory via `./gradlew artifactoryPublish`. Requires `ARTIFACTORY_USER` and `ARTIFACTORY_ACCESS_TOKEN` environment variables. Versioning is timestamp-based.

CI publishes only on a push to `main` (`jenkinsfile/build_lib.groovy`); MR comments do not trigger a publish. Before it publishes, the job runs `./gradlew build`, the JSON resources diff check, and `:shared:verifyEventIdStability` against the previous version tag (`yyyyMMdd.HHmmss`, created by each publish). After a successful publish it tags `main` with the new version.
