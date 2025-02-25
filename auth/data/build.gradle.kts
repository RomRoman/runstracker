plugins {
    alias(libs.plugins.runstracker.android.library)
    alias(libs.plugins.runstracker.jvm.ktor)
}

android {
    namespace = "com.roko.auth.data"
}

dependencies {
    implementation(projects.core.domain)
    implementation(projects.core.data)
    implementation(projects.auth.domain)

    //Koin
    implementation(libs.bundles.koin)
}