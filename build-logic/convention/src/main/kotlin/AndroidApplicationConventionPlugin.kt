import com.android.build.api.dsl.ApplicationExtension
import org.gradle.api.Plugin
import org.gradle.api.Project
import org.gradle.kotlin.dsl.apply
import org.gradle.kotlin.dsl.configure

class AndroidApplicationConventionPlugin : Plugin<Project> {
    override fun apply(target: Project) {
        with(target) {
            apply(plugin = "com.android.application")

            extensions.configure<ApplicationExtension> {
                compileSdk = AndroidProjectDefaults.compileSdk

                defaultConfig {
                    minSdk = AndroidProjectDefaults.minSdk
                    targetSdk = AndroidProjectDefaults.targetSdk
                }

                compileOptions {
                    sourceCompatibility = AndroidProjectDefaults.javaVersion
                    targetCompatibility = AndroidProjectDefaults.javaVersion
                }
            }
        }
    }
}
