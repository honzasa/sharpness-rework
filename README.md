# Sharpness Rework

**Minecraft 1.21.1 · NeoForge 21.1.187+ · v1.5.0**

Configurable damage scaling for five vanilla enchantments. One JAR in mods; no datapack installation.

| Enchantment | Default per level | Level V multiplier |
| --- | ---: | ---: |
| Sharpness | +10% | 1.5x |
| Smite | +20% | 2x |
| Bane of Arthropods | +20% | 2x |
| Power | +25% | 2.25x |
| Impaling | +20% | 2x |

Defaults remain linear and uncapped, matching v1.3.0.

## Configuration

Launch a world or dedicated server once. Edit `config/sharpness-rework.toml` while the game/server is stopped. A world-specific file in `saves/<world>/serverconfig` (or `world/serverconfig` on a dedicated server) can override it. The config now uses NeoForge SERVER type so its values are synced to clients. Existing v1.3.0 global settings use the same filename; back up the config before upgrading.

Example (other enchantments receive their own identical set of keys automatically):

```toml
enabled = true
showTooltips = true

[sharpness]
enabled = true
percentPerLevel = 10.0
scalingMode = "LINEAR"
exponent = 1.5
maxScalingLevel = 0
maxBonusPercent = 0.0
maxBonusDamage = 0.0
```

| Key | Meaning |
| --- | --- |
| enabled | Disable a specific enchantment to restore its original damage effect, or disable all using the global key |
| percentPerLevel | 0–1000; bonus at level I |
| scalingMode | LINEAR / COMPOUND / POWER / DIMINISHING |
| exponent | 0.1–4; POWER only |
| maxScalingLevel | 0 = unlimited; caps only the level used in this calculation |
| maxBonusPercent | 0 = unlimited; caps percentage bonus, not total damage |
| maxBonusDamage | 0 = unlimited; caps added damage in health points, not total hit damage |
| showTooltips | Global toggle for bonus preview |

No rebuild required. Restart or re-enter the world after editing.

## Scaling modes

Let n be the effective enchantment level (limited by maxScalingLevel if set), p the configured percentage divided by 100, and e the exponent. The bonus fraction is:

- LINEAR: p × n
- COMPOUND: (1 + p)^n − 1
- POWER: p × n^e
- DIMINISHING: p × log2(1 + n)

Each mode gives the same bonus at level I. Damage at the enchantment stage is incoming damage plus the smaller of the calculated bonus and configured absolute bonus cap. Percentage cap is applied first. Caps do not reduce the incoming hit. Multiple applicable effects can stack sequentially; actual damage depends on other modifiers and targets.

## Tooltips

Enchanted equipment displays a separate theoretical damage bonus line per supported enchantment, using the NeoForge gameplay enchantment levels (including modifiers reported by other mods). Conditional effects are labeled, and any absolute damage cap is shown separately. Tooltips do not attempt to predict armor, cooldown, projectile speed or final damage. English and Czech translations are included. Enchanted books are excluded; tooltips are displayed only with an active player and loaded config.

## Compatibility

- NeoForge 21.1.x (21.1.187+), Java 21.
- Apothic Enchanting 1.5.2+, Apotheosis 8.5.2+, Apothic Attributes 2.7.0+: optional load-order dependencies; intended compatibility, not yet tested in-game.
- No replacement enchantment JSON. Existing target restrictions, non-damage effects, registry IDs and max enchantment levels are not deliberately changed.
- The mixin replaces a positive aggregate damage contribution from a supported enchantment. Mods that replace vanilla processing or change it to a zero/negative contribution may behave differently.
- Install on server and clients. Fabric and Forge are not supported.

## Install / upgrade

Remove previous Sharpness Rework JARs, download the JAR from [Releases](https://github.com/honzasa/sharpness-rework/releases) or a successful [Actions build](https://github.com/honzasa/sharpness-rework/actions), place it in mods, back up your world and launch. Do not mix versions.

## Build and tests

Java 21 is required. The included Gradle Wrapper downloads and verifies Gradle 9.2.1 automatically; no system Gradle installation is needed.

Windows (PowerShell):

```powershell
.\gradlew.bat clean build
```

Linux/macOS:

```sh
./gradlew clean build
```

The release source ZIP includes the wrapper scripts, wrapper JAR and configuration. The mod JAR alone does not include build tools. Gradle wrapper components are supplied under Apache-2.0; see their notices and the official Gradle project.

Output: `build/libs/SharpnessRework-1.21.1-1.5.0-neoforge.jar`.

CI compiles the mod and runs scaling checks for each curve, caps, disabled settings, conditional no-op and overflow. Actual integration still needs game testing: launch with and without Apothic mods, test all five enchantments on eligible/ineligible targets, compare tooltip and measured bonus, test config changes and multiplayer sync.

MIT license. Not affiliated with Mojang or Apotheosis.
