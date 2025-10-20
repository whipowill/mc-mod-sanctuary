# Sanctuary

A Minecraft mod for randomly imbuing mobs with special auras, making them more challenging and rewarding to defeat.

**Written by Deepseek AI for Minecraft v1.18.2.**

## History

The idea is to bring a little bit of Diablo into Minecraft. This mod makes mobs randomly spawn as buffed versions of themselves with various deadly and dangerous auras.  They have increased health and will drop extra XP and other enchanted loot.

This mod is a fork of [Eldrich Mobs](https://modrinth.com/mod/eldritch-mobs), which was a port of [Infernal Mobs](https://www.curseforge.com/minecraft/mc-mods/atomicstrykers-infernal-mobs).

## Features

### Champion (Class 1 - Gold)
- 0.01 chance of spawning
- 2-4 abilities
- 4x health
- 4x XP drop

### Unique (Class 2 - Red)
- 0.001 chance of spawning
- 5-8 abilities
- 6x health
- 6x XP drop

### Miniboss (Class 3 - Purple)
- 0.0001 chance of spawning
- 9-12 abilities
- 8x health
- 8x XP drop

### Auras

- **Alchemist**: throws potions of harming
- **Berserk**: increased melee damage and increased damage taken
- **Yeeter**: melee attacks launch victim into the air
- **Blinding**: temporarily blinds target
- **Burning**: sets target on fire
- **Cloaked**: provides invisibility
- **Deflector**: all projectiles rebound off the mob
- **Draining**: afflicts the target with mining fatigue
- **Duplicator**: mob will occasionally create a clone of itself
- **Ender**: mob will teleport to dodge projectiles
- **Ghastly**: shoots ghast fireballs at target
- **Gravity**: pulls target towards the mob
- **Lethargic**: afflicts target with slowness
- **Lifesteal**: restores health based on the amount of damage dealt to target
- **Undying**: heals back up to full health once after dropping below half health
- **Regenerating**: passively heals over time
- **Rust**: inflicts severe durability damage to the target's armor
- **Speedster**: provides permanent speed boost
- **Sprinter**: provides mob with occasional bursts of speed
- **Starving**: afflicts the target with hunger
- **Stormy**: summons lightning to smite the target
- **Thorny**: deals return damage to an attacker
- **Toxic**: afflicts attacker with poison
- **Weakness**: afflicts target with weakness
- **Webslinging**: ensnares target in a cobweb
- **Withering**: afflicts the target with wither

## Configuration

```
{
    "mobClass1Config": {
        "spawnRate": 0.1,
        "healthMultiplier": 4.0,
        "xpMultiplier": 4,
        "minModifiers": 2,
        "maxModifiers": 4,
        "nameColor": "§6",
        "enchantedBookCount": 1,
        "weaponCount": 1,
        "armorCount": 0
    },
    "mobClass2Config": {
        "spawnRate": 0.01,
        "healthMultiplier": 6.0,
        "xpMultiplier": 6,
        "minModifiers": 5,
        "maxModifiers": 8,
        "nameColor": "§c",
        "enchantedBookCount": 2,
        "weaponCount": 1,
        "armorCount": 2
    },
    "mobClass3Config": {
        "spawnRate": 0.001,
        "healthMultiplier": 8.0,
        "xpMultiplier": 8,
        "minModifiers": 9,
        "maxModifiers": 12,
        "nameColor": "§5",
        "enchantedBookCount": 3,
        "weaponCount": 2,
        "armorCount": 4
    },
    "enableGlowingMobs": true,
    "enableGlowingMobsOnHit": true,
    "nameConfig": {
        "enableNames": true,
        "useColoredNameTags": true,
        "prefixes": ["Gloom","Gray","Dire","Black","Shadow","Haze","Wind","Storm","Warp","Night","Moon","Star","Pit","Fire","Cold","Seethe","Sharp","Ash","Blade","Steel","Stone","Rust","Mold","Blight","Plague","Rot","Ooze","Puke","Snot","Bile","Blood","Pulse","Gut","Gore","Flesh","Bone","Spine","Mind","Spirit","Soul","Wrath","Grief","Foul","Vile","Sin","Chaos","Dread","Doom","Bane","Death","Viper","Dragon","Devil"],
        "suffixes": ["Touch","Spell","Feast","Wound","Grin","Maim","Hack","Bite","Rend","Burn","Rip","Kill","Call","Vex","Jade","Web","Shield","Killer","Razor","Drinker","Shifter","Crawler","Dancer","Bender","Weaver","Eater","Widow","Maggot","Spawn","Wight","Grumble","Growler","Snarl","Wolf","Crow","Hawk","Cloud","Bang","Head","Skull","Brow","Eye","Maw","Tongue","Fang","Horn","Thorn","Claw","Fist","Heart","Shank","Skin","Wing","Pox","Fester","Blister","Pus","Slime","Drool","Froth","Sludge","Venom","Poison","Break","Shard","Flame","Maul","Thirst","Lust"],
        "appelations": ["the Hammer","the Axe","the Sharp","the Jagged","the Flayer","the Slasher","the Impaler","the Hunter","the Slayer","the Mauler","the Destroyer","the Quick","the Witch","the Mad","the Wraith","the Shade","the Dead","the Unholy","the Howler","the Grim","the Dark","the Tainted","the Unclean","the Hungry","the Cold"]
    },
    "lootConfig": {
        "enableLoot": true,
        "enableEnchantedBooks": true,
        "enableWeapons": true,
        "enableArmor": true,
        "enableRandomEnchantments": false
    },
    "aurasConfig": {
        "alchemistConfig": {"name": "Alchemist","disabled": false,"cooldown": 200,"useStrongHealing": false,"useStrongHarming": false},
        "berserkConfig": {"name": "Berserk","disabled": false,"amplifier": 1},
        "blindingConfig": {"name": "Blinding","disabled": false,"cooldown": 300,"duration": 80,"amplifier": 0},
        "burningConfig": {"name": "Burning","disabled": false,"cooldown": 500,"fireDuration": 6},
        "cloakedConfig": {"name": "Cloaked","disabled": false},
        "deflectorConfig": {"name": "Deflector","disabled": false},
        "drainingConfig": {"name": "Draining","disabled": false,"cooldown": 300,"duration": 125,"amplifier": 0},
        "drowningConfig": {"name": "Drowning","disabled": false,"drowningDamage": 0.009999999776482582,"waterBreatingDuration": 100},
        "duplicatorConfig": {"name": "Duplicator","disabled": false,"cooldown": 3000},
        "enderConfig": {"name": "Ender","disabled": false},
        "ghastlyConfig": {"name": "Ghastly","disabled": false,"cooldown": 700,"fireballPower": 1},
        "gravityConfig": {"name": "Gravity","disabled": false,"cooldown": 700},
        "lethargicConfig": {"name": "Lethargic","disabled": false,"cooldown": 250,"duration": 100,"amplifier": 0},
        "lifestealConfig": {"name": "Lifesteal","disabled": false,"lifestealHealProportion": 1.0},
        "regeneratingConfig": {"name": "Regenerating","disabled": false,"healAmount": 0.02500000037252903},
        "rustConfig": {"name": "Rust","disabled": false,"equipmentDamage": 30},
        "resistantConfig": {"name": "Resistant","disabled": false,"amplifier": 0},
        "starvingConfig": {"name": "Starving","disabled": false,"cooldown": 250,"duration": 200,"amplifier": 0},
        "stormyConfig": {"name": "Stormy","disabled": false,"cooldown": 1000},
        "speedsterConfig": {"name": "Speedster","disabled": false,"amplifier": 2},
        "sprinterConfig": {"name": "Sprinter","disabled": false,"cooldown": 600,"duration": 100,"amplifier": 4},
        "thornyConfig": {"name": "Thorny","disabled": false,"thornyReturnDamage": 0.25},
        "toxicConfig": {"name": "Toxic","disabled": false,"duration": 100,"amplifier": 0},
        "undyingConfig": {"name": "Undying","disabled": false,"regenerationDuration": 900,"regenerationAmplifier": 1,"absorptionDuration": 1200,"absorptionAmplifier": 5,"fireResistanceDuration": 800},
        "weaknessConfig": {"name": "Weakness","disabled": false,"cooldown": 250,"duration": 100,"amplifier": 0},
        "webslingingConfig": {"name": "Webslinging","disabled": false,"cooldown": 700},
        "witheringConfig": {"name": "Withering","disabled": false,"duration": 100,"amplifier": 0},
        "yeeterConfig": {"name": "Yeeter","disabled": false,"yeetAmount": 5.0}
    }
}
```

Note that the name color codes can be found [here](https://minecraft.fandom.com/wiki/Formatting_codes#Color_codes).

## Commands

These commands are available to all players:

- ``/sanctuary inspect`` - List auras of nearest buffed mob

These commands are only available to OP players:

- `/sanctuary spawn class1 <entity>` - Summon a Champion mob
- `/sanctuary spawn class2 <entity>` - Summon a Unique mob
- `/sanctuary spawn class3 <entity>` - Summon a Miniboss mob

## Credits

This mod is built on the work of these creators:

- [Eldrich Mobs](https://modrinth.com/mod/eldritch-mobs)
- [Infernal Mobs](https://www.curseforge.com/minecraft/mc-mods/atomicstrykers-infernal-mobs)

## Recommended Mods

- [Farsighted Mobs](https://modrinth.com/mod/farsighted-mobs)
- [Upgraded Mobs](https://modrinth.com/datapack/upgraded-mobs)