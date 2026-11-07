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
	archiveFileName.set("atlas-generator.jar")
	manifest {
		attributes("Main-Class" to "com.bluedragonmc.materialsprites.atlas.GenerateAtlases")
	}
}

dependencies {
	implementation(libs.gson)
}

publishing {
	publications {
		create<MavenPublication>("maven") {
			from(components["shadow"])
			pom {
				name.set("Material Sprites Atlas Generator")
				description.set("Populates the atlas sprite lists from a vanilla Minecraft client jar")
			}
		}
	}
}
