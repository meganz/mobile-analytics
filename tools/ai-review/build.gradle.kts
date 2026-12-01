// Provides the codeReview task that jenkinsfile/auto_merge.groovy runs
buildscript {
    repositories {
        mavenCentral()
    }
    dependencies {
        // The megagradle POM declares no dependencies, because the Android build supplies them on
        // its root buildscript classpath. codeReview needs kotlinx-serialization-json and okhttp at
        // run time, so this build must supply them too. Keep the versions the same as the Android
        // build.
        classpath("org.jetbrains.kotlinx:kotlinx-serialization-json:1.11.0")
        classpath("com.squareup.okhttp3:okhttp:5.4.0")
    }
}

plugins {
    id("mega.android.cicd") version "0.115.20261126223829"
}
