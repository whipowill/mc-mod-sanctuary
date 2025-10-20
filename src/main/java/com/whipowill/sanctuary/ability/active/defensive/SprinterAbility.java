package com.whipowill.sanctuary.ability.active.defensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;

public class SprinterAbility implements Ability {

    private final SanctuaryConfig.SprinterConfig sprinterConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.sprinterConfig;
    private final long cooldown = sprinterConfig.cooldown;
    private long nextUseTime = 0L;

    @Override
    public long getCooldown() {
        return cooldown;
    }

    @Override
    public String getName() {
        return sprinterConfig.name;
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
    public boolean canUseAbilty(MobEntity mobEntity) {
        return mobEntity.getWorld().getTime() > nextUseTime;
    }

    @Override
    public void onAbilityUse(MobEntity mobEntity) {
        if(canUseAbilty(mobEntity)){
            mobEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.SPEED, sprinterConfig.duration, sprinterConfig.amplifier));
            nextUseTime = mobEntity.world.getTime() + getCooldown();
        }
    }


}
