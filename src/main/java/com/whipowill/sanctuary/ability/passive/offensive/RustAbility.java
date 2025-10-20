package com.whipowill.sanctuary.ability.passive.offensive;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.AbilitySubType;
import com.whipowill.sanctuary.ability.AbilityType;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;

public class RustAbility implements Ability {

    private final SanctuaryConfig.RustConfig rustConfig = SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.rustConfig;

    @Override
    public String getName() {
        return rustConfig.name;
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
    public void onAttack(LivingEntity attacker, LivingEntity entity) {
       if(entity.isAlive()){
           if(entity.hasStackEquipped(EquipmentSlot.HEAD)){
                entity.getEquippedStack(EquipmentSlot.HEAD).damage(rustConfig.equipmentDamage,entity,p -> p.sendEquipmentBreakStatus(EquipmentSlot.HEAD));
           }
           if(entity.hasStackEquipped(EquipmentSlot.CHEST)){
               entity.getEquippedStack(EquipmentSlot.CHEST).damage(rustConfig.equipmentDamage,entity,p -> p.sendEquipmentBreakStatus(EquipmentSlot.CHEST));
           }
           if(entity.hasStackEquipped(EquipmentSlot.LEGS)){
               entity.getEquippedStack(EquipmentSlot.LEGS).damage(rustConfig.equipmentDamage,entity,p -> p.sendEquipmentBreakStatus(EquipmentSlot.LEGS));
           }
           if(entity.hasStackEquipped(EquipmentSlot.FEET)){
               entity.getEquippedStack(EquipmentSlot.FEET).damage(rustConfig.equipmentDamage,entity,p -> p.sendEquipmentBreakStatus(EquipmentSlot.FEET));
           }
       }
    }
}
