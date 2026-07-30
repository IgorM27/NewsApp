pluginManagement {
    repositories {
        gradlePluginPortal()
        google()
        mavenCentral()
    }
    plugins {
        // Android Gradle Plugin
        id("com.android.application") version "8.1.0"
        // Kotlin Android Plugin
        id("org.jetbrains.kotlin.android") version "1.8.21"
        // Kapt Plugin (для Kotlin DSL обязательно указываем полный идентификатор)
        id("org.jetbrains.kotlin.kapt") version "1.8.21"
        // Secrets Gradle Plugin
        id("com.google.android.libraries.mapsplatform.secrets-gradle-plugin") version "2.0.1"
        id("com.google.dagger.hilt.android") version "2.48"
        id("org.jetbrains.kotlin.plugin.parcelize") version "1.8.21"
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.PREFER_PROJECT) // или PREFER_SETTINGS
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "Lab2"
include(":app")