package com.whipowill.sanctuary.ability.active.offensive;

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

public class DrowningAbility implements Ability {

    private final SanctuaryConfig.DrowningConfig drowningConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.drowningConfig;

    @Override
    public String getName() {
        return drowningConfig.name;
    }

    @Override
    public AbilityType getAbilityType() {
        return AbilityType.ACTIVE;
    }

    @Override
    public AbilitySubType getAbilitySubType() {
        return AbilitySubType.OFFENSIVE;
    }

    @Override
    public void onAbilityUse(MobEntity mobEntity) {
        if(mobEntity.getTarget() != null && mobEntity.canSee(mobEntity.getTarget()) && mobEntity.getTarget().isAlive()) {
            LivingEntity target= mobEntity.getTarget();
            if(!(target.hasStatusEffect(StatusEffects.WATER_BREATHING))) {
                target.damage(DamageSource.DROWN, drowningConfig.drowningDamage);
            }
        }
    }

    @Override
    public void onDamaged(LivingEntity entity, DamageSource source, float amount) {
        if(source.getAttacker() != null && source.getAttacker() instanceof LivingEntity) {
            ((LivingEntity) source.getAttacker()).addStatusEffect(new StatusEffectInstance(StatusEffects.WATER_BREATHING,drowningConfig.waterBreatingDuration));
        }
    }
}
