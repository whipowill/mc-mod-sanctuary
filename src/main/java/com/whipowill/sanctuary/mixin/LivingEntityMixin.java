package com.whipowill.sanctuary.mixin;

import dev.onyxstudios.cca.api.v3.component.ComponentProvider;
import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.callback.*;
import com.whipowill.sanctuary.rank.MobRank;
import com.whipowill.sanctuary.register.SanctuaryLootTables;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.damage.DamageSource;
import net.minecraft.entity.effect.StatusEffect;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.loot.LootTable;
import net.minecraft.loot.context.LootContextTypes;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.util.ActionResult;
import net.minecraft.world.World;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin extends Entity implements ComponentProvider {


    @Shadow public abstract boolean damage(DamageSource source, float amount);

    @Shadow public abstract boolean addStatusEffect(StatusEffectInstance effect);

    @Shadow public abstract boolean hasStatusEffect(StatusEffect effect);

    @Shadow protected abstract net.minecraft.loot.context.LootContext.Builder getLootContextBuilder(boolean causedByPlayer, DamageSource source);

    @Shadow public abstract float getHealth();

    public LivingEntityMixin(EntityType<?> type, World world) {
        super(type, world);
    }

    private boolean notNormal(ComponentProvider componentProvider){
        if(componentProvider instanceof MobEntity) {
            return SanctuaryMod.getRank(componentProvider) != MobRank.NONE && SanctuaryMod.getRank(componentProvider) != MobRank.UNDECIDED;
        }
        return false;
    }



    @Inject(method = "onAttacking", at = @At(value = "FIELD", target = "net/minecraft/entity/LivingEntity.attacking : Lnet/minecraft/entity/LivingEntity;",opcode = Opcodes.PUTFIELD,ordinal = 0, shift = At.Shift.AFTER))
    private void applyOnAttackAbilities(Entity target, CallbackInfo ci){
        if(target instanceof LivingEntity && this.getType() != EntityType.PLAYER
        && notNormal(this)) {
            ActionResult result = onAttackCallback.ON_ATTACK.invoker().onAttack((LivingEntity) (Object)this,(LivingEntity) target);
            if(result == ActionResult.FAIL) {
                ci.cancel();
            }
        }
    }

    @Inject(method = "damage", at = @At("TAIL"))
    private void applyOnDamageAbilities(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir){
        if(this.getType() != EntityType.PLAYER && notNormal(this)){
            ActionResult result = onDamagedCallback.ON_DAMAGED.invoker().onDamaged((LivingEntity) (Object)(this), source, amount);

            // Colored name tags are now handled in the component when setting the title
            // No need for glowing effect modifications

            if(result == ActionResult.FAIL) {
                cir.cancel();
            }

        }
    }

    @Inject(method="damage", at = @At("TAIL"))
    private void applyOnDamageToTarget(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir){
        if(source.getAttacker() != null && source.getAttacker() instanceof LivingEntity &&
                !(source.getAttacker() instanceof ServerPlayerEntity) && notNormal((ComponentProvider) source.getAttacker())) {
            ActionResult result = onDamageToTargetCallback.ON_DAMAGE_TO_TARGET.invoker().onDamageToTarget((LivingEntity) source.getAttacker(),
                    (LivingEntity)(Object)this, source, amount);
            if(result == ActionResult.FAIL) {
                cir.cancel();
            }
        }
    }

    @Inject(method="tick", at=@At("TAIL"), cancellable = true)
    private void applyPassiveAbilities(CallbackInfo ci){
        if(this.getType() != EntityType.PLAYER && notNormal(this)){
            ActionResult result = passiveApplyCallback.PASSIVE_APPLY.invoker().passiveApply((LivingEntity) (Object)(this));
            if(result == ActionResult.FAIL) {
                ci.cancel();
            }
        }
    }


    @Inject(method="tick", at=@At("TAIL"), cancellable = true)
    private void useActiveAbilities(CallbackInfo ci){
        if(this.getType() != EntityType.PLAYER && notNormal(this)){
            ActionResult result = onAbilityUseCallback.ON_ABILITY_USE.invoker().onAbilityUse((LivingEntity)(Object)this);
            if(result == ActionResult.FAIL) {
                ci.cancel();
            }
        }
    }

    @Inject(method = "onDeath", at=@At(value = "INVOKE_ASSIGN", target = "net/minecraft/entity/damage/DamageSource.getAttacker ()Lnet/minecraft/entity/Entity;", opcode = Opcodes.INVOKEVIRTUAL,ordinal = 0, shift = At.Shift.BEFORE), cancellable = true)
    private void onDeathAbilities(DamageSource damageSource,CallbackInfo  ci){
        if(this.getType() != EntityType.PLAYER && notNormal(this)){
            ActionResult result = onDeathCallback.ON_DEATH.invoker().onDeath((LivingEntity)(Object)(this), damageSource);
            if(result == ActionResult.FAIL) {
                ci.cancel();
            }
        }
    }

    @Inject(at = @At("TAIL"), method = "dropLoot")
    protected void dropBonusLoot (DamageSource source, boolean causedByPlayer, CallbackInfo info) {
        if(this.getType() != EntityType.PLAYER && notNormal(this)
                && SanctuaryMod.SANCTUARY_CONFIG.lootConfig.enableLoot){
            MobRank rank = SanctuaryMod.SANCTUARY_MODIFIERS.get(this).getRank();
            com.whipowill.sanctuary.loot.CustomLootGenerator.generateLoot((LivingEntity)(Object)this, rank);
        }
    }

    private void generateCustomLoot(DamageSource source, boolean causedByPlayer) {
        MobRank rank = SanctuaryMod.SANCTUARY_MODIFIERS.get(this).getRank();
        net.minecraft.loot.context.LootContext.Builder builder = this.getLootContextBuilder(causedByPlayer, source);
        
        if (rank == MobRank.MOBCLASS1) {
            generateMobClass1Loot(builder);
        } else if (rank == MobRank.MOBCLASS2) {
            generateMobClass2Loot(builder);
        } else if (rank == MobRank.MOBCLASS3) {
            generateMobClass3Loot(builder);
        }
    }

    private void generateMobClass1Loot(net.minecraft.loot.context.LootContext.Builder builder) {
        // Use the appropriate loot table as a base
        LootTable baseLootTable = this.world.getServer().getLootManager().getTable(SanctuaryLootTables.MobClass1LootID);
        baseLootTable.generateLoot(builder.build(LootContextTypes.ENTITY), this::dropStack);
        
        // Generate additional loot based on config
        generateConfigBasedLoot(MobRank.MOBCLASS1, builder);
    }

    private void generateMobClass2Loot(net.minecraft.loot.context.LootContext.Builder builder) {
        LootTable baseLootTable = this.world.getServer().getLootManager().getTable(SanctuaryLootTables.MobClass2LootID);
        baseLootTable.generateLoot(builder.build(LootContextTypes.ENTITY), this::dropStack);
        
        generateConfigBasedLoot(MobRank.MOBCLASS2, builder);
    }

    private void generateMobClass3Loot(net.minecraft.loot.context.LootContext.Builder builder) {
        LootTable baseLootTable = this.world.getServer().getLootManager().getTable(SanctuaryLootTables.MobClass3LootID);
        baseLootTable.generateLoot(builder.build(LootContextTypes.ENTITY), this::dropStack);
        
        generateConfigBasedLoot(MobRank.MOBCLASS3, builder);
    }

    private void generateConfigBasedLoot(MobRank rank, net.minecraft.loot.context.LootContext.Builder builder) {
        // This is a simplified implementation
        // In a real implementation, you'd want to generate items based on the config
        // For now, we'll just use the existing loot tables
        // A more complete implementation would generate items programmatically
    }
    
    // Colored name tags are now handled in the component
}
