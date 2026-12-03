// com.kodypay.api.grpc:kody-clientsdk-kotlin on GitHub Packages (was
// kody-clientsdk-kotlin with kp-gradle-plugins kodypay.protobuf 2.3.1).
import org.jetbrains.kotlin.gradle.dsl.JvmTarget
import org.jetbrains.kotlin.gradle.dsl.KotlinVersion

plugins {
    kotlin("jvm")
    `maven-publish`
}

group = "com.kodypay.api.grpc"
description = "PROTO library for Kody Client SDK"

// Runtime versions matching the generators pinned in buf.gen.yaml.
val protobufVersion = "4.26.0"
val grpcVersion = "1.62.2"
val grpcKotlinVersion = "1.4.1"
val coroutinesVersion = "1.8.0"

val gen = rootProject.file("../../gen/kotlin")
sourceSets.main {
    java.srcDirs("$gen/java", "$gen/grpc")
    kotlin.srcDirs("$gen/kotlin", "$gen/grpckt")
}

dependencies {
    implementation("org.jetbrains.kotlinx:kotlinx-coroutines-core:$coroutinesVersion")
    implementation("com.google.protobuf:protobuf-kotlin:$protobufVersion")
    implementation("io.grpc:grpc-kotlin-stub:$grpcKotlinVersion")
    implementation("io.grpc:grpc-protobuf:$grpcVersion")
    compileOnly("org.apache.tomcat:annotations-api:6.0.53")
}

java {
    withSourcesJar()
    sourceCompatibility = JavaVersion.VERSION_21
    targetCompatibility = JavaVersion.VERSION_21
}

kotlin {
    compilerOptions {
        jvmTarget = JvmTarget.JVM_21
        // Lowest level Kotlin 2.5 still emits: readable by consumers on Kotlin 2.1+.
        // (The previous build used Kotlin 1.9; 1.9 is no longer a supported target.)
        apiVersion = KotlinVersion.KOTLIN_2_2
        languageVersion = KotlinVersion.KOTLIN_2_2
    }
}

publishing {
    publications.register<MavenPublication>("gpr") {
        from(components["java"])
    }
    repositories {
        // Same package as before: published under kody-clientsdk-kotlin.
        maven("https://maven.pkg.github.com/KodyPay/kody-clientsdk-kotlin") {
            name = "GitHubPackages"
            credentials {
                username = System.getenv("GITHUB_ACTOR")
                password = System.getenv("GITHUB_TOKEN")
            }
        }
    }
}
