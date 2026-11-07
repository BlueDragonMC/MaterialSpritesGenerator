rootProject.name = "material-sprites"

dependencyResolutionManagement {
	repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
	repositories {
		mavenCentral()
		maven("https://repo.papermc.io/repository/maven-public/") {
			name = "papermc"
		}
	}
}

include(
	"material-sprites-generator",
	"material-sprites-atlas-generator",
	"material-sprites-data",
	"material-sprites-paper",
	"material-sprites-minestom",
)

project(":material-sprites-generator").projectDir = file("generator")
project(":material-sprites-atlas-generator").projectDir = file("atlas-generator")
project(":material-sprites-data").projectDir = file("data")
project(":material-sprites-paper").projectDir = file("paper")
project(":material-sprites-minestom").projectDir = file("minestom")
