plugins {
    alias(libs.plugins.brochures.android.application)
    alias(libs.plugins.brochures.android.compose)
    alias(libs.plugins.brochures.hilt)
}

android {
    namespace = "mo.study.brochures"

    defaultConfig {
        applicationId = "mo.study.brochures"
        versionCode = 1
        versionName = "1.0"

        testInstrumentationRunner = "androidx.test.runner.AndroidJUnitRunner"
    }

    buildTypes {
        release {
            isMinifyEnabled = false
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}


dependencies {
    implementation(project(":data"))
    implementation(project(":domain"))
    implementation(project(":core-ui"))
    implementation(project(":screens"))

    implementation(libs.androidx.activity.compose)
    implementation(platform(libs.androidx.compose.bom))
    implementation(libs.androidx.compose.ui)
    implementation(libs.androidx.compose.foundation)
    implementation(libs.androidx.compose.material3)
    implementation(libs.androidx.navigation.compose)

    testImplementation(libs.junit)
}
