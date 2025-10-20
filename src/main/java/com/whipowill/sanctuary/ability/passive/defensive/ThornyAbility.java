package com.whipowill.sanctuary.ability.passive.defensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;

public class ThornyAbility implements Ability {

    private final SanctuaryConfig.ThornyConfig thornyConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.thornyConfig;

    @Override
    public String getName() {
        return thornyConfig.name;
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
        if(source.getAttacker() != null && source.getAttacker().isAlive()) {
            source.getAttacker().damage(DamageSource.MAGIC, (float) (amount*thornyConfig.thornyReturnDamage));
        }
    }
}
