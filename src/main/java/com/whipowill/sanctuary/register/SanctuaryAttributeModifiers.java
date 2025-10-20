package com.whipowill.sanctuary.register;

import com.whipowill.sanctuary.SanctuaryMod;
import net.minecraft.entity.attribute.EntityAttributeModifier;

public class SanctuaryAttributeModifiers {
    public static final EntityAttributeModifier MOBCLASS1_HEALTH_BOOST = new EntityAttributeModifier("MOBCLASS1_HEALTH_BOOST", SanctuaryMod.SANCTUARY_CONFIG.mobClass1Config.healthMultiplier,
            EntityAttributeModifier.Operation.fromId(1));

    public static final EntityAttributeModifier MOBCLASS2_HEALTH_BOOST = new EntityAttributeModifier("MOBCLASS2_HEALTH_BOOST",SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.healthMultiplier,
            EntityAttributeModifier.Operation.fromId(1));

    public static final EntityAttributeModifier MOBCLASS3_HEALTH_BOOST = new EntityAttributeModifier("MOBCLASS3_HEALTH_BOOST",SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.healthMultiplier,
            EntityAttributeModifier.Operation.fromId(1));
}
