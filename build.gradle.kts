import me.modmuss50.mpp.ReleaseType
import me.modmuss50.mpp.platforms.modrinth.ModrinthEnvironment

plugins {
    alias(libs.plugins.multimod)
}

group = properties["maven_group"] as String
version = properties["version"] as String

multimod {
    id = providers.gradleProperty("mod_id")
    name = providers.gradleProperty("mod_name")
    description = providers.gradleProperty("mod_description")

    archivesBaseName = providers.gradleProperty("archives_base_name")

    minecraft {
        minecraft = libs.minecraft
    }

    resourceConfiguration.defaults()

    neoForgeVersion = libs.versions.neoforge

    modPublishing {
        base {
            changelog = file("CHANGELOG.md").readText()
            type = providers.gradleProperty("release_type").map { ReleaseType.of(it) }
        }

        modrinth {
            accessToken = providers.gradleProperty("MODRINTH_API_TOKEN")
            projectId = providers.gradleProperty("modrinth_project_id")
            minecraftVersions.addAll(libs.versions.minecraft.release.get().split(","))

            environment = ModrinthEnvironment.CLIENT_OR_SERVER
        }

        github {
            accessToken = providers.gradleProperty("GITHUB_API_PUBLISH_TOKEN")
            repository = providers.gradleProperty("github_repository")
            commitish = providers.gradleProperty("git_branch")
        }
    }

    publishing {
        maven {
            name = "eclipseisoffline"
            url = uri("https://maven.eclipseisoffline.xyz/releases")
            credentials(PasswordCredentials::class)
        }
    }
}
