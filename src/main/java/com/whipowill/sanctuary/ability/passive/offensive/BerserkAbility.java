package com.whipowill.sanctuary.ability.passive.offensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;

public class BerserkAbility implements Ability {

    private final SanctuaryConfig.BerserkConfig berserkConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.berserkConfig;

    @Override
    public String getName() {
        return berserkConfig.name;
    }

    @Override
    public AbilityType getAbilityType() {
        return AbilityType.PASSIVE;
    }

    @Override
    public AbilitySubType getAbilitySubType() {
        return AbilitySubType.OFFENSIVE;
    }

    @Override
    public boolean dealsSelfDamage() {
        return true;
    }

    @Override
    public void passiveApply(MobEntity mobEntity) {
        mobEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.STRENGTH,100,berserkConfig.amplifier));
    }

    @Override
    public void onDamaged(LivingEntity entity, DamageSource source, float amount) {
        entity.setHealth(entity.getHealth() - amount);
    }

}
