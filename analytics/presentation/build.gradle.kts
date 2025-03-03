plugins {
    alias(libs.plugins.runstracker.android.feature.ui)
}

android {
    namespace = "com.roko.analytics.presentation"
}

dependencies {
    implementation(projects.analytics.domain)
}