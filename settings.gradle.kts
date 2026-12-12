pluginManagement {
    repositories {
        // Chaquopy 17.0.0 plugin marker is published to Maven Central.
        // Put it first so Gradle resolves the plugin from the verified repository.
        mavenCentral()
        google()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "VoxelLive-Independent"
include(":app")
