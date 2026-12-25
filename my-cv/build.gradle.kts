// Personal content module. The cv-dsl plugin adds the CV tasks and the library
// with the public DSL. Everything is generated into this module's build/.
plugins {
    alias(libs.plugins.kotlin.jvm)
    alias(libs.plugins.cv.dsl)
    application
}

kotlin {
    jvmToolchain(libs.versions.java.get().toInt())
}

application {
    mainClass.set("cv.MainKt")
}
