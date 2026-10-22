package com.puffofficial.electromagictools.api.content.block;

import com.leclowndu93150.thaumaturge.content.aura.node.BlockNodeStabilizer;
import com.leclowndu93150.thaumaturge.content.device.DeviceShapes;
import com.mojang.serialization.MapCodec;
import com.puffofficial.electromagictools.api.content.block.entity.NodeSiphonBlockEntity;
import com.puffofficial.electromagictools.common.registry.EMTBlockEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.checkerframework.checker.nullness.qual.NonNull;
import org.jetbrains.annotations.Nullable;

import javax.annotation.ParametersAreNonnullByDefault;

public class NodeSiphonBlock extends BaseEntityBlock {
    public NodeSiphonBlock(Properties properties) {
        super(properties);
    }
    private static final VoxelShape SHAPE = DeviceShapes.rotate(BlockNodeStabilizer.SHAPE, 2, 0);

    @ParametersAreNonnullByDefault
    @Override
    public @Nullable BlockEntity newBlockEntity(BlockPos blockPos, BlockState blockState) {
        return new NodeSiphonBlockEntity(blockPos,blockState);
    }

    @NonNull
    @Override
    protected MapCodec<NodeSiphonBlock> codec() {
        return simpleCodec(NodeSiphonBlock::new);
    }

    @NonNull
    @ParametersAreNonnullByDefault
    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @NonNull
    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.INVISIBLE;
    }

    @ParametersAreNonnullByDefault
    @Override
    public <T extends BlockEntity> @Nullable BlockEntityTicker<T> getTicker(Level level, BlockState state, BlockEntityType<T> type) {
        if (type != EMTBlockEntities.NODE_SIPHON.get()) {
            return null;
        }

        if (level.isClientSide) {
            return (tickLevel, pos, tickState, block) -> ((NodeSiphonBlockEntity) block).clientTick(tickLevel, pos);
        } else return (tickLevel, pos, tickState, block) -> ((NodeSiphonBlockEntity) block).serverTick(tickLevel, pos);
    }
}
