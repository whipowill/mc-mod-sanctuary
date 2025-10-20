package com.whipowill.sanctuary.register;

import dev.onyxstudios.cca.api.v3.component.ComponentProvider;
import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.ability.callback.*;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.util.ActionResult;

import java.util.List;

public class SanctuaryEventListeners {
    public static void init(){
        onAttackCallback.ON_ATTACK.register((attacker, target) -> {
            if(attacker instanceof MobEntity){
               List<Ability> abilityList =  SanctuaryMod.getModifiers((ComponentProvider) attacker);

               for(Ability ability : abilityList){
                   ability.onAttack(attacker, target);
               }

            }
            return ActionResult.PASS;
        });

        onDamagedCallback.ON_DAMAGED.register((livingEntity, source, amount) -> {
            if(livingEntity instanceof MobEntity){
                List<Ability> abilityList =  SanctuaryMod.getModifiers((ComponentProvider) livingEntity);
                for(Ability ability : abilityList){
                    ability.onDamaged(livingEntity, source, amount);
                }
            }
            return ActionResult.PASS;
        });

        onDamageToTargetCallback.ON_DAMAGE_TO_TARGET.register((attacker, target, source, amount) -> {
            if(attacker instanceof MobEntity){
                List<Ability> abilityList =  SanctuaryMod.getModifiers((ComponentProvider) attacker);

                for(Ability ability : abilityList){
                    ability.onDamageToTarget(attacker, target,source, amount);
                }

            }
            return ActionResult.PASS;
        });

        passiveApplyCallback.PASSIVE_APPLY.register((livingEntity) ->
        {
            if(livingEntity instanceof MobEntity){
                // Throttle passive applications to every 20 ticks (1 second)
                long currentTime = livingEntity.getWorld().getTime();
                if (currentTime % 20 != 0) {
                    return ActionResult.PASS;
                }
                
                List<Ability> abilityList =  SanctuaryMod.getModifiers((ComponentProvider) livingEntity);
                for(Ability ability : abilityList){
                    ability.passiveApply((MobEntity) livingEntity);
                }
            }
            return ActionResult.PASS;
        });

        onAbilityUseCallback.ON_ABILITY_USE.register(livingEntity -> {
            if(livingEntity instanceof MobEntity){
                List<Ability> abilityList =  SanctuaryMod.getModifiers((ComponentProvider) livingEntity);

                for(Ability ability : abilityList){
                    ability.onAbilityUse((MobEntity) livingEntity);
                }
            }
            return ActionResult.PASS;
        });

        onDeathCallback.ON_DEATH.register((livingEntity, damageSource) -> {
            if(livingEntity instanceof MobEntity){
                List<Ability> abilityList =  SanctuaryMod.getModifiers((ComponentProvider) livingEntity);

                for(Ability ability : abilityList){
                    ability.onDeath(livingEntity, damageSource);
                }
            }
            return ActionResult.PASS;
        });
    }
}
