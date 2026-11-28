package io.github.honzasa.sharpnessrework;

import java.util.Locale;
import net.minecraft.ChatFormatting;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

public final class DamageTooltip {
    private DamageTooltip() {}

    public static void onTooltip(ItemTooltipEvent event) {
        var player = event.getEntity();
        var stack = event.getItemStack();
        if (player == null || !player.level().isClientSide || !ReworkConfig.showTooltips()
                || stack.isEmpty() || stack.is(Items.ENCHANTED_BOOK)) return;
        var registry = player.registryAccess().registryOrThrow(Registries.ENCHANTMENT);
        var enchantments = stack.getAllEnchantments(registry.asLookup());
        boolean heading = false;
        for (var entry : enchantments.entrySet()) {
            var id = registry.getKey(entry.getKey().value());
            var rule = ReworkConfig.rule(id);
            int level = entry.getIntValue();
            if (rule == null || level <= 0) continue;
            if (!heading) {
                event.getToolTip().add(Component.translatable("tooltip.sharpness_rework.heading")
                        .withStyle(ChatFormatting.DARK_GRAY));
                heading = true;
            }
            String percent = number(DamageScaling.bonusFraction(level, rule) * 100.0);
            var text = Component.translatable("tooltip.sharpness_rework.bonus",
                    Enchantment.getFullname(entry.getKey(), level), percent)
                    .withStyle(ChatFormatting.GREEN);
            if (id.getPath().equals("smite") || id.getPath().equals("bane_of_arthropods") || id.getPath().equals("impaling")) {
                text.append(Component.translatable("tooltip.sharpness_rework.conditional").withStyle(ChatFormatting.GRAY));
            }
            event.getToolTip().add(text);
            if (rule.maxBonusDamage() > 0.0) {
                event.getToolTip().add(Component.translatable("tooltip.sharpness_rework.cap",
                        number(rule.maxBonusDamage())).withStyle(ChatFormatting.GRAY));
            }
        }
    }

    private static String number(double value) {
        return value >= 1e7 ? String.format(Locale.ROOT, "%.2e", value)
                : String.format(Locale.ROOT, "%.2f", value);
    }
}
