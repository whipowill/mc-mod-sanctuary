package com.whipowill.sanctuary.register;

import net.minecraft.entity.EntityType;
import net.minecraft.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

public class SanctuaryTagKeys {
    private static final Identifier BLACKLIST_ID = new Identifier("sanctuary:blacklist");
    public static final TagKey<EntityType<?>> BLACKLIST = TagKey.of(Registry.ENTITY_TYPE_KEY,BLACKLIST_ID);

    private static final Identifier ALLOWED_ID = new Identifier("sanctuary:allowed");
    public static final TagKey<EntityType<?>> ALLOWED = TagKey.of(Registry.ENTITY_TYPE_KEY, ALLOWED_ID);

    private static final Identifier ALWAYS_MOBCLASS1_ID = new Identifier("sanctuary:always_mobclass1");
    public static final TagKey<EntityType<?>> ALWAYS_MOBCLASS1 = TagKey.of(Registry.ENTITY_TYPE_KEY,ALWAYS_MOBCLASS1_ID);

    private static final Identifier ALWAYS_MOBCLASS2_ID = new Identifier("sanctuary:always_mobclass2");
    public static final TagKey<EntityType<?>> ALWAYS_MOBCLASS2 = TagKey.of(Registry.ENTITY_TYPE_KEY,ALWAYS_MOBCLASS2_ID);

    private static final Identifier ALWAYS_MOBCLASS3_ID = new Identifier("sanctuary:always_mobclass3");
    public static final TagKey<EntityType<?>> ALWAYS_MOBCLASS3 = TagKey.of(Registry.ENTITY_TYPE_KEY,ALWAYS_MOBCLASS3_ID);
}
