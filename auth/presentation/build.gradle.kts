plugins {
    alias(libs.plugins.runstracker.android.feature.ui)
}

android {
    namespace = "com.roko.auth.presentation"
}

dependencies {

    implementation(projects.core.domain)
    implementation(projects.auth.domain)
}