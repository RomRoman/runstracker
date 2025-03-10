plugins {
    alias(libs.plugins.runstracker.android.library.compose)
}

android {
    namespace = "com.roko.core.presentation.designsystem_wear"

    defaultConfig {
        minSdk = 30
    }
}

dependencies {
   api(projects.core.presentation.designsystem)

    implementation(libs.androidx.wear.compose.material3)
}