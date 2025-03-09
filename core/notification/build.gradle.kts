plugins {
    alias(libs.plugins.runstracker.android.library)
}

android {
    namespace = "com.roko.core.notification"
}

dependencies {

    implementation(projects.core.domain)
    implementation(projects.core.presentation.ui)
    implementation(projects.core.presentation.designsystem)

    implementation(libs.androidx.core.ktx)
    implementation(libs.bundles.koin)
}