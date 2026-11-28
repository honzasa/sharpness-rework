package io.github.honzasa.sharpnessrework;

import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;
import io.github.honzasa.sharpnessrework.DamageScaling.Mode;
import io.github.honzasa.sharpnessrework.DamageScaling.Rule;

public final class ReworkConfig {
    private record Entry(ModConfigSpec.BooleanValue enabled, ModConfigSpec.DoubleValue percent,
            ModConfigSpec.EnumValue<Mode> mode, ModConfigSpec.DoubleValue exponent,
            ModConfigSpec.IntValue maxLevel, ModConfigSpec.DoubleValue maxPercent,
            ModConfigSpec.DoubleValue maxDamage) {}
    public static final ModConfigSpec SPEC;
    private static final ModConfigSpec.BooleanValue ENABLED;
    private static final ModConfigSpec.BooleanValue SHOW_TOOLTIPS;
    private static final Map<String, Entry> ENCHANTMENTS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        ENABLED = builder.comment("Disable to restore original damage effects.").define("enabled", true);
        SHOW_TOOLTIPS = builder.comment("Show theoretical bonus on enchanted equipment.").define("showTooltips", true);
        ENCHANTMENTS = Map.of(
                "sharpness", entry(builder, "sharpness", 10.0),
                "smite", entry(builder, "smite", 20.0),
                "bane_of_arthropods", entry(builder, "bane_of_arthropods", 20.0),
                "power", entry(builder, "power", 25.0),
                "impaling", entry(builder, "impaling", 20.0));
        SPEC = builder.build();
    }

    private static Entry entry(ModConfigSpec.Builder b, String key, double defaultPercent) {
        b.push(key);
        var enabled = b.comment("False leaves the original effect unchanged.").define("enabled", true);
        var percent = b.comment("Percentage bonus at level 1; 10 means +10%.")
                .defineInRange("percentPerLevel", defaultPercent, 0.0, 1000.0);
        var mode = b.comment("LINEAR, COMPOUND, POWER or DIMINISHING.")
                .defineEnum("scalingMode", Mode.LINEAR);
        var exponent = b.comment("Exponent used only by POWER mode.")
                .defineInRange("exponent", 1.5, 0.1, 4.0);
        var level = b.comment("Maximum level counted for scaling; 0 = unlimited. Does not change enchantment level.")
                .defineInRange("maxScalingLevel", 0, 0, Integer.MAX_VALUE);
        var maxPercent = b.comment("Maximum percentage bonus; 0 = unlimited.")
                .defineInRange("maxBonusPercent", 0.0, 0.0, 1000000000.0);
        var maxDamage = b.comment("Maximum extra damage at this effect stage in health points; 0 = unlimited.")
                .defineInRange("maxBonusDamage", 0.0, 0.0, 1000000000.0);
        b.pop();
        return new Entry(enabled, percent, mode, exponent, level, maxPercent, maxDamage);
    }

    public static Rule rule(ResourceLocation id) {
        if (id == null || !id.getNamespace().equals("minecraft") || !SPEC.isLoaded() || !ENABLED.get()) return null;
        Entry e = ENCHANTMENTS.get(id.getPath());
        if (e == null || !e.enabled().get()) return null;
        return new Rule(e.mode().get(), e.percent().get(), e.exponent().get(),
                e.maxLevel().get(), e.maxPercent().get(), e.maxDamage().get());
    }

    public static boolean showTooltips() {
        return SPEC.isLoaded() && ENABLED.get() && SHOW_TOOLTIPS.get();
    }

    private ReworkConfig() {}
}
