plugins {
    alias(libs.plugins.runstracker.android.dynamic.feature)
}
android {
    namespace = "com.roko.analytics.analytics_feature"
}

dependencies {
    implementation(projects.app)

    api(projects.analytics.presentation)
    implementation(projects.analytics.domain)
    implementation(projects.analytics.data)
    implementation(projects.core.database)

    implementation(libs.androidx.navigation.compose)

}