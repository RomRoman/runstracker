plugins {
    alias(libs.plugins.runstracker.android.library)
    alias(libs.plugins.runstracker.android.room)
}

android {
    namespace = "com.roko.analytics.data"

}

dependencies {
    implementation(projects.core.database)
    implementation(projects.core.domain)
    implementation(projects.analytics.domain)


    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.bundles.koin)

}