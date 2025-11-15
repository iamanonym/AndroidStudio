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
    }
}

rootProject.name = "Greeting Card"
include(":Task 4:app")
include(":Task 4:happybirthday")
include(":Task 4:composearticle")
include(":Task 4:taskmanager")
include(":Task 4:composequadrant")
include(":Task 4:businesscard")
