# RyuClient — Nebula

**MADE BY ARCHIVERYUZO** — a purple Nebula-themed **client-side Fabric mod** for Minecraft Java 1.21.11. The repository is designed to be edited from a tablet using GitHub's web interface; GitHub Actions builds the JAR automatically after each push.

## Target setup

- Minecraft Java Edition **1.21.11**
- Fabric Loader **0.18.1**
- Fabric API **0.141.1+1.21.11**
- Java **21**
- Fabric Loom **1.14**
- Mojang mappings

## Current prototype features

| Feature | Current state |
|---|---|
| Nebula click GUI | Implemented; Right Shift opens it |
| Module toggles | Implemented; click a module card |
| Keystrokes HUD | Basic W/A/S/D display |
| Armor HUD | Shows remaining durability for equipped armor |
| Inventory HUD | Basic hotbar item-count display |
| Waypoints | Currently a coordinate readout; saved waypoint management is not implemented yet |
| Zoom | C toggles the module state; FOV zoom effect is not implemented yet |
| Freelook | Module toggle placeholder; independent camera rotation is not implemented |
| Custom Animations | GUI has a Nebula visual style; advanced item animations are not implemented |

This is an early utility-focused source prototype, not a combat client. It does not include target tracking, combat tracers, hit indicators, attack automation, aim assistance, modified combat packets, or anti-cheat bypasses. Use client-side visual features only where the server's rules allow them.

## Build on GitHub (tablet-friendly)

1. Create a new **public or private** repository named `RyuClient` on GitHub.
2. Upload the contents of this folder to the repository root (not the enclosing `ryuclient` folder).
3. Open the **Actions** tab and allow workflows if GitHub asks.
4. Push a commit or select **Build RyuClient → Run workflow**.
5. Open the completed workflow run and download the `RyuClient-Fabric-1.21.11` artifact. The JAR is inside the downloaded artifact ZIP.
6. Install the JAR in the `mods` folder of a Minecraft Java 1.21.11 Fabric profile with Fabric API installed.

The build workflow uses GitHub-hosted runners, so you do not need Gradle or a PC locally. Your tablet still needs a launcher that supports Minecraft Java + Fabric to run the mod.

## Controls

- **Right Shift** — open/close the Nebula GUI
- **C** — hold to toggle the Zoom module state (actual zoom effect is a future task)
- Click a module card in the GUI to toggle its enabled state.

## Project structure

```text
RyuClient/
├── .github/workflows/build.yml
├── src/
│   ├── client/java/com/ryuclient/
│   │   ├── RyuClient.java
│   │   ├── ModuleManager.java
│   │   └── NebulaScreen.java
│   └── main/resources/
│       ├── fabric.mod.json
│       └── assets/ryuclient/lang/en_us.json
├── build.gradle
├── gradle.properties
└── settings.gradle
```

## License

MIT. See `LICENSE`.
