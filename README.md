# Conflict Resolution

A standalone client-side mod for Minecraft (Fabric and NeoForge) that adds a dedicated **Conflict Resolution** page to the Key Binds screen.

## Features

- Adds a **Conflicts...** button to the footer of the vanilla Key Binds screen.
- Lists only bound key mappings that are involved in conflicts, grouped by conflicting key (including groups of 3+ bindings and NeoForge modifier conflicts).
- Rebind a key directly from the list; resolved groups disappear and remaining conflicts regroup immediately.
- Reset a binding to its default, or press Esc while rebinding to unbind it.
- Shows a clear empty state when no key bindings conflict.
- English (`en_us`) and Simplified Chinese (`zh_cn`) translations.

## Supported versions

| Minecraft | Fabric | NeoForge |
|-----------|--------|----------|
| 26.1.2    | yes    | yes      |
| 26.2      | yes    | yes      |
| 26.3      | yes    | yes      |
| 26.4      | yes    | yes      |

Requirements: Java 25, Fabric Loader 0.20.1+ with Fabric API (`26.x`), or NeoForge `26.x`.

## Building

Build the default target (Minecraft 26.4):

```bash
./gradlew build
```

Build a specific Minecraft version:

```bash
./gradlew build -Pminecraft=26.3
./gradlew build -Pminecraft=26.2
./gradlew build -Pminecraft=26.1.2
```

Outputs:

- `fabric/build/libs/ConflictResolution-fabric-<minecraft>.jar`
- `neoforge/build/libs/ConflictResolution-neoforge-<minecraft>.jar`

Per-version dependency versions (Fabric API, NeoForge, NeoForm) live in `gradle.properties`.

## Publishing

`.github/workflows/publish.yml` builds every version in the matrix and publishes the jars.

- Push a tag such as `v1.0.0` to build and publish to Modrinth (project `conflict-resolution`, ID `xsSPIvx8`) and create a GitHub release.
- Or run the **Publish** workflow manually (`workflow_dispatch`) with a version and `publish=true`.

The workflow requires the repository secret `MODRINTH_TOKEN`.

## Project layout

- `common/` – shared client code, mixins, and language files
- `common/src/version/` – small per-version source overlays where the Minecraft API differs
  - `legacy-render` (26.1.2–26.3) / `modern-render` (26.4) – `GuiGraphicsExtractor` entry rendering
  - `entry` – `KeyBindsList.Entry` helper
  - `legacy-screen` (26.1.2) / `modern-screen` (26.2+) – opening screens
- `fabric/` – Fabric metadata, platform helper, access widener
- `neoforge/` – NeoForge metadata, platform helper, access transformer
