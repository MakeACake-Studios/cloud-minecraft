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
    github("MakeACake-Studios", "cloud-minecraft") {
        ci(true)
    }
    mitLicense()

    configurePublications {
        pom {
            name.set("Cloud - ${project.name}")
            description.set("Cloud, an independent MakeACake Studios fork of Incendo Cloud Minecraft integrations")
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
            name = "CloudLocal"
            url = rootProject.layout.buildDirectory.dir("cloud-local-repo").get().asFile.toURI()
        }
    }
}

javadocLinks {
    defaultJavadocProvider = "https://www.javadocs.dev/{group}/{name}/{version}"
    exclude(libs.immutablesValueAnnotations)
    exclude(libs.immutablesAnnotate)
}
