# Porting notes: Minecraft 26.3 (Fabric)

This branch ports the mod from Minecraft 1.21.11 / Architectury to Minecraft 26.3 on Fabric.

## Build changes

| Item | 1.21.x branch | 26.3-fabric branch |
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
- `MixinOptionsScreen` targets `OptionsScreen#lambda$init$2`, the lambda behind the vanilla "Video Settings..." button.
  Mixin applies the **lowest priority injector first**, so the mixin uses `priority = -5000` to cancel the lambda before
  Sodium's own handler (default priority 1000) can replace the screen with Sodium's GUI.
- `MixinVideoSettingsScreen` replaces the inherited `OptionsSubScreen#addFooter()` with a two-button row:
  "Sodium Video Settings" and "Done". The Sodium button calls
  `net.caffeinemc.mods.sodium.client.gui.VideoSettingsScreen#createScreen(Screen)` reflectively, so the mod has no
  compile-time Sodium dependency.
- The old `getOptions()` / `getChunkBuilderMode()` injection was dropped: 26.3 no longer has a chunk builder mode option.
- `fabric.mod.json` is client-only, requires Java 25, Minecraft `~26.3` and Sodium.

## Runtime verification

Tested in a Fabric development client with:

- Minecraft 26.3
- Fabric Loader 0.20.1
- Fabric API 0.169.0+26.3
- Sodium 0.9.4-beta.3

Results:

1. Options → "Video Settings..." opens the vanilla `VideoSettingsScreen`, not Sodium's screen.
2. The vanilla video settings screen shows a "Sodium Video Settings" button next to "Done".
3. Pressing that button opens Sodium's `VideoSettingsScreen`.

## Building

```bash
./gradlew build
```

The output jar is `build/libs/bsvsb-4.0.0+26.3.jar`.
