package com.modderg.tameablebeasts.server.config;

import net.minecraftforge.common.ForgeConfigSpec;

public enum TBMobConfigs {
    ARGENTAVIS("Argentavis", 15D),
    CHIKOTE("Chikote", 15D),
    CRESTED_GECKO("Crested Gecko", 10D),
    GRAPTERA("Grapteranodon", 20D),
    GRASSHOPPER("Grasshopper", 20D),
    SHINY_BEETLE("Flying Beetle", 10D),
    GROUND_BEETLE("Ground Beetle", 15D),
    METAL_GROUND_BEETLE("Metal Ground Beetle", 15D),
    PENGUIN("Penguin", 15D),
    QUETZAL("QuetzalCoatulus", 30D),
    RACOON("Racoon", 25D),
    ROLY_POLY("Roly Poly", 20D);

    private final String displayName;
    private final Double defExtraTameHp;
    private ForgeConfigSpec.ConfigValue<Boolean> canSpawn;
    private ForgeConfigSpec.ConfigValue<Double> extraTameHp;

    TBMobConfigs(String displayName, Double extraTameHp) {
        this.displayName = displayName;
        this.defExtraTameHp = extraTameHp;
    }

    public boolean canSpawnConfig() {
        return canSpawn.get();
    }
    public double extraTameHP() {return extraTameHp.get();}

    public static void registerCommonMobsConfigs(ForgeConfigSpec.Builder builder) {
        for (TBMobConfigs mob : values()) {
            mob.canSpawn = builder.comment("Spawn " + mob.displayName)
                    .define(mob.displayName.replaceAll("\\s+", "") + " natural spawning enabled:", true);
        }

        for (TBMobConfigs mob : values()) {
            mob.extraTameHp = builder.comment("Extra HP for tamed " + mob.displayName)
                    .define(mob.displayName.replaceAll("\\s+", "") + " added HP when tamed:", mob.defExtraTameHp);
        }
    }
}

