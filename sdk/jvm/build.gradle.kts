plugins {
    id("com.vanniktech.maven.publish") version "0.37.0" apply false
    kotlin("jvm") version "2.5.0" apply false
}

subprojects {
    repositories {
        mavenCentral()
    }
}
