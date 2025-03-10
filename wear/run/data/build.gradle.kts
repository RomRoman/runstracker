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
    implementation(projects.wear.run.domain)
    implementation(projects.core.domain)
    implementation(projects.core.connectivity.domain)

    implementation(libs.androidx.health.services.client)
    implementation(libs.bundles.koin)
}