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
plugins {
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}

rootProject.name = "mobile_development"

include(":GuessTheNumber")
project(":GuessTheNumber").projectDir = file("GuessTheNumber/app")

include(":RandomFilm")
project(":RandomFilm").projectDir = file("RandomFilm/app")

include(":PortraitLandscape")
project(":PortraitLandscape").projectDir = file("PortraitLandscape/app")

include(":TestCanvas")
project(":TestCanvas").projectDir = file("TestCanvas/app")

include(":Snowflakes")
project(":Snowflakes").projectDir = file("Snowflakes/app")

include(":MVVMDemo")
project(":MVVMDemo").projectDir = file("MVVMDemo/app")

include(":WeatherApp")
project(":WeatherApp").projectDir = file("WeatherApp/app")

include(":CurrentWeatherDataBinding")
project(":CurrentWeatherDataBinding").projectDir = file("CurrentWeatherDataBinding/app")

include(":Memorina")
project(":Memorina").projectDir = file("Memorina/app")

include(":PeopleList")
project(":PeopleList").projectDir = file("PeopleList/app")

include(":Gifts")
project(":Gifts").projectDir = file("Gifts/app")

include(":CryptoWatch")
project(":CryptoWatch").projectDir = file("CryptoWatch/app")

include(":RecyclerViewK25")
project(":RecyclerViewK25").projectDir = file("RecyclerViewK25/app")
