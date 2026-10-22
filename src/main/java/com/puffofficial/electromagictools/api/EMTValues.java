package com.puffofficial.electromagictools.api;

import com.puffofficial.electromagictools.Config;

public class EMTValues {
    public static class EnergyColors {
        public static final int CHARGED = 0x6ed3ff;
        public static final int DISCHARGED = 0xd41717;
        public static final int CHARGED_SECONDARY = 0x5fbfe8;
    }

    public static final int DEFAULT_ENERGY_PER_BLOCK = 50;
    public static final int ENERGY_PER_BLOCK = Math.toIntExact(Math.round(DEFAULT_ENERGY_PER_BLOCK * Config.ENERGY_TOOL_CONSUMPTION.getAsDouble()));

    public static final int DEFAULT_ENERGY_PEL_TICK_PULL = 5;
    public static final int ENERGY_PEL_TICK_PULL = Math.toIntExact(Math.round(DEFAULT_ENERGY_PEL_TICK_PULL * Config.ENERGY_TOOL_CONSUMPTION.getAsDouble()));

    public static final int DEFAULT_ENERGY_PER_SOUND = 500;
    public static final int ENERGY_PER_SOUND = Math.toIntExact(Math.round(DEFAULT_ENERGY_PER_SOUND * Config.ENERGY_TOOL_CONSUMPTION.getAsDouble()));

    public static final int ENERGY_PER_SCRIBING = Config.ENERGY_PER_SCRIBING.getAsInt();
}
