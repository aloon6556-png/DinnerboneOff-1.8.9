plugins {
    id("fabric-loom") version "1.18-SNAPSHOT"
    id("ploceus") version "1.18-SNAPSHOT"
}

val minecraftVersion = property("minecraft_version").toString()
version = "${property("mod_version")}+$minecraftVersion"
base.archivesName = "dinnerboneoff"

dependencies {
    minecraft("com.mojang:minecraft:$minecraftVersion")
    mappings(ploceus.featherMappings(property("feather_build").toString()))
    modImplementation("net.fabricmc:fabric-loader:${property("loader_version")}")
}

tasks {
    withType<JavaCompile>().configureEach {
        options.encoding = "UTF-8"
        options.release = 8
    }
    processResources {
        val props = mapOf("version" to project.version.toString())
        inputs.properties(props)
        filesMatching("fabric.mod.json") { expand(props) }
    }
}
