package com.puffofficial.electromagic.block.entity;

import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.content.aura.node.BlockEntityNode;
import com.leclowndu93150.thaumaturge.content.aura.node.BlockEntityNodeStabilizer;
import com.leclowndu93150.thaumaturge.content.effect.Effects;
import com.puffofficial.electromagic.api.capability.BlockEnergyStorage;
import com.puffofficial.electromagic.config.ElectroMagicServerConfig;
import com.puffofficial.electromagic.registry.EMBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.energy.EnergyHandlerUtil;
import net.neoforged.neoforge.transfer.transaction.Transaction;
import org.jspecify.annotations.NonNull;

import java.util.List;
import java.util.Random;

public class NodeSiphonBlockEntity extends BlockEntity {
    private static final int CAPACITY = 500000;
    private static final int OUTPUT_PER_TICK = ElectroMagicServerConfig.NODE_ENERGY_SIPHON_PRODUCTION.getAsInt();
    private static final int ENERGY_PER_VIS = ElectroMagicServerConfig.ENERGY_PER_VIS.getAsInt();

    private int processedEnergy = 0;
    private int multiplier = 1;

    private int count = -1;

    private final BlockEnergyStorage blockEnergyStorage = new BlockEnergyStorage(
            CAPACITY,
            0,
            Integer.MAX_VALUE
    );

    public NodeSiphonBlockEntity(BlockPos pos, BlockState blockState) {
        super(EMBlockEntities.NODE_SIPHON.get(), pos, blockState);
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

    private static int getAspectComplexity(Holder<IAspect> aspect) {
        if (aspect.value().isPrimal()) {
            return 1;
        }

        List<Holder<IAspect>> aspects = aspect.value().components();
        int totalComplexity = 0;
        for (Holder<IAspect> aspectComponent : aspects) {
            if (aspectComponent.value().isPrimal()) {
                totalComplexity = totalComplexity + 1;
            } else {
                int complexAspectComplexity = getAspectComplexity(aspectComponent);
                totalComplexity = totalComplexity + complexAspectComplexity;
            }
        }
        return totalComplexity;
    }

    private void distributeEnergy(Level level, BlockPos pos) {
        if (getEnergyStorage().getAmountAsInt() > 0) {
            BlockPos neighborBlock = pos.above();

            var handler = level.getCapability(
                    Capabilities.Energy.BLOCK,
                    neighborBlock,
                    level.getBlockState(neighborBlock),
                    null,
                    Direction.DOWN
            );
            if (handler != null) {
                try (Transaction transaction = Transaction.openRoot()) {
                    int moved = EnergyHandlerUtil.move(
                            getEnergyStorage(), handler, getEnergyStorage().getAmountAsInt(), transaction);
                    if (moved > 0) {
                        transaction.commit();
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

        if (getEnergyStorage().getAmountAsInt() > 0) {
            this.distributeEnergy(level, pos);
        }

        if (processedEnergy > 0) {
            int energyRandom = new Random().nextInt(-50, 50);
            int output = (OUTPUT_PER_TICK * this.multiplier) + energyRandom;

            extractProcessedEnergy(output);
            getEnergyStorage().forceReceive(output, false);
        }

        if (node != null && !powered && getEnergyStorage().getAmountAsInt() < CAPACITY && nodeStabilizerPresent) {

            AspectList aspectList = node.getAspects();
            List<AspectInstance> aspectEntries = aspectList.entries();
            Holder<IAspect> aspectToDrain = aspectEntries.get(new Random().nextInt(aspectEntries.size())).aspect();

            int aspectComplexity = getAspectComplexity(aspectToDrain);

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


    @Override
    protected void saveAdditional(@NonNull ValueOutput tag) {
        super.saveAdditional(tag);
        tag.putInt("multiplier", this.multiplier);
        tag.putInt("processedEnergy", this.processedEnergy);
        tag.putInt("energy", getEnergyStorage().getAmountAsInt());
    }

    @Override
    protected void loadAdditional(@NonNull ValueInput tag) {
        super.loadAdditional(tag);
        this.multiplier = tag.getIntOr("multiplier", 1);
        receiveProcessedEnergy(tag.getIntOr("processedEnergy", 0));
        getEnergyStorage().forceReceive(tag.getIntOr("energy", 0), false);
    }
}
