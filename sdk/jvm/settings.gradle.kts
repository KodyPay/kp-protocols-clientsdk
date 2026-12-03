// Packages the JVM SDKs from the code `buf generate` writes to ../../gen:
//   ./gradlew -Pversion=1.2.3 build
rootProject.name = "kody-clientsdk-jvm"

include("java", "kotlin")
project(":java").name = "kody-clientsdk-java"
project(":kotlin").name = "kody-clientsdk-kotlin"
