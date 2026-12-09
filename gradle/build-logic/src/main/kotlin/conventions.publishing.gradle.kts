import org.incendo.cloudbuildlogic.city
import org.incendo.cloudbuildlogic.jmp

plugins {
    id("org.incendo.cloud-build-logic.publishing")
}

if (!name.endsWith("-bom")) {
    dependencies {
        JavaPlugin.API_CONFIGURATION_NAME(platform(project(":cloud-minecraft-bom")))
    }
}

indra {
    github("MakeACake-Studios", "bettercloud-minecraft") {
        ci(true)
    }
    mitLicense()

    configurePublications {
        pom {
            name.set("BetterCloud Minecraft - ${project.name}")
            description.set("BetterCloud Minecraft, an independent fork of Incendo Cloud Minecraft integrations")
            organization {
                name.set("MakeACake Studios")
                url.set("https://github.com/MakeACake-Studios")
            }
            developers {
                jmp()
                city()
            }
        }
    }
}

publishing {
    repositories {
        maven {
            name = "BetterCloudLocal"
            url = rootProject.layout.buildDirectory.dir("bettercloud-local-repo").get().asFile.toURI()
        }
    }
}

javadocLinks {
    defaultJavadocProvider = "https://www.javadocs.dev/{group}/{name}/{version}"
    exclude(libs.immutablesValueAnnotations)
    exclude(libs.immutablesAnnotate)
}
