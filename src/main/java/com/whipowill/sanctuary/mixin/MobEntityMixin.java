package com.whipowill.sanctuary.mixin;

import dev.onyxstudios.cca.api.v3.component.ComponentProvider;
import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.rank.MobRank;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.world.World;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(MobEntity.class)
public abstract class MobEntityMixin extends LivingEntity implements ComponentProvider {

    @Shadow
    protected int experiencePoints;

    protected MobEntityMixin(EntityType<? extends LivingEntity> entityType, World world) {
        super(entityType, world);
    }

    // Boss bars are disabled - no need to track players

    @Inject(at = @At("HEAD"), method = "getXpToDrop", cancellable = true)
    protected void multiplyXpDrop(CallbackInfoReturnable<Integer> cir) {
        if(SanctuaryMod.SANCTUARY_MODIFIERS.get(this).getRank() != MobRank.NONE && SanctuaryMod.SANCTUARY_MODIFIERS.get(this).getRank() != MobRank.UNDECIDED){
            switch (SanctuaryMod.SANCTUARY_MODIFIERS.get(this).getRank()){
                case MOBCLASS1: this.experiencePoints = experiencePoints*SanctuaryMod.SANCTUARY_CONFIG.mobClass1Config.xpMultiplier;
                            break;
                case MOBCLASS2: this.experiencePoints = experiencePoints*SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.xpMultiplier;
                            break;
                case MOBCLASS3: this.experiencePoints = experiencePoints*SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.xpMultiplier;
                            break;
                default: break;
            }

        }
    }

}
