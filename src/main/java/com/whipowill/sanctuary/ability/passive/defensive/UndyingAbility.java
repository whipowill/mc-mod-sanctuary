package com.whipowill.sanctuary.ability.passive.defensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.sound.SoundEvents;

public class UndyingAbility implements Ability {


    private final SanctuaryConfig.UndyingConfig undyingConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.undyingConfig;
    private boolean abilityUsed = false;

    @Override
    public String getName() {
        return undyingConfig.name;
    }

    @Override
    public AbilityType getAbilityType() {
        return AbilityType.PASSIVE;
    }

    @Override
    public AbilitySubType getAbilitySubType() {
        return AbilitySubType.DEFENSIVE;
    }


    @Override
    public void onDamaged(LivingEntity entity, DamageSource source, float amount) {
        if (entity.getHealth() <= entity.getMaxHealth()/2 && !this.abilityUsed) {
            entity.playSound(SoundEvents.ITEM_TOTEM_USE, 1f, 1f);
            entity.setHealth(entity.getMaxHealth());
            entity.clearStatusEffects();
            entity.addStatusEffect(new StatusEffectInstance(StatusEffects.REGENERATION, undyingConfig.regenerationDuration, undyingConfig.regenerationAmplifier));
            entity.addStatusEffect(new StatusEffectInstance(StatusEffects.ABSORPTION, undyingConfig.absorptionDuration, undyingConfig.absorptionAmplifier));
            entity.addStatusEffect(new StatusEffectInstance(StatusEffects.FIRE_RESISTANCE, undyingConfig.fireResistanceDuration, 0));
            entity.world.sendEntityStatus(entity, (byte)35);

            abilityUsed = true;
        }
    }
}
