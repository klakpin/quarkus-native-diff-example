plugins {
    id("java")
    id("io.quarkus") version "3.25.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
    gradlePluginPortal()
}

dependencies {
    implementation(enforcedPlatform("io.quarkus.platform:quarkus-bom:3.25.0"))
    implementation("io.quarkus:quarkus-arc")

    implementation("org.slf4j:slf4j-simple:2.0.13")
    implementation("org.slf4j:slf4j-log4j12:2.0.13")
}

