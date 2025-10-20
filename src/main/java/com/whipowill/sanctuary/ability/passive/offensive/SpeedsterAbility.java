package com.whipowill.sanctuary.ability.passive.offensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;

public class SpeedsterAbility implements Ability {

    private final SanctuaryConfig.SpeedsterConfig speedsterConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.speedsterConfig;

    @Override
    public String getName() {
        return speedsterConfig.name;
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
    public void passiveApply(MobEntity mobEntity) {
        mobEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, 100, speedsterConfig.amplifier));
    }
}
