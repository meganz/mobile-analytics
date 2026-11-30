// A separate build, so that only the auto-merge job downloads megagradle. The main build and the
// IDE syncs of the main build do not resolve it.
pluginManagement {
    repositories {
        // `mega.privacy:megagradle` must resolve only from Artifactory, so the public repositories
        // exclude it and the Artifactory repository includes only it.
        google { content { excludeModule("mega.privacy", "megagradle") } }
        gradlePluginPortal { content { excludeModule("mega.privacy", "megagradle") } }
        mavenCentral { content { excludeModule("mega.privacy", "megagradle") } }
        maven {
            val artifactory = System.getenv("ARTIFACTORY_BASE_URL") ?: "https://artifactory.developers.mega.co.nz"
            url = uri("$artifactory/artifactory/mega-gradle/megagradle")
            content { includeModule("mega.privacy", "megagradle") }
        }
    }
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "mega.android.cicd") {
                useModule("mega.privacy:megagradle:${requested.version}")
            }
        }
    }
}

rootProject.name = "ai-review"
