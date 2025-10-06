plugins {
    kotlin("jvm") version "2.1.21"
}

group = "io.dazraf"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
    implementation("com.fasterxml.jackson.module:jackson-module-kotlin:2.20.+")
    implementation("org.mvel:mvel2:2.5.2.Final")
}

tasks.test {
    useJUnitPlatform()
}
kotlin {
    jvmToolchain(23)
}