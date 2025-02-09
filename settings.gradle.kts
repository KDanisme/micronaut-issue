rootProject.name = "demo"

pluginManagement {
  repositories {
    gradlePluginPortal()
    maven("https://oss.sonatype.org/content/repositories/snapshots") {
      mavenContent { snapshotsOnly() }
    }
  }
}

plugins { id("io.micronaut.platform.catalog") version "5.0.0-M1" }
