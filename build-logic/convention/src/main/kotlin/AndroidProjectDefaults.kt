import org.gradle.api.JavaVersion

object AndroidProjectDefaults {
    const val compileSdk = 36
    const val minSdk = 28
    const val targetSdk = 36
    val javaVersion = JavaVersion.VERSION_21
}
