plugins {
    alias(libs.plugins.runstracker.android.library)
    alias(libs.plugins.runstracker.android.room)
}

android {
    namespace = "com.roko.core.database"
}

dependencies {

    implementation(projects.core.domain)

    implementation(libs.bundles.koin)
    implementation(libs.org.mongodb.bson)

}