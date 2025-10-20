package com.whipowill.sanctuary.ability.active.offensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LightningEntity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;

import java.util.Random;

public class StormyAbility implements Ability {

    private final SanctuaryConfig.StormyConfig stormyConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.stormyConfig;
    private final long cooldown = stormyConfig.cooldown;
    private long nextUseTime = 0;

    @Override
    public String getName() {
        return stormyConfig.name;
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
        if(mobEntity.getTarget() != null && mobEntity.canSee(mobEntity.getTarget()) && mobEntity.getTarget().isAlive()) {
            long time = mobEntity.getEntityWorld().getTime();
            if (time > nextUseTime) {
                nextUseTime = time + cooldown;
                LivingEntity target = mobEntity.getTarget();
                LightningEntity lightningEntity = new LightningEntity(EntityType.LIGHTNING_BOLT, mobEntity.getEntityWorld());

                Random random = new Random();
                lightningEntity.setPos(target.getX() + random.nextInt(3), target.getY() + random.nextInt(3), target.getZ() + random.nextInt(3));
                mobEntity.getEntityWorld().spawnEntity(lightningEntity);
            }
        }
    }
}
