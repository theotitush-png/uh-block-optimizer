# Uh Block Optimizer

A client-side Fabric mod project for Minecraft **1.21.11**.

## Current status
This is the initial project scaffold. The first milestone is a clean, client-only foundation.

## Design goals
- Improve the feel and responsiveness of normal block placement.
- Keep vanilla input behavior and server-authoritative placement rules intact.
- Do not increase packet rates, automate placement, bypass cooldowns, or evade server anti-cheat.
- Keep the mod lightweight and compatible with multiplayer servers that allow ordinary client-side mods.

## Build
Requires JDK 21 and Gradle.

```sh
gradle build
```

The distributable jar will be in `build/libs/`.

## Version notes
Minecraft, Yarn, Fabric Loader, and Loom versions are centralized in `gradle.properties`. If a listed mapping or plugin build is unavailable in your environment, update that property to a published build for Minecraft 1.21.11.
