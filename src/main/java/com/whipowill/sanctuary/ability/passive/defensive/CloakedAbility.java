package com.whipowill.sanctuary.ability.passive.defensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;

public class CloakedAbility implements Ability {

    private final SanctuaryConfig.CloakedConfig cloakedConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.cloakedConfig;

    @Override
    public String getName() {
        return cloakedConfig.name;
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
    public void passiveApply(MobEntity mobEntity) {
        mobEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.INVISIBILITY,100));
    }
}
