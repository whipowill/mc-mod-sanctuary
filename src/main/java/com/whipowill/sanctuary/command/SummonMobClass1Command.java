package com.whipowill.sanctuary.command;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import com.mojang.brigadier.exceptions.SimpleCommandExceptionType;
import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.ability.AbilityHelper;
import com.whipowill.sanctuary.rank.MobRank;
import net.minecraft.command.argument.EntitySummonArgumentType;
import net.minecraft.command.argument.NbtCompoundArgumentType;
import com.mojang.brigadier.arguments.StringArgumentType;
import net.minecraft.command.argument.Vec3ArgumentType;
import net.minecraft.command.suggestion.SuggestionProviders;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityData;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnReason;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.command.ServerCommandSource;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.TranslatableText;
import net.minecraft.util.Identifier;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;

import java.util.ArrayList;
import java.util.List;

public class SummonMobClass1Command {
    private static final SimpleCommandExceptionType FAILED_EXCEPTION = new SimpleCommandExceptionType(new TranslatableText("commands.sanctuary.spawn.class1.failed"));
    private static final SimpleCommandExceptionType FAILED_UUID_EXCEPTION = new SimpleCommandExceptionType(new TranslatableText("commands.sanctuary.spawn.class1.failed.uuid"));
    private static final SimpleCommandExceptionType INVALID_POSITION_EXCEPTION = new SimpleCommandExceptionType(new TranslatableText("commands.sanctuary.spawn.class1.invalidPosition"));

    public SummonMobClass1Command(){

    }

    public static void register(CommandDispatcher<ServerCommandSource> dispatcher, boolean dedicated) {
        dispatcher.register(CommandManager.literal("sanctuary")
                .then(CommandManager.literal("spawn")
                        .then(CommandManager.literal("class1")
                                .requires((serverCommandSource) -> {
                                    return serverCommandSource.hasPermissionLevel(2);
                                })
                                .then(CommandManager.argument("entity", EntitySummonArgumentType.entitySummon())
                                        .suggests(SuggestionProviders.SUMMONABLE_ENTITIES)
                                        .executes((commandContext) -> {
                                            return execute((ServerCommandSource)commandContext.getSource(), EntitySummonArgumentType.getEntitySummon(commandContext, "entity"), ((ServerCommandSource)commandContext.getSource()).getPosition(), new NbtCompound(), true);
                                        })
                                        .then(CommandManager.argument("pos", Vec3ArgumentType.vec3())
                                                .executes((commandContext) -> {
                                                    return execute((ServerCommandSource)commandContext.getSource(), EntitySummonArgumentType.getEntitySummon(commandContext, "entity"), Vec3ArgumentType.getVec3(commandContext, "pos"), new NbtCompound(), true);
                                                })
                                                .then(CommandManager.argument("nbt", NbtCompoundArgumentType.nbtCompound())
                                                        .executes((commandContext) -> {
                                                            return execute((ServerCommandSource)commandContext.getSource(), EntitySummonArgumentType.getEntitySummon(commandContext, "entity"), Vec3ArgumentType.getVec3(commandContext, "pos"), NbtCompoundArgumentType.getNbtCompound(commandContext, "nbt"), false);
                                                        })
                                                )
                                        )
                                        .then(CommandManager.argument("auras", com.mojang.brigadier.arguments.StringArgumentType.string())
                                                .executes((commandContext) -> {
                                                    String auras = com.mojang.brigadier.arguments.StringArgumentType.getString(commandContext, "auras");
                                                    return executeWithAuras((ServerCommandSource)commandContext.getSource(), EntitySummonArgumentType.getEntitySummon(commandContext, "entity"), ((ServerCommandSource)commandContext.getSource()).getPosition(), new NbtCompound(), true, auras);
                                                })
                                                .then(CommandManager.argument("pos", Vec3ArgumentType.vec3())
                                                        .executes((commandContext) -> {
                                                            String auras = com.mojang.brigadier.arguments.StringArgumentType.getString(commandContext, "auras");
                                                            return executeWithAuras((ServerCommandSource)commandContext.getSource(), EntitySummonArgumentType.getEntitySummon(commandContext, "entity"), Vec3ArgumentType.getVec3(commandContext, "pos"), new NbtCompound(), true, auras);
                                                        })
                                                        .then(CommandManager.argument("nbt", NbtCompoundArgumentType.nbtCompound())
                                                                .executes((commandContext) -> {
                                                                    String auras = com.mojang.brigadier.arguments.StringArgumentType.getString(commandContext, "auras");
                                                                    return executeWithAuras((ServerCommandSource)commandContext.getSource(), EntitySummonArgumentType.getEntitySummon(commandContext, "entity"), Vec3ArgumentType.getVec3(commandContext, "pos"), NbtCompoundArgumentType.getNbtCompound(commandContext, "nbt"), false, auras);
                                                                })
                                                        )
                                                )
                                        )
                                )
                        )
                )
        );
    }


    private static int execute(ServerCommandSource source, Identifier entity, Vec3d pos, NbtCompound nbt, boolean initialize) throws CommandSyntaxException {
        return executeWithAuras(source, entity, pos, nbt, initialize, null);
    }

    private static int executeWithAuras(ServerCommandSource source, Identifier entity, Vec3d pos, NbtCompound nbt, boolean initialize, String auras) throws CommandSyntaxException {
        BlockPos blockPos = new BlockPos(pos);
        if (!World.isValid(blockPos)) {
            throw INVALID_POSITION_EXCEPTION.create();
        } else {
            NbtCompound nbtCompound = nbt.copy();
            nbtCompound.putString("id", entity.toString());
            ServerWorld serverWorld = source.getWorld();
            Entity entity2 = EntityType.loadEntityWithPassengers(nbtCompound, serverWorld, (entityx) -> {
                entityx.refreshPositionAndAngles(pos.x, pos.y, pos.z, entityx.getYaw(), entityx.getPitch());
                return entityx;
            });
            if (entity2 == null) {
                throw FAILED_EXCEPTION.create();
            } else {
                if (initialize && entity2 instanceof MobEntity) {
                    ((MobEntity)entity2).initialize(source.getWorld(), source.getWorld().getLocalDifficulty(entity2.getBlockPos()), SpawnReason.COMMAND, (EntityData)null, (NbtCompound)null);
                    if(SanctuaryMod.SANCTUARY_MODIFIERS.get(entity2).getModifiers() != null) {
                        SanctuaryMod.SANCTUARY_MODIFIERS.get(entity2).setRank(MobRank.NONE);
                        SanctuaryMod.SANCTUARY_MODIFIERS.get(entity2).clearModifiers();
                        entity2.setCustomName(null);
                    }
                    SanctuaryMod.SANCTUARY_MODIFIERS.get(entity2).setRank(MobRank.MOBCLASS1);
                    
                    // Handle custom auras if provided
                    if (auras != null && !auras.isEmpty()) {
                        setCustomAuras((MobEntity) entity2, auras);
                    } else {
                        SanctuaryMod.SANCTUARY_MODIFIERS.get(entity2).randomlySetModifiers();
                    }
                    
                    SanctuaryMod.SANCTUARY_MODIFIERS.get(entity2).setTitle();

                }

                if (!serverWorld.spawnNewEntityAndPassengers(entity2)) {
                    throw FAILED_UUID_EXCEPTION.create();
                } else {
                    source.sendFeedback(new TranslatableText("commands.sanctuary.spawn.class1.success", new Object[]{entity2.getDisplayName()}), true);
                    return 1;
                }
            }
        }
    }

    private static void setCustomAuras(MobEntity mob, String auras) {
        List<Ability> modifiers = new ArrayList<>();
        String[] auraNames = auras.split(",");
        for (String auraName : auraNames) {
            auraName = auraName.trim();
            Ability ability = AbilityHelper.abilityNames.get(auraName);
            if (ability != null) {
                modifiers.add(ability);
            }
        }
        SanctuaryMod.SANCTUARY_MODIFIERS.get(mob).clearModifiers();
        for (Ability ability : modifiers) {
            // We need to add the ability to the mob's modifiers
            // Since there's no direct method, we'll need to modify the component
            // This is a workaround - we'll add them directly to the list
            SanctuaryMod.SANCTUARY_MODIFIERS.get(mob).getModifiers().add(ability);
        }
    }


}
