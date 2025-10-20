package com.whipowill.sanctuary.ability.active.offensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.world.ServerWorld;

public class DuplicatorAbility implements Ability {

    private SanctuaryConfig.DuplicatorConfig duplicatorConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.duplicatorConfig;
    private final  long cooldown = duplicatorConfig.cooldown;
    private long nextUseTime = 0;

    @Override
    public String getName() {
        return duplicatorConfig.name;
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
    public boolean canUseAbilty(MobEntity mobEntity) {
        if(mobEntity.world.getTime() > nextUseTime && mobEntity.getTarget() != null){
            return true;
        }
        return false;
    }

    public void onAbilityUse(MobEntity entity) {
        if(entity.getTarget() != null && entity.canSee(entity.getTarget()) && entity.getTarget().isAlive()) {
            long time = entity.getEntityWorld().getTime();
            if (time > nextUseTime) {
                nextUseTime = time + cooldown;
                entity.getType().spawn((ServerWorld) entity.getEntityWorld(), null,null,null, entity.getBlockPos(), SpawnReason.REINFORCEMENT, true, true);
            }
        }
    }


}
