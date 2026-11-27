plugins {
    id("java")
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    implementation("org.xerial:sqlite-jdbc:3.53.2.1")
    implementation("me.friwi:jcefmaven:146.0.10")
}

tasks.test {
    useJUnitPlatform()
}

javafx{
    modules("javafx.controls")
    modules("javafx.controls","javafx.web")
}