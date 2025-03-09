plugins {
    alias(libs.plugins.runstracker.android.application.wear.compose)
}

android {
    namespace = "com.roko.wear.app"

    defaultConfig {
        minSdk = 30
    }
}

dependencies {
    implementation(projects.core.presentation.designsystemWear)
    implementation(projects.core.connectivity.domain)
    implementation(projects.core.connectivity.data)
    implementation(projects.core.notification)
    implementation(projects.wear.run.presentation)
    implementation(projects.wear.run.data)

    implementation(libs.androidx.ui)
    implementation(libs.androidx.ui.tooling)
    implementation(libs.androidx.ui.graphics)
    implementation(libs.androidx.activity.compose)
    implementation(libs.androidx.lifecycle.runtime.compose)
    implementation(libs.androidx.core.ktx)
    implementation(libs.androidx.core.splashscreen)
    implementation(libs.bundles.koin.compose)
}