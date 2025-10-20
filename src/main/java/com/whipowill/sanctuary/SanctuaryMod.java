package com.whipowill.sanctuary;

import dev.onyxstudios.cca.api.v3.component.ComponentKey;
import dev.onyxstudios.cca.api.v3.component.ComponentProvider;
import dev.onyxstudios.cca.api.v3.component.ComponentRegistry;
import me.shedaniel.autoconfig.AutoConfig;
import me.shedaniel.autoconfig.serializer.JanksonConfigSerializer;
import net.fabricmc.api.ModInitializer;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.ability.AbilityHelper;
import com.whipowill.sanctuary.ability.data.CustomAbilityManager;
import com.whipowill.sanctuary.component.interfaces.ModifierComponent;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import com.whipowill.sanctuary.rank.MobRank;
import com.whipowill.sanctuary.register.SanctuaryBlocks;
import com.whipowill.sanctuary.register.SanctuaryCommands;
import com.whipowill.sanctuary.register.SanctuaryDataRegistry;
import com.whipowill.sanctuary.register.SanctuaryEventListeners;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.List;

public class SanctuaryMod implements ModInitializer {
	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger("sanctuary");

	public static final SanctuaryConfig SANCTUARY_CONFIG = AutoConfig.register(SanctuaryConfig.class, JanksonConfigSerializer::new).getConfig();

	public static final ComponentKey<ModifierComponent> SANCTUARY_MODIFIERS =
			ComponentRegistry.getOrCreate(new Identifier("sanctuary:sanctuary_modifiers"), ModifierComponent.class);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.
		LOGGER.info("Sanctuary mod initialized...");
		SanctuaryEventListeners.init();
		SanctuaryCommands.init();
		SanctuaryDataRegistry.init();
		SanctuaryBlocks.init();
		AbilityHelper.removeDisabledAbilities();
	}

	public static List<Ability> getModifiers(ComponentProvider componentProvider){
		return SANCTUARY_MODIFIERS.get(componentProvider).getModifiers();
	}

	public static MobRank getRank(ComponentProvider componentProvider){
		return SANCTUARY_MODIFIERS.get(componentProvider).getRank();
	}

}
