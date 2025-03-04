plugins {
    alias(libs.plugins.runstracker.android.library)
}

android {
    namespace = "com.roko.wear.run.data"

    defaultConfig {
        minSdk = 30
    }
}

dependencies {
    implementation(libs.androidx.health.services.client)
    implementation(libs.bundles.koin)
}