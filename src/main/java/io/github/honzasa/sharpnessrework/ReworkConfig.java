package io.github.honzasa.sharpnessrework;

import java.util.Map;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.ModConfigSpec;

public final class ReworkConfig {
    private record Entry(ModConfigSpec.BooleanValue enabled, ModConfigSpec.DoubleValue percent) {}
    public static final ModConfigSpec SPEC;
    private static final ModConfigSpec.BooleanValue ENABLED;
    private static final Map<String, Entry> ENCHANTMENTS;

    static {
        ModConfigSpec.Builder builder = new ModConfigSpec.Builder();
        ENABLED = builder.comment("Disable to restore the original damage effects.")
                .define("enabled", true);
        ENCHANTMENTS = Map.of(
                "sharpness", entry(builder, "sharpness", 10.0),
                "smite", entry(builder, "smite", 20.0),
                "bane_of_arthropods", entry(builder, "bane_of_arthropods", 20.0),
                "power", entry(builder, "power", 25.0),
                "impaling", entry(builder, "impaling", 20.0));
        SPEC = builder.build();
    }

    private static Entry entry(ModConfigSpec.Builder builder, String key, double defaultPercent) {
        builder.push(key);
        var enabled = builder.comment("False leaves the original effect unchanged.")
                .define("enabled", true);
        var percent = builder.comment("Linear percentage per effective enchantment level. 10 = +10% per level.")
                .defineInRange("percentPerLevel", defaultPercent, 0.0, 1000.0);
        builder.pop();
        return new Entry(enabled, percent);
    }

    // Negative means leave the original effect intact. Zero is a valid configured bonus.
    public static double percent(ResourceLocation id) {
        if (id == null || !id.getNamespace().equals("minecraft") || !SPEC.isLoaded() || !ENABLED.get()) {
            return -1.0;
        }
        Entry entry = ENCHANTMENTS.get(id.getPath());
        return entry != null && entry.enabled().get() ? entry.percent().get() : -1.0;
    }

    private ReworkConfig() {}
}
