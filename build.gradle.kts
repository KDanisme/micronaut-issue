plugins {
  id("org.jetbrains.kotlin.jvm") version "2.3.0"
  id("org.jetbrains.kotlin.plugin.allopen") version "2.3.0"
  id("com.google.devtools.ksp") version "2.3.4"
  id("io.micronaut.minimal.application") version "5.0.0"
  id("io.micronaut.jsonschema") version "5.0.0"
}

version = "0.1"

group = "com.example"

repositories {
  mavenCentral()
  maven("https://central.sonatype.com/repository/maven-snapshots/") {
    mavenContent { snapshotsOnly() }
  }
}

application.applicationDefaultJvmArgs =
    listOf(
        "--enable-native-access=ALL-UNNAMED",
        "--add-opens=java.base/java.lang=ALL-UNNAMED",
    )

tasks.run { jvmArgs(application.applicationDefaultJvmArgs) }

dependencies {
  implementation(mn.micronaut.validation)
  implementation(mn.micronaut.serde.jackson)
}

application.mainClass = "com.example.ApplicationKt"

micronaut {
        processing { annotations("com.example.*") } 
    jsonschema {
        fromFile(project.file("example.schema.json")){

        }
    }
}
