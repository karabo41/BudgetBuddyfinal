// Top-level build.gradle.kts

plugins {
    // No Android plugin here — only in the app module
}

buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath("com.android.tools.build:gradle:9.2.1")
        classpath("org.jetbrains.kotlin:kotlin-gradle-plugin:2.2.10")
    }
}

tasks.register("clean", Delete::class) {
    delete(rootProject.buildDir)
}
