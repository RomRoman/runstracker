plugins {
    alias(libs.plugins.runstracker.jvm.library)
}

dependencies {
    implementation(projects.core.domain)
}