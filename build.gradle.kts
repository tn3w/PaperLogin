plugins {
    java
    id("xyz.jpenilla.run-paper") version "3.1.0"
}

group = "dev.tn3w"
version = "1.1"

repositories {
    mavenCentral()
    maven("https://repo.papermc.io/repository/maven-public/")
}

dependencies {
    compileOnly("io.papermc.paper:paper-api:26.3.build.277-stable")
    compileOnly("redis.clients:jedis:8.1.0")
}

java.toolchain.languageVersion = JavaLanguageVersion.of(21)

tasks {
    processResources {
        filesMatching("plugin.yml") { expand("version" to project.version) }
    }
    runServer {
        minecraftVersion("1.21.3")
    }
}
