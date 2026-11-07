plugins {
	`java-library`
	`maven-publish`
}

dependencies {
	api(project(":material-sprites-data"))
	compileOnly(libs.paper.api)
}

publishing {
	publications {
		create<MavenPublication>("maven") {
			from(components["java"])
			pom {
				name.set("Material Sprites Paper")
				description.set("Paper Material to sprite component mappings")
			}
		}
	}
}
