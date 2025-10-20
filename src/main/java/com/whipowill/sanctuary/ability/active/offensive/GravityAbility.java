package com.whipowill.sanctuary.ability.active.offensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.network.packet.s2c.play.EntityVelocityUpdateS2CPacket;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.math.Vec3d;

public class GravityAbility implements Ability {

    private final SanctuaryConfig.GravityConfig gravityConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.gravityConfig;
    private final long cooldown = gravityConfig.cooldown;
    private long nextUseTime = 0;

    @Override
    public String getName() {
        return gravityConfig.name;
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
                if(target instanceof ServerPlayerEntity){
                    double targetX = target.getX();
                    double targetY = target.getY();
                    double targetZ = target.getZ();

                    double entityX = mobEntity.getX();
                    double entityY = mobEntity.getY();
                    double entityZ = mobEntity.getZ();

                    double diffX = entityX - targetX;
                    double diffY = entityY - targetY;
                    double diffZ = entityZ - targetZ;

                    ((ServerPlayerEntity) target).networkHandler.sendPacket(new EntityVelocityUpdateS2CPacket(target.getId(),
                            new Vec3d(diffX, diffY, diffZ)));
                }
                else {

                    double targetX = target.getX();
                    double targetY = target.getY();
                    double targetZ = target.getZ();

                    double entityX = mobEntity.getX();
                    double entityY = mobEntity.getY();
                    double entityZ = mobEntity.getZ();

                    double diffX = entityX - targetX;
                    double diffY = entityY - targetY;
                    double diffZ = entityZ - targetZ;

                    target.addVelocity(diffX, diffY, diffZ);
                }

            }
        }
    }
}
