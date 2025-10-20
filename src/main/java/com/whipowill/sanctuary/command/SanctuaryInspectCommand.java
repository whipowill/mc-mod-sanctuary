package com.whipowill.sanctuary.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.rank.MobRank;
import net.minecraft.command.argument.EntityArgumentType;
import net.minecraft.entity.Entity;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.text.TranslatableText;
import net.minecraft.util.math.Box;

import java.util.List;
import java.util.stream.Collectors;

public class SanctuaryInspectCommand {

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher) {
        dispatcher.register(CommandManager.literal("sanctuary")
                .then(CommandManager.literal("inspect")
                        .requires(source -> source.hasPermissionLevel(0))
                        .executes(context -> execute(context.getSource()))
                )
        );
    }

    private static int execute(ServerCommandSource source) throws CommandSyntaxException {
        ServerPlayerEntity player = source.getPlayer();
        
        // Define search area around player
        Box searchBox = new Box(
            player.getX() - 20, player.getY() - 10, player.getZ() - 20,
            player.getX() + 20, player.getY() + 10, player.getZ() + 20
        );
        
        // Get all mob entities in the area
        List<MobEntity> mobs = player.getWorld().getEntitiesByClass(MobEntity.class, searchBox, 
            mob -> mob.isAlive() && SanctuaryMod.SANCTUARY_MODIFIERS.get(mob).getRank() != MobRank.NONE
        );
        
        if (mobs.isEmpty()) {
            source.sendFeedback(new TranslatableText("commands.sanctuary.inspect.no_buffed_mobs"), false);
            return 0;
        }
        
        // Find the closest mob
        MobEntity closestMob = null;
        double closestDistance = Double.MAX_VALUE;
        
        for (MobEntity mob : mobs) {
            double distance = mob.squaredDistanceTo(player);
            if (distance < closestDistance) {
                closestDistance = distance;
                closestMob = mob;
            }
        }
        
        if (closestMob == null) {
            source.sendFeedback(new TranslatableText("commands.sanctuary.inspect.no_buffed_mobs"), false);
            return 0;
        }
        
        // Get the mob's abilities
        List<Ability> abilities = SanctuaryMod.SANCTUARY_MODIFIERS.get(closestMob).getModifiers();
        MobRank rank = SanctuaryMod.SANCTUARY_MODIFIERS.get(closestMob).getRank();
        
        // Send feedback to player
        if (closestMob.hasCustomName()) {
            source.sendFeedback(new TranslatableText("commands.sanctuary.inspect.found_named", 
                closestMob.getCustomName(), 
                rank.toString(),
                closestMob.getDisplayName().getString()), 
                false);
        } else {
            source.sendFeedback(new TranslatableText("commands.sanctuary.inspect.found", 
                closestMob.getDisplayName(), 
                rank.toString()), 
                false);
        }
        
        if (abilities.isEmpty()) {
            source.sendFeedback(new TranslatableText("commands.sanctuary.inspect.no_abilities"), false);
        } else {
            String abilityNames = abilities.stream()
                .map(Ability::getName)
                .collect(Collectors.joining(", "));
            source.sendFeedback(new TranslatableText("commands.sanctuary.inspect.abilities", abilityNames), false);
        }
        
        return 1;
    }
}
