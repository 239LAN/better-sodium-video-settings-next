# Porting and compatibility notes: Minecraft 26.1–26.3 (Fabric)

The main branch ports the mod from Minecraft 1.21.11 / Architectury to Fabric. The baseline is Minecraft 26.3;
the current build supports Minecraft 26.1, 26.1.1, 26.1.2, 26.2 and 26.3.

## Build changes

| Item | 1.21.x branch | main branch |
| --- | --- | --- |
| Platform | Architectury (Fabric + NeoForge) | Fabric only |
| Minecraft | 1.21.11 | 26.3 |
| Mappings | Yarn + NeoForge patch | None (26.x ships unobfuscated) |
| Loom | `dev.architectury.loom` 1.11-SNAPSHOT | `net.fabricmc.fabric-loom` 1.19.7 (no-remap) |
| Gradle | 8.x | 9.8.2 |
| Java | 21 | 25 |
| Loader | Fabric Loader 0.18.4 | Fabric Loader 0.20.1 |

The `common`, `fabric` and `neoforge` subprojects were collapsed into a single Fabric module. Architectury API is no longer
used; the only platform call the mod needed (`Platform.isModLoaded`) is no longer required because Reese's Sodium Options
now intercepts Sodium's screen itself.

## Code changes

- Names were migrated from Yarn to the official (Mojang) names that Minecraft 26.3 ships with. For example
  `VideoOptionsScreen` became `net.minecraft.client.gui.screens.options.VideoSettingsScreen`, and `Text` became
  `Component`.
- `MixinOptionsScreen` redirects `OptionsScreen#openScreenButton` during `init`. When the button title is the vanilla
  `options.video` entry, it creates a vanilla `VideoSettingsScreen` and ignores the screen supplier installed by Sodium.
  This target is shared by Minecraft 26.1 through 26.3, unlike the version-specific lambda methods (`lambda$init$2` in
  26.1 and 26.3, `lambda$init$3` in 26.2).
- `MixinVideoSettingsScreen` replaces the inherited `OptionsSubScreen#addFooter()` with a two-button row:
  "Sodium Video Settings" and "Done". The Sodium button calls
  `net.caffeinemc.mods.sodium.client.gui.VideoSettingsScreen#createScreen(Screen)` reflectively, so the mod has no
  compile-time Sodium dependency.
- The old `getOptions()` / `getChunkBuilderMode()` injection was dropped: 26.3 no longer has a chunk builder mode option.
- `fabric.mod.json` is client-only, requires Java 25, Minecraft `>=26.1 <26.4` and Sodium.

## Runtime verification

Tested in Fabric development clients with:

- Minecraft 26.1.1, Fabric Loader 0.20.1, Fabric API 0.155.4+26.1.2, Sodium 0.8.9
- Minecraft 26.2, Fabric Loader 0.20.1, Fabric API 0.161.1+26.2, Sodium 0.9.4-beta.1
- Minecraft 26.3, Fabric Loader 0.20.1, Fabric API 0.169.0+26.3, Sodium 0.9.4-beta.3

Results:

1. Options → "Video Settings..." opens the vanilla `VideoSettingsScreen`, not Sodium's screen.
2. The vanilla video settings screen shows a "Sodium Video Settings" button next to "Done".
3. Pressing that button opens Sodium's `VideoSettingsScreen`.

## Building

```bash
./gradlew build
```

The output jar is `build/libs/bsvsbn-1.1.0.jar`.
