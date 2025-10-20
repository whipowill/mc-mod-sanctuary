package com.whipowill.sanctuary.loot;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.rank.MobRank;
import net.minecraft.enchantment.Enchantment;
import net.minecraft.enchantment.EnchantmentHelper;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.loot.context.LootContext;
import net.minecraft.util.Identifier;
import net.minecraft.util.registry.Registry;

import java.util.*;

public class CustomLootGenerator {
    
    private static final Random RANDOM = new Random();
    private static final List<Enchantment> ENCHANTMENTS = Arrays.asList(
            Enchantments.SHARPNESS,
            Enchantments.SMITE,
            Enchantments.BANE_OF_ARTHROPODS,
            Enchantments.FIRE_ASPECT,
            Enchantments.KNOCKBACK,
            Enchantments.SWEEPING,
            Enchantments.EFFICIENCY,
            Enchantments.SILK_TOUCH,
            Enchantments.UNBREAKING,
            Enchantments.FORTUNE,
            Enchantments.PROTECTION,
            Enchantments.FIRE_PROTECTION,
            Enchantments.BLAST_PROTECTION,
            Enchantments.PROJECTILE_PROTECTION,
            Enchantments.THORNS,
            Enchantments.DEPTH_STRIDER,
            Enchantments.FEATHER_FALLING,
            Enchantments.FROST_WALKER,
            Enchantments.RESPIRATION,
            Enchantments.AQUA_AFFINITY,
            Enchantments.LOOTING,
            Enchantments.LOYALTY,
            Enchantments.IMPALING,
            Enchantments.RIPTIDE,
            Enchantments.CHANNELING,
            Enchantments.MULTISHOT,
            Enchantments.PIERCING,
            Enchantments.QUICK_CHARGE,
            Enchantments.POWER,
            Enchantments.PUNCH,
            Enchantments.FLAME,
            Enchantments.INFINITY,
            Enchantments.MENDING
    );
    
    public static void generateLoot(LivingEntity entity, MobRank rank) {
        if (!SanctuaryMod.SANCTUARY_CONFIG.lootConfig.enableLoot) return;
        
        boolean totallyRandom = SanctuaryMod.SANCTUARY_CONFIG.lootConfig.enableRandomEnchantments;
        
        // Generate enchanted books
        if (SanctuaryMod.SANCTUARY_CONFIG.lootConfig.enableEnchantedBooks) {
            int bookCount = getBookCount(rank);
            for (int i = 0; i < bookCount; i++) {
                ItemStack enchantedBook = new ItemStack(Items.ENCHANTED_BOOK);
                Map<Enchantment, Integer> enchantments = new HashMap<>();
                Enchantment enchantment = totallyRandom ? getTotallyRandomEnchantment() : getRandomEnchantment();
                if (enchantment != null) {
                    enchantments.put(enchantment, RANDOM.nextInt(3) + 1);
                    EnchantmentHelper.set(enchantments, enchantedBook);
                    entity.dropStack(enchantedBook);
                }
            }
        }
        
        // Generate weapons
        if (SanctuaryMod.SANCTUARY_CONFIG.lootConfig.enableWeapons) {
            int weaponCount = getWeaponCount(rank);
            for (int i = 0; i < weaponCount; i++) {
                ItemStack weapon = getRandomWeapon();
                Map<Enchantment, Integer> enchantments = new HashMap<>();
                // Add 1-3 random enchantments
                int numEnchantments = RANDOM.nextInt(3) + 1;
                for (int j = 0; j < numEnchantments; j++) {
                    Enchantment enchantment = totallyRandom ? getTotallyRandomEnchantment() : getRandomWeaponEnchantment();
                    if (enchantment != null && enchantment.isAcceptableItem(weapon)) {
                        enchantments.put(enchantment, RANDOM.nextInt(enchantment.getMaxLevel()) + 1);
                    }
                }
                if (!enchantments.isEmpty()) {
                    EnchantmentHelper.set(enchantments, weapon);
                    entity.dropStack(weapon);
                }
            }
        }
        
        // Generate armor
        if (SanctuaryMod.SANCTUARY_CONFIG.lootConfig.enableArmor) {
            int armorCount = getArmorCount(rank);
            for (int i = 0; i < armorCount; i++) {
                ItemStack armor = getRandomArmorPiece();
                Map<Enchantment, Integer> enchantments = new HashMap<>();
                // Add 1-3 random enchantments
                int numEnchantments = RANDOM.nextInt(3) + 1;
                for (int j = 0; j < numEnchantments; j++) {
                    Enchantment enchantment = totallyRandom ? getTotallyRandomEnchantment() : getRandomArmorEnchantment();
                    if (enchantment != null && enchantment.isAcceptableItem(armor)) {
                        enchantments.put(enchantment, RANDOM.nextInt(enchantment.getMaxLevel()) + 1);
                    }
                }
                if (!enchantments.isEmpty()) {
                    EnchantmentHelper.set(enchantments, armor);
                    entity.dropStack(armor);
                }
            }
        }
    }
    
    private static int getBookCount(MobRank rank) {
        switch (rank) {
            case MOBCLASS1: return SanctuaryMod.SANCTUARY_CONFIG.mobClass1Config.enchantedBookCount;
            case MOBCLASS2: return SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.enchantedBookCount;
            case MOBCLASS3: return SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.enchantedBookCount;
            default: return 0;
        }
    }
    
    private static int getWeaponCount(MobRank rank) {
        switch (rank) {
            case MOBCLASS1: return SanctuaryMod.SANCTUARY_CONFIG.mobClass1Config.weaponCount;
            case MOBCLASS2: return SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.weaponCount;
            case MOBCLASS3: return SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.weaponCount;
            default: return 0;
        }
    }
    
    private static int getArmorCount(MobRank rank) {
        switch (rank) {
            case MOBCLASS1: return SanctuaryMod.SANCTUARY_CONFIG.mobClass1Config.armorCount;
            case MOBCLASS2: return SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.armorCount;
            case MOBCLASS3: return SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.armorCount;
            default: return 0;
        }
    }
    
    private static Enchantment getRandomEnchantment() {
        return ENCHANTMENTS.get(RANDOM.nextInt(ENCHANTMENTS.size()));
    }
    
    private static ItemStack getRandomWeapon() {
        ItemStack[] weapons = {
                new ItemStack(Items.DIAMOND_SWORD),
                new ItemStack(Items.DIAMOND_AXE),
                new ItemStack(Items.DIAMOND_PICKAXE),
                new ItemStack(Items.DIAMOND_SHOVEL),
                new ItemStack(Items.BOW),
                new ItemStack(Items.CROSSBOW)
        };
        return weapons[RANDOM.nextInt(weapons.length)].copy();
    }
    
    private static ItemStack getRandomArmorPiece() {
        ItemStack[] armor = {
                new ItemStack(Items.DIAMOND_HELMET),
                new ItemStack(Items.DIAMOND_CHESTPLATE),
                new ItemStack(Items.DIAMOND_LEGGINGS),
                new ItemStack(Items.DIAMOND_BOOTS)
        };
        return armor[RANDOM.nextInt(armor.length)].copy();
    }
    
    private static Enchantment getRandomWeaponEnchantment() {
        List<Enchantment> weaponEnchantments = Arrays.asList(
                Enchantments.SHARPNESS,
                Enchantments.SMITE,
                Enchantments.BANE_OF_ARTHROPODS,
                Enchantments.FIRE_ASPECT,
                Enchantments.KNOCKBACK,
                Enchantments.SWEEPING,
                Enchantments.LOOTING,
                Enchantments.UNBREAKING,
                Enchantments.MENDING
        );
        return weaponEnchantments.get(RANDOM.nextInt(weaponEnchantments.size()));
    }
    
    private static Enchantment getRandomArmorEnchantment() {
        List<Enchantment> armorEnchantments = Arrays.asList(
                Enchantments.PROTECTION,
                Enchantments.FIRE_PROTECTION,
                Enchantments.BLAST_PROTECTION,
                Enchantments.PROJECTILE_PROTECTION,
                Enchantments.THORNS,
                Enchantments.UNBREAKING,
                Enchantments.MENDING,
                Enchantments.RESPIRATION,
                Enchantments.AQUA_AFFINITY,
                Enchantments.FEATHER_FALLING,
                Enchantments.DEPTH_STRIDER,
                Enchantments.FROST_WALKER
        );
        return armorEnchantments.get(RANDOM.nextInt(armorEnchantments.size()));
    }
    
    private static Enchantment getTotallyRandomEnchantment() {
        List<Enchantment> allEnchantments = new ArrayList<>();
        Registry.ENCHANTMENT.forEach(allEnchantments::add);
        if (allEnchantments.isEmpty()) {
            return null;
        }
        return allEnchantments.get(RANDOM.nextInt(allEnchantments.size()));
    }
}
