pluginManagement {
    repositories {
        gradlePluginPortal()
        // cv-dsl: the Gradle Plugin Portal has not approved the plugin yet.
        mavenCentral()
    }
}

rootProject.name = "personal-cv"

// Application module: personal content, photo, generation CLI and artifact tasks.
include("my-cv")

// Develop against a local cv-dsl checkout instead of the pinned release, for
// changes that need both repositories:
//   ./gradlew generatePdf -PcvDslPath=../cv-dsl
// The included build replaces both the plugin and the library it adds.
providers.gradleProperty("cvDslPath").orNull?.let { includeBuild(it) }
