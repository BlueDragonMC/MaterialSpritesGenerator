import org.gradle.api.plugins.JavaPluginExtension
import org.gradle.api.publish.PublishingExtension
import org.gradle.api.tasks.compile.JavaCompile
import org.gradle.api.tasks.testing.Test
import org.gradle.jvm.toolchain.JavaLanguageVersion

plugins {
	base
	alias(libs.plugins.shadow) apply false
}

allprojects {
	group = "com.bluedragonmc.materialsprites"
	// Overridden at publish time with `-Pversion=<date>-<short commit>`.
	version = providers.gradleProperty("version").getOrElse("dev")
}

subprojects {
	apply(plugin = "java-library")

	extensions.configure<JavaPluginExtension> {
		toolchain {
			languageVersion.set(JavaLanguageVersion.of(25))
		}
	}

	tasks.withType<JavaCompile>().configureEach {
		options.encoding = "UTF-8"
		options.release.set(25)
	}

	tasks.withType<Test>().configureEach {
		useJUnitPlatform()
	}

	pluginManager.withPlugin("maven-publish") {
		extensions.configure<PublishingExtension> {
			repositories {
				maven {
					name = "reposilite"
					url = uri("https://reposilite.bluedragonmc.com/releases")

					val username = providers.gradleProperty("reposiliteUsername")
						.orElse(providers.environmentVariable("REPOSILITE_USERNAME"))
						.orNull
					val password = providers.gradleProperty("reposiliteToken")
						.orElse(providers.environmentVariable("REPOSILITE_TOKEN"))
						.orNull
					if (username != null && password != null) {
						credentials {
							this.username = username
							this.password = password
						}
					}
				}
			}
		}
	}
}
