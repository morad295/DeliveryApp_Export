pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
    resolutionStrategy {
        eachPlugin {
            if (requested.id.id == "com.android.application" || requested.id.id == "org.jetbrains.kotlin.android") {
                useModule("com.android.tools.build:gradle:8.5.0")
            }
        }
    }
}

dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOSITORIES)
    repositories {
        google()
        mavenCentral()
        maven { url = uri("https://jitpack.io") }
    }
}

rootProject.name = "DeliveryApp"
include(":app")
include(":core:common")
include(":core:data")
include(":core:domain")
include(":core:navigation")
include(":core:ui")
include(":core:worker")
include(":feature:auth")
include(":feature:home")
include(":feature:market")
include(":feature:ride")
include(":feature:courier")
include(":feature:notifications")
include(":feature:settings")
include(":feature:wallet")