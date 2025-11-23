plugins {
    java
    application
    id("com.github.johnrengelman.shadow") version "8.1.1"
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "com.sumqa"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

val junitVersion = "5.12.1"

java {
    toolchain {
        languageVersion = JavaLanguageVersion.of(24)
    }
}

tasks.withType<JavaCompile> {
    options.encoding = "UTF-8"
}

application {
    mainModule.set("com.sumqa.javafx_template")
    mainClass.set("com.sumqa.javafx_template.Main")
}

tasks.shadowJar {
    archiveBaseName.set("javafx-app")
    archiveClassifier.set("")
    archiveVersion.set("1.0.0")
    duplicatesStrategy = DuplicatesStrategy.EXCLUDE

    // マニフェストの設定
    manifest {
        attributes(
            "Main-Class" to "com.sumqa.javafx_template.Main"
        )
    }

    from({
        project.configurations.runtimeClasspath.get().map {
            if (it.isDirectory()) it else zipTree(it)
        }
    })
}

tasks.jar {
    enabled = false
    dependsOn(tasks.shadowJar)
}

tasks.register<JavaExec>("runApp") {
    classpath = files(tasks.shadowJar.get().archiveFile)
    mainClass.set("com.sumqa.javafx_template.Launcher")
    jvmArgs = listOf("--enable-native-access=ALL-UNNAMED")
    args = listOf()
}

javafx {
    version = "21.0.6"
    modules = listOf("javafx.controls", "javafx.fxml")
}

dependencies {
    implementation("org.controlsfx:controlsfx:11.2.1")
    testImplementation("org.junit.jupiter:junit-jupiter-api:${junitVersion}")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine:${junitVersion}")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
