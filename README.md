# Sharpness Rework

**Minecraft 1.21.1 • NeoForge • v1.1.0**

A lightweight mod that replaces Sharpness's flat damage bonus with a linear percentage multiplier. Install one JAR in `mods/`; no manual datapack installation or changes to other mod JARs are required.

## Damage

At the Sharpness effect stage, `damage × (1 + 0.10 × level)`.

| Sharpness | Bonus | Example: 20 damage |
| --- | ---: | ---: |
| I | +10% | 22 |
| V | +50% | 30 |
| X | +100% | 40 |
| XX | +200% | 60 |
| L | +500% | 120 |

These are theoretical values before other modifiers, armor, cooldown and critical hits. The bonus is linear, not compounded per level. The mod does not add a new enchantment ID or increase the level cap itself.

## Compatibility

| Mod / environment | Support |
| --- | --- |
| Minecraft 1.21.1 + NeoForge 21.1.187+ (21.1.x) | Target platform; no additional mod required |
| Apothic Enchanting 1.5.2+ | Optional load-order declaration; definition matches the supplied 1.5.2 Sharpness JSON except for the damage effect |
| Apotheosis 8.5.2+ | Optional load-order declaration; intended to work with gem/affix enchantment bonuses |
| Apothic Attributes 2.4.0+ | Optional load-order declaration; actual modifier interactions require testing |
| Other weapon mods | Expected to work if they use normal Minecraft enchantment damage processing; not tested |
| Other Sharpness-overriding mods/datapacks | Potential conflict: only one winning definition is loaded |

**Status:** static checks passed; no in-game compatibility tests have been run. Dependency ordering is declared, but resource priority and effective levels must be confirmed in a real modpack. Version ranges are intended targets, not a guarantee of compatibility with every newer release.

The definition preserves Apothic Enchanting 1.5.2's lack of an `exclusive_set`, so Sharpness is not itself marked exclusive even when this mod is installed alone; other enchantments may still impose restrictions. Its base `max_level` remains 5; Apothic Enchanting may override the cap. No custom Java runtime code, Mixins or external libraries are bundled.

## Installation

1. Download the matching JAR from the GitHub Actions build artifact or build it below.
2. Remove any older Sharpness Rework JAR from `mods/`.
3. Put the new JAR in your Minecraft 1.21.1 NeoForge instance's `mods/` folder. For multiplayer, install the same mod on server and clients.
4. Keep Apothic Enchanting and its dependencies if your modpack uses them.
5. Back up your world before changing mods. Start Minecraft and test a clean weapon against an unarmored target with full attack cooldown.

For a controlled test, compare the same weapon without enchantment and with Sharpness V. The intended ratio is 1.5 at the enchantment stage. Verify high levels separately with Apothic Enchanting. If damage remains additive, check `logs/latest.log` and competing resource definitions. The mod has no in-game config or custom tooltip.

## Build from source

Requires Python 3.11+ (no Gradle or Java compilation needed).

Windows:

```powershell
py -3 build.py
```

Linux/macOS:

```sh
python3 build.py
```

Output: `dist/SharpnessRework-1.21.1-1.1.0-neoforge.jar`.

To adjust scaling, edit `src/main/resources/data/minecraft/enchantment/sharpness.json`: set `base` to `1 + bonus`, and `per_level_above_first` to `bonus` (e.g. 1.05 and 0.05 for 5%). Rebuild and restart. The version and metadata are in `src/main/resources/META-INF/neoforge.mods.toml`.

## How it works

NeoForge's `lowcodefml` loader packages data as a mod. The replacement `minecraft:sharpness` definition uses the native `minecraft:multiply` enchantment value effect. Existing Sharpness items retain the same registry ID. No original mod JAR is redistributed.

References: [NeoForge mod metadata](https://docs.neoforged.net/docs/1.21.1/gettingstarted/modfiles/), [NeoForge resources](https://docs.neoforged.net/docs/1.21.1/resources/), [Apothic Enchanting](https://www.curseforge.com/minecraft/mc-mods/apothic-enchanting).

## License

MIT for this project's original files; third-party game definitions retain their respective rights. Not affiliated with Mojang or the Apotheosis project.
