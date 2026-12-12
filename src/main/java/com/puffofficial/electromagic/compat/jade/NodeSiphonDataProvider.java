package com.puffofficial.electromagic.compat.jade;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.block.entity.NodeSiphonBlockEntity;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IServerDataProvider;

public enum NodeSiphonDataProvider implements IServerDataProvider<BlockAccessor> {
    INSTANCE;

    @Override
    public @NonNull Identifier getUid() {
        return ElectroMagic.id("node_siphon");
    }

    @Override
    public void appendServerData(@NonNull CompoundTag compoundTag, BlockAccessor blockAccessor) {
        if (!(blockAccessor.getBlockEntity() instanceof NodeSiphonBlockEntity nodeSiphon)) {
            return;
        }
        compoundTag.putInt("processedEnergy", nodeSiphon.getProcessedEnergy());
        compoundTag.putInt("energyStored", nodeSiphon.getEnergyStorage().getAmountAsInt());
        compoundTag.putInt("maxEnergyStored", nodeSiphon.getEnergyStorage().getCapacityAsInt());
    }
}
