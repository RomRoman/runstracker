plugins {
    alias(libs.plugins.runstracker.android.library)
    alias(libs.plugins.runstracker.jvm.ktor)
}

android {
    namespace = "com.roko.core.data"
}

dependencies {

    implementation(projects.core.database)
    implementation(projects.core.domain)

    implementation(libs.bundles.koin)
    implementation(libs.timber)
}