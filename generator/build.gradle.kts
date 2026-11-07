import com.github.jengelman.gradle.plugins.shadow.tasks.ShadowJar
import org.gradle.api.tasks.bundling.Jar

plugins {
	`java-library`
	`maven-publish`
	id("com.gradleup.shadow")
}

tasks.named<Jar>("jar") {
	enabled = false
}

tasks.named<ShadowJar>("shadowJar") {
	archiveClassifier.set("")
	archiveFileName.set("MaterialSpritesGenerator.jar")
	manifest {
		attributes("Main-Class" to "com.bluedragonmc.materialsprites.generator.MaterialSpritesGenerator")
	}
}

dependencies {
	implementation(libs.gson)
	compileOnly(libs.jetbrains.annotations)
}

publishing {
	publications {
		create<MavenPublication>("maven") {
			from(components["shadow"])
			pom {
				name.set("Material Sprites Generator")
				description.set("CLI that applies the mapping rules and emits the material sprite data")
			}
		}
	}
}
