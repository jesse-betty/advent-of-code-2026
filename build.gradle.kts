plugins {
    kotlin("jvm") version "2.4.21"
}

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}

tasks.register<JavaExec>("day") {
    group = "application"
    description = "Runs a single day, e.g. ./gradlew day -Pday=1"
    val day = providers.gradleProperty("day").map { it.padStart(2, '0') }
    mainClass.set(day.map { "Day${it}Kt" })
    classpath = sourceSets.main.get().runtimeClasspath
    workingDir = rootDir
}
