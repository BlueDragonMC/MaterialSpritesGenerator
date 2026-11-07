plugins {
	`java-library`
	`maven-publish`
}

dependencies {
	implementation(libs.gson)
}

publishing {
	publications {
		create<MavenPublication>("maven") {
			from(components["java"])
			pom {
				name.set("Material Sprites Data")
				description.set("Platform-independent material key to sprite mapping data")
			}
		}
	}
}
