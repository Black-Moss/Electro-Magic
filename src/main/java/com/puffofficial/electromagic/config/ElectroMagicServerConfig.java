package com.puffofficial.electromagic.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class ElectroMagicServerConfig {
    private static final ModConfigSpec.Builder BUILDER;

    public static final ModConfigSpec.DoubleValue ENERGY_TOOL_CONSUMPTION;
    public static final ModConfigSpec.IntValue NODE_ENERGY_SIPHON_PRODUCTION;
    public static final ModConfigSpec.IntValue ENERGY_PER_VIS;
    public static final ModConfigSpec.IntValue ENERGY_PER_SCRIBING;

    public static final ModConfigSpec SPEC;


    static {
        BUILDER = new ModConfigSpec.Builder();
        ENERGY_TOOL_CONSUMPTION = BUILDER
                .comment("Tool energy consumption per block, the result will be (50 * multiplier) FE")
                .defineInRange("multiplier", 1, 0.1, Double.MAX_VALUE);
        NODE_ENERGY_SIPHON_PRODUCTION = BUILDER
                .comment("How much energy will Node Energy Siphon per tick, shouldn't be higher than energy output, otherwise it will just overflow with energy")
                .defineInRange("siphon_energy_production", 500, 1, Integer.MAX_VALUE);
        ENERGY_PER_VIS = BUILDER
                .comment("How much Node Energy Siphon will produce per 1 Vis, multiplied by that aspect's complexity. 2000 means one chunk of ~100 vis is worth roughly 25 coal.")
                .defineInRange("siphon_energy_per_vis", 2000, 1, Integer.MAX_VALUE);
        ENERGY_PER_SCRIBING = BUILDER
                .comment("How much energy Electric Scribing Tools will consume per 1 durability")
                .defineInRange("energy_per_scribing", 100, 1, Integer.MAX_VALUE);

        SPEC = BUILDER.build();
    }
}
