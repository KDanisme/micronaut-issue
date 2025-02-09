plugins {
  id("org.jetbrains.kotlin.jvm") version "2.3.0"
  id("org.jetbrains.kotlin.plugin.allopen") version "2.3.0"
  id("com.google.devtools.ksp") version "2.3.4"
  id("io.micronaut.minimal.application") version "5.0.0-M1"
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
  implementation(mn.micronaut.http.client)
  implementation(mn.micronaut.http.server.netty)
  implementation(mn.micronaut.serde.jackson)
  implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:1.10.2")
}

application.mainClass = "com.example.ApplicationKt"

micronaut { processing { annotations("com.example.*") } }
