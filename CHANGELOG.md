# Changelog

## 2.0.2 — prepared, not published

First independent Cloud release prepared by MakeACake Studios, based on
Incendo/cloud-minecraft commit `074143050bdcd6d5b94dcb356b22e40bd974d9c5`.

### Fixed

- Minecraft 26.4 native argument resolution through Paper's SerializableArgument
  API, including Brigadier wrappers, configurable arguments, invocation contexts,
  parsing, and suggestions.
- Minecraft 26.4 signed message argument resolution.
- Native argument class caching by namespaced key, retaining singleton instances
  and the older ArgumentTypeInfos path.

These changes originate in [Incendo/cloud-minecraft PR #175](https://github.com/Incendo/cloud-minecraft/pull/175);
the three original commits were cherry-picked with attribution.

### Distribution

- Prepared coordinates: `io.github.MakeACake-Studios:cloud-*:2.0.2`.
- Java packages remain `org.incendo.cloud.*`; Cloud Core remains the official
  `org.incendo:cloud-core:2.1.0` dependency.
- Original MIT license and copyright notices are preserved.

### Verification and limitations

The migrated implementation passed 164 library tests and console-only probes on
Paper 26.4 builds 50, 51, and 57, Paper 26.3 build 273, and Paper 26.2 build 135.
This is not verification of connected players, visibility-sensitive suggestions,
authenticated signed player contexts, client command-tree delivery, network
round-trips, or non-Paper 26.4 servers. These results concern the migrated library
code, not a remotely published artifact.
