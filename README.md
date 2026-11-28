# Sharpness Rework

**Minecraft 1.21.1 • NeoForge 21.1.187+ • v1.3.0**

Configurable linear percentage-based damage bonuses for five vanilla enchantments. Install one JAR in mods; no manual datapacks or editing other mods.

## Enchantments

| Enchantment | Default per level | Level V multiplier |
| --- | ---: | ---: |
| Sharpness | +10% | 1.5x |
| Smite | +20% | 2x |
| Bane of Arthropods | +20% | 2x |
| Power | +25% | 2.25x |
| Impaling | +20% | 2x |

Formula: incoming damage at the enchantment's processing stage × (1 + level × percentPerLevel / 100). Scaling is linear per enchantment. If multiple effects apply, their multipliers may stack sequentially. Armor, attack cooldown, projectile velocity, critical hits and other mods can affect final damage. Power replaces the original bow damage effect, not the projectile's final rounded damage.

Original target restrictions and non-damage effects (including Bane's slowness) are retained. The mod only replaces a positive contribution made by one of the five selected enchantments; a condition that does not apply leaves damage unchanged. It does not change level caps, enchantment availability, or registry IDs. Apothic Enchanting can still handle higher levels, and Apotheosis can supply effective level bonuses.

## Configuration

After the first launch, close Minecraft and edit `config/sharpness-rework.toml` in your instance (or the dedicated server's config directory). Example:

```toml
enabled = true

[sharpness]
enabled = true
percentPerLevel = 10.0

[smite]
enabled = true
percentPerLevel = 20.0

[bane_of_arthropods]
enabled = true
percentPerLevel = 20.0

[power]
enabled = true
percentPerLevel = 25.0

[impaling]
enabled = true
percentPerLevel = 20.0
```

Set each percentPerLevel independently (0–1000). Zero removes that positive damage bonus; enabled = false restores the original enchantment effect. The global enabled switch disables the entire rework. Restart the game/server after editing; no rebuild required. Server-side settings control gameplay.

## Compatibility

- NeoForge 21.1.187 or later in the 21.1 series; Java 21.
- Apothic Enchanting 1.5.2+, Apotheosis 8.5.2+, Apothic Attributes 2.7.0+: optional dependencies, intended compatibility, not yet tested in-game.
- No replacement enchantment JSON is shipped in v1.3.0, avoiding direct data-resource conflicts with these mods.
- Mods that replace vanilla damage processing or add multiple custom damage effects to the same enchantment may interact differently: the rework replaces the enchantment's aggregate positive contribution.
- Install on server and clients for multiplayer. Fabric and Forge are not supported.

## Install / upgrade

1. Download the JAR from the successful [Actions build](https://github.com/honzasa/sharpness-rework/actions).
2. Remove all previous Sharpness Rework JARs; do not keep v1.1.0 alongside v1.3.0.
3. Put the new JAR in mods and launch Minecraft.
4. Edit the config if desired and restart.

## Build and verification

Requires Java 21 and Gradle 9.2.1. Run:

```sh
gradle clean build
```

Output: `build/libs/SharpnessRework-1.21.1-1.3.0-neoforge.jar`.

GitHub Actions compiles the Java mod, runs scaling tests and uploads the JAR. Runtime tests remain required: test all five enchantments, valid/invalid targets, disabled config, high levels, and a modpack with Apothic Enchanting and Apotheosis. Use identical equipment and targets, full cooldown, no random modifiers. Compare measured damage rather than tooltip values.

## Implementation

NeoForge Java mod using a Mixin on Enchantment.modifyDamage. It records incoming damage, allows the original conditional effect to execute, then replaces its positive contribution for supported registry IDs with the configured multiplier. The previous low-code JSON override is removed. No original mod JAR is redistributed.

MIT license. Not affiliated with Mojang or Apotheosis.
