// com.kodypay.grpc:kody-clientsdk-java on Maven Central (was kody-clientsdk-java).
plugins {
    `java-library`
    id("com.vanniktech.maven.publish")
}

group = "com.kodypay.grpc"
description = "Kody Java gRPC Client"

// Runtime versions matching the generators pinned in buf.gen.yaml.
val protobufVersion = "4.27.3"
val grpcVersion = "1.66.0"

sourceSets.main {
    java.srcDir(rootProject.file("../../gen/java"))
}

dependencies {
    implementation("io.grpc:grpc-protobuf:$grpcVersion")
    implementation("io.grpc:grpc-stub:$grpcVersion")
    implementation("com.google.protobuf:protobuf-java:$protobufVersion")
    compileOnly("org.apache.tomcat:annotations-api:6.0.53")
}

tasks.withType<JavaCompile>().configureEach {
    options.release = 8
}

mavenPublishing {
    publishToMavenCentral(automaticRelease = true)
    signAllPublications()
    pom {
        name = "kody-clientsdk-java"
        description = "Kody Java gRPC Client"
        url = "https://github.com/KodyPay/kody-clientsdk-java"
        inceptionYear = "2024"
        licenses {
            license {
                name = "MIT License"
                url = "https://opensource.org/licenses/MIT"
            }
        }
        developers {
            developer {
                id = "kodypay"
                name = "Kody"
            }
        }
        scm {
            url = "https://github.com/KodyPay/kp-protocols-clientsdk"
            connection = "scm:git:git://github.com/KodyPay/kp-protocols-clientsdk.git"
            developerConnection = "scm:git:ssh://github.com/KodyPay/kp-protocols-clientsdk.git"
        }
    }
}
