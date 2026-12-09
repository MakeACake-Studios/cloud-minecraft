# BetterCloud Minecraft

[![License](https://img.shields.io/github/license/MakeACake-Studios/bettercloud-minecraft)](LICENSE)
[![Build](https://img.shields.io/github/actions/workflow/status/MakeACake-Studios/bettercloud-minecraft/build.yml?logo=github)](https://github.com/MakeACake-Studios/bettercloud-minecraft/actions/workflows/build.yml)

BetterCloud Minecraft is an independent open-source fork of
[Incendo's cloud-minecraft](https://github.com/Incendo/cloud-minecraft),
maintained by [MakeACake Studios](https://github.com/MakeACake-Studios).
It is not affiliated with or endorsed by Incendo.

The project provides Minecraft integrations for Cloud Command Framework, with a
focus on timely Minecraft/Paper compatibility and a separate release cycle.
Cloud Core remains the official external dependency, `org.incendo:cloud-core`;
BetterCloud does not fork or repackage it.

## Status and compatibility

The initial BetterCloud version is `2.0.2-bettercloud.1`, based on upstream
`074143050bdcd6d5b94dcb356b22e40bd974d9c5`, with the Minecraft 26.4 fixes from
[upstream PR #175](https://github.com/Incendo/cloud-minecraft/pull/175).

Java packages remain `org.incendo.cloud.*`, and artifact IDs remain `cloud-*`.
Existing Java imports do not need to change when replacing the corresponding
upstream Minecraft artifacts. This does not imply compatibility with every
Minecraft server or all future upstream releases.

**Choose either BetterCloud or the upstream Minecraft integrations, not both.**
Their different Maven groups do not prevent duplicate classes because the Java
packages are shared. The official Cloud Core dependency is shared and should
not be replaced with a BetterCloud coordinate.

The new Minecraft 26.4 argument path currently uses Paper-specific APIs.
Console-only smoke tests are not proof of player visibility, authenticated signed
messages, client command-tree delivery, network round-trips, or non-Paper 26.4
compatibility.

## Local artifacts

The configured Maven group is `io.github.makeacake-studios`.
This is not a claim that the namespace has been verified with Maven Central or
that these artifacts are available there. No BetterCloud remote release pipeline
or credentials have been configured; the build workflow performs checks only.
Inherited Gradle remote-publication tasks still exist and must not be used for
this local initialization.

Build and publish to the isolated, project-local Maven repository:

```shell
./gradlew clean build
./gradlew -I gradle/local-publish.init.gradle publishAllPublicationsToBetterCloudLocalRepository
```

Artifacts are written to `build/bettercloud-local-repo`, not Maven Central or
the user's shared Maven local repository. The development-only init script
allows an uncommitted, untagged checkout and does not require signing keys.
It rejects other task selectors and publication destinations. Normal builds
retain the original release safeguards; do not use generic `publish` tasks for
this local check.

To try the artifacts in a separate Gradle project:

```kotlin
repositories {
    mavenCentral()
    maven {
        url = uri("/absolute/path/to/bettercloud-minecraft/build/bettercloud-local-repo")
    }
}

dependencies {
    implementation(platform("io.github.makeacake-studios:cloud-minecraft-bom:2.0.2-bettercloud.1"))
    implementation("io.github.makeacake-studios:cloud-paper")
}
```

Also configure the compile-only API dependencies and repositories for your
target server, as in `examples/`. In particular, Brigadier is provided by the
server, not bundled or exposed as a transitive BetterCloud dependency.

For example, imports still use both the Minecraft integration and official Core:

```java
import org.incendo.cloud.paper.PaperCommandManager;
import org.incendo.cloud.execution.ExecutionCoordinator;
```

The server provides platform APIs at runtime. Use the Java version required by
your server; Paper 26.x requires Java 25. Library bytecode targets alone do not
establish the minimum Java version for a server/plugin combination.

## Modules

| Module | Purpose |
|---|---|
| `cloud-brigadier` | Integration with [Mojang Brigadier](https://github.com/Mojang/brigadier) |
| `cloud-bukkit` | Bukkit integration, parsers, and the base for Paper support |
| `cloud-paper` | Modern and legacy [Paper](https://papermc.io/software/paper) integrations |
| `cloud-velocity` | [Velocity](https://papermc.io/software/velocity) integration |
| `cloud-sponge7` | [Sponge API](https://spongepowered.org) v7 integration |
| `cloud-bungee` | BungeeCord integration |
| `cloud-cloudburst` | Cloudburst integration |
| `cloud-minecraft-extras` | Optional [Adventure](https://github.com/KyoriPowered/adventure)-based extras |
| `cloud-minecraft-signed-arguments` | Shared signed-argument support |
| `cloud-paper-signed-arguments` | Paper signed-argument integration |
| `cloud-minecraft-bom` | BOM aligning BetterCloud Minecraft modules |

Runnable examples are under `examples/`. They use the local library projects,
not a published BetterCloud release.

## Documentation and provenance

- [BetterCloud repository](https://github.com/MakeACake-Studios/bettercloud-minecraft)
- [BetterCloud issue tracker](https://github.com/MakeACake-Studios/bettercloud-minecraft/issues)
- [Original cloud-minecraft project](https://github.com/Incendo/cloud-minecraft)
- [Upstream Minecraft documentation](https://cloud.incendo.org/minecraft) — API
  reference for the original project, not BetterCloud-specific release documentation
- [Upstream JavaDoc](https://javadoc.io/doc/org.incendo) — original Incendo artifacts

BetterCloud is distributed under the [MIT License](LICENSE).
The original Incendo copyright notices, license headers, and Git history are
preserved. The MakeACake Studios project identity does not replace authorship
notices in inherited code.
