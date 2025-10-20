package com.whipowill.sanctuary.ability.passive.offensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.LivingEntity;

public class YeeterAbility implements Ability {

    private final SanctuaryConfig.YeeterConfig yeeterConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.yeeterConfig;

    @Override
    public String getName() {
        return yeeterConfig.name;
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
    public void onAttack(LivingEntity attacker, LivingEntity target) {
        target.addVelocity(0,1.5,0);
    }
}
