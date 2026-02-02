import com.android.build.api.variant.BuildConfigField
import java.io.StringReader
import java.util.Properties

plugins {
    alias(libs.plugins.brochures.android.library)
    alias(libs.plugins.kotlin.serialization)
    alias(libs.plugins.brochures.hilt)
}

android {
    namespace = "mo.study.brochures.data"

    buildFeatures {
        buildConfig = true
    }

    defaultConfig {
        buildConfigField(
            "String",
            "BACKEND_URL",
            "\"https://mobile-s3-test-assets.aws-sdlc-bonial.com\""
        )
    }
}

dependencies {
    implementation(project(":domain"))

    implementation(libs.kotlinx.coroutines.core)
    implementation(libs.kotlinx.serialization.json)
    implementation(libs.retrofit)
    implementation(libs.retrofit.kotlinx.serialization)
    implementation(libs.okhttp)

}