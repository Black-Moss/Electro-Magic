package com.puffofficial.electromagic.api.capability;

import net.neoforged.neoforge.transfer.energy.SimpleEnergyHandler;

public class BlockEnergyStorage extends SimpleEnergyHandler {
    public BlockEnergyStorage(int capacity, int maxReceive, int maxExtract) {
        super(capacity, maxReceive, maxExtract, 0);
    }

    public int forceReceive(int amount, boolean simulate) {
        int energyReceived = Math.clamp(amount, 0, getCapacityAsInt() - getAmountAsInt());
        if (!simulate) {
            set(getAmountAsInt() + energyReceived);
        }
        return energyReceived;
    }

    public int forceExtract(int amount, boolean simulate) {
        int energyExtracted = Math.clamp(amount, 0, getAmountAsInt());
        if (!simulate) {
            set(getAmountAsInt() - energyExtracted);
        }
        return energyExtracted;
    }
}
