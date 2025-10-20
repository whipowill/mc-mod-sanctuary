package com.whipowill.sanctuary.ability;

import com.whipowill.sanctuary.SanctuaryMod;
import com.whipowill.sanctuary.ability.active.defensive.SprinterAbility;
import com.whipowill.sanctuary.ability.active.offensive.*;
import com.whipowill.sanctuary.ability.passive.defensive.*;
import com.whipowill.sanctuary.ability.passive.offensive.*;
import com.whipowill.sanctuary.config.SanctuaryConfig;
import net.minecraft.entity.EntityType;
import net.minecraft.tag.TagKey;

import java.util.*;

public class AbilityHelper {

    public static final ArrayList<Ability> all_abilities = new ArrayList<>(
            Arrays.asList(new AlchemistAbility(), new BlindingAbility(),
                    new BurningAbility(), new DrainingAbility(), new DrowningAbility(),
                    new DuplicatorAbility(), new GhastlyAbility(), new GravityAbility(),
                    new LethargicAbility(), new RustAbility(),
                    new StarvingAbility(), new StormyAbility(), new WeaknessAbility(), new WebslingingAbility(),
                    new CloakedAbility(), new DeflectorAbility(), new EnderAbility(),
                    new UndyingAbility(), new RegeneratingAbility(), new ResistantAbility(),
                    new SprinterAbility()
                    ,new ThornyAbility(),
                    new ToxicAbility(), new WitheringAbility(), new BerserkAbility(), new LifestealAbility(),
                    new SpeedsterAbility(), new YeeterAbility()));

    public static final HashMap<String, Ability> abilityNames = new HashMap<>();
    public static final HashMap<Ability, Boolean> abilityStatus = new HashMap<>();

    public static final HashMap<String, List<EntityType<?>>> abilityBlacklist = new HashMap<>();

    static {
        abilityNames.put(new AlchemistAbility().getName(),new AlchemistAbility());
        abilityNames.put(new BlindingAbility().getName(),new BlindingAbility());
        abilityNames.put(new BurningAbility().getName(), new BurningAbility());
        abilityNames.put(new DrainingAbility().getName(), new DrainingAbility());
        abilityNames.put(new DrowningAbility().getName(), new DrowningAbility());
        abilityNames.put(new DuplicatorAbility().getName(), new DuplicatorAbility());
        abilityNames.put(new GhastlyAbility().getName(), new GhastlyAbility());
        abilityNames.put(new GravityAbility().getName(), new GravityAbility());
        abilityNames.put(new LethargicAbility().getName(), new LethargicAbility());
        abilityNames.put(new RustAbility().getName(), new RustAbility());
        abilityNames.put(new StarvingAbility().getName(), new StarvingAbility());
        abilityNames.put(new StormyAbility().getName(), new StormyAbility());
        abilityNames.put(new WeaknessAbility().getName(), new WeaknessAbility());
        abilityNames.put(new WebslingingAbility().getName(), new WebslingingAbility());
        abilityNames.put(new CloakedAbility().getName(), new CloakedAbility());
        abilityNames.put(new DeflectorAbility().getName(), new DeflectorAbility());
        abilityNames.put(new EnderAbility().getName(),new EnderAbility());
        abilityNames.put(new UndyingAbility().getName(), new UndyingAbility());
        abilityNames.put(new RegeneratingAbility().getName(), new RegeneratingAbility());
        abilityNames.put(new ResistantAbility().getName(), new ResistantAbility());
        abilityNames.put(new SprinterAbility().getName(), new SprinterAbility());
        abilityNames.put(new ThornyAbility().getName(), new ThornyAbility());
        abilityNames.put(new ToxicAbility().getName(), new ToxicAbility());
        abilityNames.put(new WitheringAbility().getName(), new WitheringAbility());
        abilityNames.put(new BerserkAbility().getName(), new BerserkAbility());
        abilityNames.put(new LifestealAbility().getName(), new LifestealAbility());
        abilityNames.put(new SpeedsterAbility().getName(), new SpeedsterAbility());
        abilityNames.put(new YeeterAbility().getName(), new YeeterAbility());

        abilityStatus.put(new AlchemistAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.alchemistConfig.disabled);
        abilityStatus.put(new BlindingAbility(),SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.blindingConfig.disabled);
        abilityStatus.put(new BurningAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.burningConfig.disabled);
        abilityStatus.put(new DrainingAbility(),SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.drainingConfig.disabled);
        abilityStatus.put(new DrowningAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.drowningConfig.disabled);
        abilityStatus.put(new DuplicatorAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.duplicatorConfig.disabled);
        abilityStatus.put(new GhastlyAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.ghastlyConfig.disabled);
        abilityStatus.put(new GravityAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.gravityConfig.disabled);
        abilityStatus.put(new LethargicAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.lethargicConfig.disabled);
        abilityStatus.put(new RustAbility(),  SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.rustConfig.disabled);
        abilityStatus.put(new StarvingAbility(),  SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.starvingConfig.disabled);
        abilityStatus.put(new StormyAbility(),  SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.stormyConfig.disabled);
        abilityStatus.put(new WeaknessAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.weaknessConfig.disabled);
        abilityStatus.put(new WebslingingAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.webslingingConfig.disabled);
        abilityStatus.put(new CloakedAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.cloakedConfig.disabled);
        abilityStatus.put(new DeflectorAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.deflectorConfig.disabled);
        abilityStatus.put(new EnderAbility(),SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.enderConfig.disabled);
        abilityStatus.put(new UndyingAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.undyingConfig.disabled);
        abilityStatus.put(new RegeneratingAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.regeneratingConfig.disabled);
        abilityStatus.put(new ResistantAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.resistantConfig.disabled);
        abilityStatus.put(new SprinterAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.sprinterConfig.disabled);
        abilityStatus.put(new ThornyAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.thornyConfig.disabled);
        abilityStatus.put(new ToxicAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.toxicConfig.disabled);
        abilityStatus.put(new WitheringAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.witheringConfig.disabled);
        abilityStatus.put(new BerserkAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.berserkConfig.disabled);
        abilityStatus.put(new LifestealAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.lifestealConfig.disabled);
        abilityStatus.put(new SpeedsterAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.speedsterConfig.disabled);
        abilityStatus.put(new YeeterAbility(), SanctuaryMod.SANCTUARY_CONFIG.aurasConfig.yeeterConfig.disabled);

    }



    public static final Random random = new Random();

    public static List<Ability> pickNRandom(List<Ability> lst, int n) {
        List<Ability> copy = new ArrayList<>(lst);
        Collections.shuffle(copy);
        return n > copy.size() ? copy.subList(0, copy.size()) : copy.subList(0, n);
    }

    public static List<Ability> pickNRandomForEntity(List<Ability> lst, int n, EntityType<?> entityType){
        List<Ability> copy = new ArrayList<>(lst);
        copy.removeIf(ability -> abilityBlacklist.containsKey(ability.getName()) && abilityBlacklist.get(ability.getName()).contains(entityType));
        Collections.shuffle(copy);
        return n > copy.size() ? copy.subList(0, copy.size()) : copy.subList(0, n);

    }

    public static void addAbility(Ability ability){
        all_abilities.add(ability);
        abilityNames.put(ability.getName(), ability);
    }

    public static void addBlacklist(String name, List<EntityType<?>> entityTypeList) {
        abilityBlacklist.put(name,entityTypeList);
    }

    public static void removeAbility(Ability ability){
        all_abilities.removeIf(abilityElement -> abilityElement.getName().equals(ability.getName()));
    }

    public static void removeAbilityByName(String name){
        all_abilities.remove(abilityNames.get(name));
    }

    public static void removeDisabledAbilities(){
        for(Ability ability : abilityStatus.keySet()){
            if(abilityStatus.get(ability)){
                removeAbility(ability);
            }
        }
    }

}
