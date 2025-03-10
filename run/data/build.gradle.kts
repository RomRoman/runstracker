plugins {
    alias(libs.plugins.runstracker.android.library)
}

android {
    namespace = "com.roko.run.data"
}

dependencies {

    implementation(projects.core.domain)
    implementation(projects.core.database)
    implementation(projects.core.connectivity.domain)
    implementation(projects.run.domain)

    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.google.android.gms.play.services.location)
    implementation(libs.androidx.work)
    implementation(libs.koin.android.workmanager)
    implementation(libs.kotlinx.serialization.json)
}