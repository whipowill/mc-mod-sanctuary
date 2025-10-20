package com.whipowill.sanctuary.component;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.Ability;
import com.whipowill.sanctuary.ability.AbilityHelper;
import com.whipowill.sanctuary.component.interfaces.ModifierComponent;
import com.whipowill.sanctuary.persistent_state.SoothingLanternPersistentState;
import com.whipowill.sanctuary.rank.MobRank;
import com.whipowill.sanctuary.register.SanctuaryTagKeys;
import com.whipowill.sanctuary.register.SanctuaryAttributeModifiers;
import net.minecraft.entity.attribute.EntityAttributeInstance;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.boss.BossBar;
import net.minecraft.entity.boss.ServerBossBar;
import net.minecraft.entity.mob.MobEntity;
import net.minecraft.entity.projectile.ProjectileUtil;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.server.world.ServerWorld;
import net.minecraft.text.Text;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.Vec3d;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

public class MobModifierComponent implements ModifierComponent {

    private MobRank rank = MobRank.UNDECIDED;
    private List<Ability> modifiers = new ArrayList<>();
    private MobEntity provider;
    private int numMaxAbilities = 0;
    private boolean healthIncreased = false;
    private boolean checkedIfSpawnedInSoothingLanternChunk = false;
    private boolean titleSet = false;
    private String lastColorCode = "";

    public MobModifierComponent(MobEntity provider){
        this.provider = provider;

        if(canBeBuffed(provider)){
            randomlySetRank();
            randomlySetModifiers();
        }
        else {
            this.rank = MobRank.NONE;
        }
    }

    public boolean canBeBuffed(MobEntity mobEntity){
        boolean isBuffable =  this.rank == MobRank.UNDECIDED && !mobEntity.hasCustomName()
                && (mobEntity.getType().isIn(SanctuaryTagKeys.ALLOWED) &&
                !mobEntity.getType().isIn(SanctuaryTagKeys.BLACKLIST));
        return isBuffable;
    }

    @Override
    public void randomlySetRank() {

        if(rank == MobRank.UNDECIDED) {
            Random random = new Random();
            double value = random.nextDouble();

            rank = MobRank.NONE;

            if(provider.getType().isIn(SanctuaryTagKeys.ALWAYS_MOBCLASS1) || (value <= SanctuaryMod.SANCTUARY_CONFIG.mobClass1Config.spawnRate && value > SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.spawnRate)){
                setRank(MobRank.MOBCLASS1);
            }
            else if(provider.getType().isIn(SanctuaryTagKeys.ALWAYS_MOBCLASS2) ||(value<= SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.spawnRate && value > SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.spawnRate)){
                setRank(MobRank.MOBCLASS2);
            }
            else if(provider.getType().isIn(SanctuaryTagKeys.ALWAYS_MOBCLASS3) || value <= SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.spawnRate){
                setRank(MobRank.MOBCLASS3);
            }
        }


    }

    @Override
    public void randomlySetModifiers() {
        if(rank != MobRank.NONE && rank != MobRank.UNDECIDED) {
            modifiers = AbilityHelper.pickNRandomForEntity(AbilityHelper.all_abilities, numMaxAbilities, provider.getType());
        }
    }

    public void setTitle(){
        if(rank != MobRank.NONE) {
            String output = "";
            
            // Check if the mob already has a custom name (preserve it)
            boolean hasExistingCustomName = provider.hasCustomName();
            String existingName = hasExistingCustomName ? provider.getCustomName().getString() : "";
            
            // Remove any existing color codes from the existing name
            if (hasExistingCustomName) {
                existingName = existingName.replaceAll("§[0-9a-fklmnor]", "");
            }
            
            if (hasExistingCustomName && !existingName.isEmpty()) {
                // Use the existing custom name
                output = existingName;
            } else if (SanctuaryMod.SANCTUARY_CONFIG.nameConfig.enableNames) {
                // Generate Diablo-style name only if no existing custom name
                output = generateDiabloStyleName();
            } else {
                // Show ability names followed by mob name
                for (Ability ability: modifiers){
                    output += ability.getName() + " ";
                }
                output += provider.getDisplayName().getString();
            }

            // Apply color to the name if enabled
            if (SanctuaryMod.SANCTUARY_CONFIG.nameConfig.useColoredNameTags) {
                String colorCode = getColorCodeForRank(rank);
                output = colorCode + output;
            } else {
                // If colored name tags are disabled, remove any existing color codes
                // This ensures that if the setting was changed from true to false, colors are removed
                output = output.replaceAll("§[0-9a-fklmnor]", "");
            }
            
            // Always set the name, even if it was previously set, to allow for color updates
            provider.setCustomName(Text.of(output));
        }
    }
    
    private String generateDiabloStyleName() {
        Random random = new Random();
        String[] prefixes = SanctuaryMod.SANCTUARY_CONFIG.nameConfig.prefixes;
        String[] suffixes = SanctuaryMod.SANCTUARY_CONFIG.nameConfig.suffixes;
        String[] appelations = SanctuaryMod.SANCTUARY_CONFIG.nameConfig.appelations;
        
        // Randomly select components (some may be empty)
        String prefix = prefixes.length > 0 ? prefixes[random.nextInt(prefixes.length)] : "";
        String suffix = suffixes.length > 0 ? suffixes[random.nextInt(suffixes.length)] : "";
        String appelation = appelations.length > 0 ? appelations[random.nextInt(appelations.length)] : "";
        
        // Build the name
        StringBuilder name = new StringBuilder();
        
        if (!prefix.isEmpty()) {
            name.append(prefix);
            if (!suffix.isEmpty() || !appelation.isEmpty()) {
                name.append(" ");
            }
        }
        
        if (!suffix.isEmpty()) {
            name.append(suffix);
            if (!appelation.isEmpty()) {
                name.append(" ");
            }
        }
        
        if (!appelation.isEmpty()) {
            name.append(appelation);
        }
        
        return name.toString();
    }


    public Text getTitle(){
        String output = "";

        if (SanctuaryMod.SANCTUARY_CONFIG.nameConfig.enableNames) {
            output = generateDiabloStyleName();
        } else {
            for (Ability ability: modifiers){
                output += ability.getName() + " ";
            }
            output += provider.getDisplayName().getString();
        }

        // Apply color to the name if enabled
        if (SanctuaryMod.SANCTUARY_CONFIG.nameConfig.useColoredNameTags) {
            String colorCode = getColorCodeForRank(rank);
            output = colorCode + output;
        }
        return Text.of(output);
    }


    @Override
    public List<Ability> getModifiers() {
        return modifiers;
    }

    @Override
    public void clearModifiers() {
        modifiers.clear();
        numMaxAbilities = 0;
    }

    public MobRank getRank(){
        return rank;
    }

    public void setRank(MobRank mobRank){
        this.rank = mobRank;
        if(mobRank == MobRank.MOBCLASS1){
            numMaxAbilities = AbilityHelper.random.nextInt(SanctuaryMod.SANCTUARY_CONFIG.mobClass1Config.minModifiers,SanctuaryMod.SANCTUARY_CONFIG.mobClass1Config.maxModifiers+1);
        }
        else if(mobRank == MobRank.MOBCLASS2){
            numMaxAbilities = AbilityHelper.random.nextInt(SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.minModifiers,SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.maxModifiers+1);
        }
        else if(mobRank == MobRank.MOBCLASS3){
            numMaxAbilities = AbilityHelper.random.nextInt(SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.minModifiers,SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.maxModifiers+1);
        }
    }

    public void increaseHealth(){
        if(!healthIncreased){
            if(this.rank == MobRank.MOBCLASS1){
                EntityAttributeInstance entityAttributeInstance = provider.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
                assert entityAttributeInstance != null;
                if(!entityAttributeInstance.hasModifier(SanctuaryAttributeModifiers.MOBCLASS1_HEALTH_BOOST)) {
                    entityAttributeInstance.addPersistentModifier(SanctuaryAttributeModifiers.MOBCLASS1_HEALTH_BOOST);
                }
                provider.setHealth((float)provider.getAttributeValue(EntityAttributes.GENERIC_MAX_HEALTH));
            }
            else if(this.rank == MobRank.MOBCLASS2){
                EntityAttributeInstance entityAttributeInstance = provider.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
                assert entityAttributeInstance != null;
                if(!entityAttributeInstance.hasModifier(SanctuaryAttributeModifiers.MOBCLASS2_HEALTH_BOOST)) {
                    entityAttributeInstance.addPersistentModifier(SanctuaryAttributeModifiers.MOBCLASS2_HEALTH_BOOST);
                }
                provider.setHealth((float)provider.getAttributeValue(EntityAttributes.GENERIC_MAX_HEALTH));
            }
            else if(this.rank == MobRank.MOBCLASS3){
                EntityAttributeInstance entityAttributeInstance = provider.getAttributeInstance(EntityAttributes.GENERIC_MAX_HEALTH);
                assert entityAttributeInstance != null;
                if(!entityAttributeInstance.hasModifier(SanctuaryAttributeModifiers.MOBCLASS3_HEALTH_BOOST)){
                    entityAttributeInstance.addPersistentModifier(SanctuaryAttributeModifiers.MOBCLASS3_HEALTH_BOOST);
                }
                provider.setHealth((float)provider.getAttributeValue(EntityAttributes.GENERIC_MAX_HEALTH));
            }
            healthIncreased = true;
        }
    }

    @Override
    public ServerBossBar getBossBar() {
        return null; // Boss bars are disabled
    }

    @Override
    public void readFromNbt(NbtCompound tag) {
        healthIncreased = tag.getBoolean("healthIncreased");
        numMaxAbilities = tag.getInt("numMaxAbilities");
        checkedIfSpawnedInSoothingLanternChunk = tag.getBoolean("checkedIfSpawnedInSoothingLanternChunk");
        titleSet = tag.getBoolean("titleSet");
        lastColorCode = tag.getString("lastColorCode");

        if(numMaxAbilities == 0){
            rank = MobRank.NONE;
        }
        else if(numMaxAbilities <= 4 && numMaxAbilities >= 1){
            rank = MobRank.MOBCLASS1;
            // Boss bars are disabled
        }
        else if(numMaxAbilities <= 8 && numMaxAbilities >= 5){
            rank = MobRank.MOBCLASS2;
            // Boss bars are disabled
        }
        else if(numMaxAbilities <= 12 && numMaxAbilities >= 9){
            rank = MobRank.MOBCLASS3;
            // Boss bars are disabled
        }

        NbtCompound abilities = tag.getCompound("abilities");

        if(modifiers != null) {
            modifiers.clear();
        }

        for (String ability : abilities.getKeys()){
            modifiers.add(AbilityHelper.abilityNames.get(ability));
        }
    }

    @Override
    public void writeToNbt(NbtCompound tag) {
        tag.putBoolean("healthIncreased", healthIncreased);
        tag.putInt("numMaxAbilities",numMaxAbilities);
        tag.putBoolean("checkedIfSpawnedInSoothingLanternChunk",checkedIfSpawnedInSoothingLanternChunk);
        tag.putBoolean("titleSet",titleSet);
        tag.putString("lastColorCode", lastColorCode);

        NbtCompound mobAbilities = new NbtCompound();

        if(modifiers != null){
            Iterator<Ability> iterator = modifiers.iterator();
            while(iterator.hasNext()){
                Ability ability = iterator.next();
                mobAbilities.putString(ability.getName(),ability.getName());
            }
        }

        tag.put("abilities",mobAbilities);

    }

    private String getColorCodeForRank(MobRank rank) {
        switch (rank) {
            case MOBCLASS1: return SanctuaryMod.SANCTUARY_CONFIG.mobClass1Config.nameColor;
            case MOBCLASS2: return SanctuaryMod.SANCTUARY_CONFIG.mobClass2Config.nameColor;
            case MOBCLASS3: return SanctuaryMod.SANCTUARY_CONFIG.mobClass3Config.nameColor;
            default: return "";
        }
    }
    
    private String getCurrentColorCode() {
        return getColorCodeForRank(this.rank);
    }
    
    private boolean needsTitleUpdate() {
        String currentColorCode = getCurrentColorCode();
        boolean colorChanged = !currentColorCode.equals(lastColorCode);
        boolean coloredNameTagsSettingChanged = SanctuaryMod.SANCTUARY_CONFIG.nameConfig.useColoredNameTags != (lastColorCode != null && !lastColorCode.isEmpty());
        return colorChanged || coloredNameTagsSettingChanged;
    }

    public void makeMobNormal(){
        this.rank = MobRank.NONE;
        clearModifiers();
        provider.setCustomName(null);
        provider.setGlowing(false);
        // Boss bars are disabled
    }

    boolean isPlayerStaring(ServerPlayerEntity player) {
        Vec3d vec3d = player.getEyePos();
        Vec3d vec3d2 = player.getRotationVec(1.0F);
        Vec3d vec3d3 = vec3d.add(vec3d2.x * 100.0D, vec3d2.y * 100.0D, vec3d2.z * 100.0D);
        EntityHitResult entityHitResult = ProjectileUtil.getEntityCollision(player.world, player, vec3d, vec3d3, (new Box(vec3d, vec3d3)).expand(1.0D), (entityx) -> {
            return !entityx.isSpectator() && entityx instanceof MobEntity;
        }, 0.0F);
        if (entityHitResult != null && entityHitResult.getType() == HitResult.Type.ENTITY) {
            MobEntity mobEntity = (MobEntity) entityHitResult.getEntity();
            if(mobEntity.equals(provider)){
                return true;
            }
        }
        return false;
    }



    @Override
    public void serverTick() {
        long currentTime = provider.getEntityWorld().getTime();
        
        // Only process every 10 ticks (2 times per second) for performance
        if (currentTime % 10 != 0) {
            return;
        }
        
        if(!checkedIfSpawnedInSoothingLanternChunk)
        {
            if(this.rank != MobRank.NONE && !provider.getEntityWorld().isClient() &&
                    SoothingLanternPersistentState.get((ServerWorld) provider.getEntityWorld()).containsChunk(provider.getChunkPos())){
                makeMobNormal();
            }
            checkedIfSpawnedInSoothingLanternChunk = true;
        }

        if(getRank() != MobRank.NONE) {
            // Set the title if it hasn't been set yet, or if color settings have changed
            if (!titleSet || needsTitleUpdate()) {
                setTitle();
                titleSet = true;
                lastColorCode = getCurrentColorCode();
            }

            increaseHealth();
            
            // Apply glowing effect based on config settings - now only checked every 10 ticks
            if (SanctuaryMod.SANCTUARY_CONFIG.enableGlowingMobs) {
                if (SanctuaryMod.SANCTUARY_CONFIG.enableGlowingMobsOnHit) {
                    // Only glow when mob is damaged
                    if (provider.getHealth() < provider.getMaxHealth()) {
                        provider.setGlowing(true);
                    } else {
                        provider.setGlowing(false);
                    }
                } else {
                    // Always glow when enabled
                    provider.setGlowing(true);
                }
            } else {
                // Ensure glowing is disabled if the feature is turned off
                provider.setGlowing(false);
            }
        }
    }
}
