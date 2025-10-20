package com.whipowill.sanctuary.register;

import dev.onyxstudios.cca.api.v3.entity.EntityComponentFactoryRegistry;
import dev.onyxstudios.cca.api.v3.entity.EntityComponentInitializer;
import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.component.MobModifierComponent;
import net.minecraft.entity.mob.MobEntity;

public final class SanctuaryComponents implements EntityComponentInitializer {
    @Override
    public void registerEntityComponentFactories(EntityComponentFactoryRegistry registry) {
        registry.registerFor(MobEntity.class, SanctuaryMod.SANCTUARY_MODIFIERS, MobModifierComponent::new);
    }
}
