package com.whipowill.sanctuary.ability.passive.defensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.damage.ProjectileDamageSource;
import net.minecraft.entity.projectile.PersistentProjectileEntity;

public class DeflectorAbility implements Ability {

    private final SanctuaryConfig.DeflectorConfig deflectorConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.deflectorConfig;

    @Override
    public String getName() {
        return deflectorConfig.name;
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
    public boolean negatesProjectileDamage() {
        return true;
    }

    @Override
    public void onDamaged(LivingEntity entity, DamageSource source, float amount) {
        if (source instanceof ProjectileDamageSource && (source.getSource() instanceof PersistentProjectileEntity)) {
            PersistentProjectileEntity projectileEntity = (PersistentProjectileEntity ) source.getSource();

            if (projectileEntity.getOwner() != null) {
                Entity owner = projectileEntity.getOwner();
                double targetX = owner.getX();
                double targetY = owner.getY();
                double targetZ = owner.getZ();

                double entityX = entity.getX();
                double entityY = entity.getY();
                double entityZ = entity.getZ();

                double diffX = entityX - targetX;
                double diffY = entityY - targetY;
                double diffZ = entityZ - targetZ;

                projectileEntity.addVelocity(diffX, diffY, diffZ);
            } else {
                projectileEntity.setOwner(entity);
                projectileEntity.setVelocity(10, projectileEntity.getVelocity().getY(), 10);
            }
        }
    }
}
