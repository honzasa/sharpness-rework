package io.github.honzasa.sharpnessrework;

import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(SharpnessRework.MOD_ID)
public final class SharpnessRework {
    public static final String MOD_ID = "sharpness_rework";

    public SharpnessRework(ModContainer container) {
        container.registerConfig(ModConfig.Type.COMMON, ReworkConfig.SPEC,
                "sharpness-rework.toml");
    }
}
