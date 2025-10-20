package com.whipowill.sanctuary.register;

import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import com.whipowill.sanctuary.ability.data.AbilityBlacklistManager;
import com.whipowill.sanctuary.ability.data.CustomAbilityManager;
import net.minecraft.resource.ResourceType;

public class SanctuaryDataRegistry {
    public static void init() {
        ResourceManagerHelper.get(ResourceType.SERVER_DATA).registerReloadListener(new CustomAbilityManager());
        ResourceManagerHelper.get(ResourceType.SERVER_DATA).registerReloadListener(new AbilityBlacklistManager());
    }
}
