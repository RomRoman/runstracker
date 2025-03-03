plugins {
    alias(libs.plugins.runstracker.android.library)
    alias(libs.plugins.runstracker.jvm.ktor)
}

android {
    namespace = "com.roko.run.network"
}

dependencies {

    implementation(projects.core.domain)
    implementation(projects.core.data)

    implementation(libs.bundles.koin)
}