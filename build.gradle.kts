plugins {
    alias(libs.plugins.kotlin.jvm)
}

group = "aoc"
version = "2026"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(libs.junit.jupiter)
    testRuntimeOnly(libs.junit.platform.launcher)
}

kotlin {
    jvmToolchain(21)

    sourceSets {
        main {
            kotlin.srcDirs("common", "days")
            resources.srcDirs("days")
            resources.exclude("**/*.kt")
        }
        test {
            kotlin.srcDirs("tests")
        }
    }
}

tasks.test {
    useJUnitPlatform()
}

tasks.register<JavaExec>("runDay") {
    group = "advent of code"
    description = "Run a specific day's solution (e.g. gradle runDay -Pday=1)"
    classpath = sourceSets["main"].runtimeClasspath

    val dayNum = project.findProperty("day")?.toString()?.toIntOrNull() ?: 1
    val padded = dayNum.toString().padStart(2, '0')
    mainClass.set("day$padded.Day${padded}Kt")
}
