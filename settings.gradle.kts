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
include(":Task 5:diceroller")
include(":Task 5:lemonade")
include(":Task 5:tipcalculator")
include(":Task 5:artspace")
include(":affirmations")
include(":trainingcourses")
include(":woof")
include(":superheroes")
