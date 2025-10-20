package com.modderg.tameablebeasts.server.config;

import net.minecraftforge.common.ForgeConfigSpec;

public class ModCommonConfigs {
    public static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec SPEC;

    public static final ForgeConfigSpec.ConfigValue<Integer> ARGENTAVIS_SPAWN_HEIGHT;
    public static final ForgeConfigSpec.ConfigValue<Integer> QUETZAL_SPAWN_HEIGHT;
    public static final ForgeConfigSpec.ConfigValue<Integer> GRAPTERA_SPAWN_HEIGHT;

    public static final ForgeConfigSpec.ConfigValue<Integer> MIN_IRON_TRANSFORMS_GROUND_BEETLE;

    public static final ForgeConfigSpec.ConfigValue<Integer> ARTHROPOD_TRIM_DROP_CHANCE;

    public static final ForgeConfigSpec.ConfigValue<Integer> GO_BAD_TIMER;
    public static final ForgeConfigSpec.ConfigValue<Integer> HATCH_TIMER;

    static {
        BUILDER.push("Tameable Beasts Configs");

        TBMobConfigs.registerCommonMobsConfigs(BUILDER);

        ARGENTAVIS_SPAWN_HEIGHT = BUILDER.comment("Argentavis Spawn Height")
                .define("Argentavis minimum spawn height:", 120);

        QUETZAL_SPAWN_HEIGHT = BUILDER.comment("Quetzal Spawn Height")
                .define("Quetzal minimum spawn height:", 140);

        GRAPTERA_SPAWN_HEIGHT = BUILDER.comment("Graptera Spawn Height")
                .define("Graptera minimum spawn height:", 100);


        MIN_IRON_TRANSFORMS_GROUND_BEETLE = BUILDER.comment("Raw Iron to Transform Ground Beetle to Metal Beetle")
                .define("Minimum amount of Raw Iron that transforms Ground Beetle:", 64);


        ARTHROPOD_TRIM_DROP_CHANCE = BUILDER.comment("Arthropod Trim Drop Chance")
                .define("Chance (over 100) all arthropods have of dropping Arthropod Upgrade Smithing Template upon defeat:", 2);


        GO_BAD_TIMER = BUILDER.comment("Egg Go Bad Timer")
                .define("Seconds Eggs Take To Go Bad In The Cold:", 300);

        HATCH_TIMER = BUILDER.comment("Egg Hatching Timer")
                .define("Seconds Eggs Take To Mature And Hatch:", 24000);

        BUILDER.pop();
        SPEC = BUILDER.build();
    }
}