package com.puffofficial.electromagictools.api.capability;

import net.neoforged.neoforge.energy.EnergyStorage;

@SuppressWarnings("unused")
public class BlockEnergyStorage extends EnergyStorage {
    public BlockEnergyStorage(int capacity, int maxReceive, int maxExtract) {
        super(capacity, maxReceive, maxExtract);
    }

    public int forceReceive(int amount, boolean simulate) {
        int energyReceived = Math.min(this.capacity - this.energy, amount);
        if (!simulate) {
            this.energy += energyReceived;
        }
        return energyReceived;
    }

    public int forceExtract(int amount, boolean simulate) {
        int energyExtracted = Math.min(this.energy, amount);
        if (!simulate) {
            this.energy -= energyExtracted;
        }
        return energyExtracted;
    }
}