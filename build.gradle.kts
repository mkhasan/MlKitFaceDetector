// Top-level build file where you can add configuration options common to all sub-projects/modules.
plugins {
    alias(libs.plugins.android.application) apply false
    alias(libs.plugins.kotlin.android) apply false
    alias(libs.plugins.kotlin.compose) apply false

    // or if using the catalog alias system:


}

extra["versions"] = mapOf(
    "lifecycle" to "2.2.0",
    "koin" to "2.0.1",
    "cameraX" to "1.0.0-beta07",
)