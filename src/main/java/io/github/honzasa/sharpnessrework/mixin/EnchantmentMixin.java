package io.github.honzasa.sharpnessrework.mixin;

import com.llamalad7.mixinextras.sugar.Share;
import com.llamalad7.mixinextras.sugar.ref.LocalFloatRef;
import io.github.honzasa.sharpnessrework.DamageScaling;
import io.github.honzasa.sharpnessrework.ReworkConfig;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Enchantment.class)
public abstract class EnchantmentMixin {
    @Inject(method = "modifyDamage", at = @At("HEAD"))
    private void sharpnessRework$capture(ServerLevel world, int level, ItemStack tool,
            Entity target, DamageSource source, MutableFloat damage, CallbackInfo ci,
            @Share("sharpnessReworkBefore") LocalFloatRef before) {
        before.set(damage.floatValue());
    }

    @Inject(method = "modifyDamage", at = @At("RETURN"))
    private void sharpnessRework$apply(ServerLevel world, int level, ItemStack tool,
            Entity target, DamageSource source, MutableFloat damage, CallbackInfo ci,
            @Share("sharpnessReworkBefore") LocalFloatRef before) {
        var registry = world.registryAccess().registryOrThrow(Registries.ENCHANTMENT);
        var id = registry.getKey((Enchantment) (Object) this);
        double percent = ReworkConfig.percent(id);
        if (percent >= 0.0) {
            damage.setValue(DamageScaling.replaceBonus(before.get(), damage.floatValue(), level, percent));
        }
    }
}
