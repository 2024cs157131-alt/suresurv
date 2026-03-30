pluginManagement {
    repositories {
        google {
            content {
                includeGroupByRegex("com\\.android.*")
                includeGroupByRegex("com\\.google.*")
                includeGroupByRegex("androidx.*")
            }
        }
        mavenCentral()
        gradlePluginPortal()
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()

        // Add Pangle Repository
        maven {
            url = uri("https://artifact.bytedance.com/repository/pangle")
        }

        // --- ADD JITPACK HERE ---
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "SurveyEarn"
include(":app")