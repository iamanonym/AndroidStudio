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
include(":Task 7:dessertclicker")
include(":Task 7:unscramble")
include(":Task 7:cupcake")
include(":Task 7:lunchtray")
include(":Task 7:replyapp")
include(":Task 7:sports")
include(":Task 7:mycity")
