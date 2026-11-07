plugins {
	`java-library`
	`maven-publish`
}

dependencies {
	api(project(":material-sprites-data"))
	compileOnly(libs.minestom)
	// Minestom is compile-only for the library but required to run the tests.
	testImplementation(libs.minestom)
	testImplementation(libs.junit.jupiter)
	testRuntimeOnly(libs.junit.platform.launcher)
}

publishing {
	publications {
		create<MavenPublication>("maven") {
			from(components["java"])
			pom {
				name.set("Material Sprites Minestom")
				description.set("Minestom Material to sprite component mappings")
			}
		}
	}
}
