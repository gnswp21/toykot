plugins {
    val springBootVersion = "4.0.6"
    val springDependencyVersion = "1.1.7"
    val kotlinVersion = "2.3.20"

    id("org.springframework.boot") version springBootVersion
    id("io.spring.dependency-management") version springDependencyVersion
    id("org.jetbrains.kotlin.jvm") version kotlinVersion
    id("org.jetbrains.kotlin.plugin.spring") version kotlinVersion
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation("org.springframework.boot:spring-boot-starter-web")

    testImplementation(kotlin("test"))
}



java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(21)
    }
}

tasks.test {
    useJUnitPlatform()
}