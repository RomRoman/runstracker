plugins {
    alias(libs.plugins.runstracker.android.library)
    alias(libs.plugins.kotlin.serialization)
}

android {
    namespace = "com.roko.core.connectivity.data"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.connectivity.domain)

    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.coroutines.play.services)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.bundles.koin)
    implementation(libs.play.services.wearable)
}