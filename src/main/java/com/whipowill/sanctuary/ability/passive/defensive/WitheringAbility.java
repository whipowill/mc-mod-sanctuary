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

public class WitheringAbility implements Ability {

    private final SanctuaryConfig.WitheringConfig witheringConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.witheringConfig;

    @Override
    public String getName() {
        return witheringConfig.name;
    }

    @Override
    public AbilityType getAbilityType() {
        return AbilityType.ACTIVE;
    }

    @Override
    public AbilitySubType getAbilitySubType() {
        return AbilitySubType.DEFENSIVE;
    }

    @Override
    public void onDamaged(LivingEntity entity, DamageSource source, float amount) {
        if(source.getAttacker() != null && source.getAttacker().isAlive() && source.getAttacker() instanceof LivingEntity) {
            ((LivingEntity) source.getAttacker()).addStatusEffect(new StatusEffectInstance(StatusEffects.WITHER, witheringConfig.duration, witheringConfig.amplifier));
        }
    }
}
