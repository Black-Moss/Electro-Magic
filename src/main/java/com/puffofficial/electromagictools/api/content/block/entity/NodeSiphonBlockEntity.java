package com.puffofficial.electromagictools.api.content.block.entity;

import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.content.aura.node.BlockEntityNode;
import com.leclowndu93150.thaumaturge.content.aura.node.BlockEntityNodeStabilizer;
import com.leclowndu93150.thaumaturge.content.effect.Effects;
import com.puffofficial.electromagictools.Config;
import com.puffofficial.electromagictools.api.capability.BlockEnergyStorage;
import com.puffofficial.electromagictools.api.helpers.AspectHelper;
import com.puffofficial.electromagictools.common.registry.EMTBlockEntities;
import net.minecraft.core.*;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;

import javax.annotation.ParametersAreNonnullByDefault;
import java.awt.*;
import java.util.List;
import java.util.Random;

public class NodeSiphonBlockEntity extends BlockEntity {
    private static final int CAPACITY = 500000;
    private static final int OUTPUT_PER_TICK = Config.NODE_ENERGY_SIPHON_PRODUCTION.getAsInt();
    private static final int ENERGY_PER_VIS = Config.ENERGY_PER_VIS.getAsInt();

    private int processedEnergy = 0;
    private int multiplier = 1;

    private int count = -1;

    private final BlockEnergyStorage blockEnergyStorage = new BlockEnergyStorage(
            CAPACITY,
            0,
            Integer.MAX_VALUE
    );

    public NodeSiphonBlockEntity(BlockPos pos, BlockState blockState) {
        super(EMTBlockEntities.NODE_SIPHON.get(), pos, blockState);
    }

    public BlockEnergyStorage getEnergyStorage() {
        return this.blockEnergyStorage;
    }

    public int getProcessedEnergy() {
        return this.processedEnergy;
    }

    public void extractProcessedEnergy(int amount) {
        int energyExtracted = Math.min(this.processedEnergy, Math.min(OUTPUT_PER_TICK, amount));
        this.processedEnergy = this.processedEnergy - energyExtracted;
        setChanged();
    }

    public void receiveProcessedEnergy(int amount) {
        this.processedEnergy = this.processedEnergy + amount;
        setChanged();
    }

    public int getCount() {
        return Math.max(0, count);
    }

    private void distributeEnergy(Level level, BlockPos pos) {
            if (getEnergyStorage().getEnergyStored() > 0) {
                BlockPos neighborBlock = pos.above();

                IEnergyStorage neighborStorage = level.getCapability(
                        Capabilities.EnergyStorage.BLOCK,
                        neighborBlock,
                        level.getBlockState(neighborBlock),
                        null,
                        Direction.DOWN
                );

                if (neighborStorage != null && neighborStorage.canReceive()) {
                    int maxExtract = neighborStorage.receiveEnergy(Integer.MAX_VALUE, true);
                    if (maxExtract > 0) {
                        int accepted = neighborStorage.receiveEnergy(getEnergyStorage().getEnergyStored(), false); // Perform real push
                        if (accepted > 0) {
                            getEnergyStorage().extractEnergy(accepted, false);
                            setChanged();
                        }
                    }
                }

                setChanged();
            }
    }

    public void serverTick(Level level, BlockPos pos) {
        if (!(level instanceof ServerLevel serverLevel)) {
            return;
        }

        BlockPos nodePos = pos.below();
        BlockPos stabilizerPos = pos.below(2);
        BlockEntityNode node = serverLevel.getBlockEntity(nodePos) instanceof BlockEntityNode found ? found : null;
        boolean nodeStabilizerPresent = serverLevel.getBlockEntity(stabilizerPos) instanceof BlockEntityNodeStabilizer && !serverLevel.hasNeighborSignal(stabilizerPos);
        boolean powered = serverLevel.hasNeighborSignal(pos);

        if (getEnergyStorage().getEnergyStored() > 0) {
            this.distributeEnergy(level, pos);
        }

        if (processedEnergy > 0){
            int energyRandom = new Random().nextInt(-50, 50);
            int output = (OUTPUT_PER_TICK*this.multiplier)+energyRandom;

            extractProcessedEnergy(output);
            getEnergyStorage().forceReceive(output, false);
        }

        if (node != null && !powered && getEnergyStorage().getEnergyStored() < CAPACITY && nodeStabilizerPresent) {

            AspectList aspectList = node.getAspects();
            List<AspectInstance> aspectEntries = aspectList.entries();
            Holder<IAspect> aspectToDrain = aspectEntries.get(new Random().nextInt(aspectEntries.size())).aspect();

            int aspectComplexity = AspectHelper.getAspectComplexity(aspectToDrain);

            if (aspectList.totalAmount() >= 1 && processedEnergy <= 0) {
                if (aspectList.totalAmount() == 1) {
                    receiveProcessedEnergy(ENERGY_PER_VIS * aspectComplexity);
                    node.burstIntoOrbs(serverLevel, nodePos);
                    level.destroyBlock(nodePos, false);
                    Effects.burst(serverLevel, nodePos.getCenter()).size(5f).send();
                    return;
                }
                receiveProcessedEnergy(ENERGY_PER_VIS * aspectComplexity);
                node.drain(aspectToDrain, 1);
                Effects.lightningFlash(serverLevel, nodePos.getCenter()).scale(7f).send();
            }
        }
    }

    public void clientTick(Level level, BlockPos pos) {
        boolean powered = level.hasNeighborSignal(pos);

        if (!powered && level.getBlockEntity(pos.below()) instanceof BlockEntityNode) {
            count = Math.min(36, count + 1);
        } else if (count > 0) {
            count--;
        }
    }


    @ParametersAreNonnullByDefault
    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putInt("multiplier", this.multiplier);
        tag.putInt("processedEnergy", this.processedEnergy);
        tag.putInt("energy", getEnergyStorage().getEnergyStored());
    }

    @ParametersAreNonnullByDefault
    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        this.multiplier = tag.getInt("multiplier");
        receiveProcessedEnergy(tag.getInt("processedEnergy"));
        getEnergyStorage().forceReceive(tag.getInt("energy"), false);
    }
}
