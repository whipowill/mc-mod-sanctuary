package com.whipowill.sanctuary.ability.active.offensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;

public class BurningAbility implements Ability {

    private final SanctuaryConfig.BurningConfig burningConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.burningConfig;
    private final long cooldown = burningConfig.cooldown;
    private long nextUseTime = 0L;

    @Override
    public String getName() {
        return burningConfig.name;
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
    public long getCooldown() {
        return cooldown;
    }

    @Override
    public boolean canUseAbilty(MobEntity mobEntity) {
        if(mobEntity.world.getTime() > nextUseTime && mobEntity.getTarget() != null){
            return true;
        }
        return false;
    }

    @Override
    public void onAbilityUse(MobEntity mobEntity) {
        if(mobEntity.getTarget() != null && mobEntity.getTarget().isAlive()) {
            long time = mobEntity.getEntityWorld().getTime();
            if(time > nextUseTime){
                nextUseTime = time + cooldown;
                LivingEntity target = mobEntity.getTarget();
                target.setOnFireFor(burningConfig.fireDuration);
            }
        }
    }


}
