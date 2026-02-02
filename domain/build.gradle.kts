plugins {
    alias(libs.plugins.brochures.android.library)
    alias(libs.plugins.brochures.hilt)
}

android {
    namespace = "mo.study.brochures.domain"
}

dependencies {
    implementation(libs.kotlinx.coroutines.core)
    testImplementation(libs.junit)
}
