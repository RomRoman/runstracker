plugins {
    alias(libs.plugins.runstracker.android.feature.ui)
}

android {
    namespace = "com.roko.run.presentation"
}

dependencies {

    implementation(projects.core.domain)
    implementation(projects.run.domain)

    implementation(libs.coil.compose)
    implementation(libs.google.maps.android.compose)
    implementation(libs.androidx.activity.compose)
    implementation(libs.timber)
}