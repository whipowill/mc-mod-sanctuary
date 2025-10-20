package com.whipowill.sanctuary.ability.passive.offensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;

public class LifestealAbility implements Ability {

    private SanctuaryConfig.LifestealConfig lifestealConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.lifestealConfig;

    @Override
    public String getName() {
        return lifestealConfig.name;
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
    public void onDamageToTarget(LivingEntity attacker, LivingEntity target, DamageSource source, float amount) {
        attacker.heal((float) (amount*lifestealConfig.lifestealHealProportion));
    }
}
