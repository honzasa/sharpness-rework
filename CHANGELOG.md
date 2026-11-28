# Changelog

## 1.5.0 — Tooltips and Advanced Scaling
- Added English and Czech theoretical damage tooltips using effective gameplay enchantment levels.
- Added per-enchantment LINEAR, COMPOUND, POWER and DIMINISHING curves.
- Added independent scaling-level, percentage and absolute bonus caps, off by default.
- Switched to synchronized SERVER config; retained filename and existing default percentages.
- Expanded scaling tests and updated CI, README and version metadata.
- In-game testing still required.

## 1.3.0 — Configuration and Enchantment Expansion
- Replaced the low-code Sharpness JSON override with runtime Java damage scaling.
- Added individual percentage values and enable switches for Sharpness, Smite, Bane of Arthropods, Power and Impaling.
- Added global enable switch and automatic NeoForge TOML configuration.
- Preserved original damage conditions, non-damage effects and enchantment IDs.
- Removed the conflicting Sharpness resource definition.
- Added Java 21 / Gradle build, scaling tests and updated CI.
- Optional Apothic integration retained; in-game compatibility still needs testing.

## 1.1.0
- Optional Apothic dependencies, README, reproducible build.
- Sharpness +10% per level.

## 1.0.0
- Initial NeoForge low-code JAR.
