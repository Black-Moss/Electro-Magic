package com.puffofficial.electromagictools.common.registry;

import com.puffofficial.electromagictools.api.content.block.entity.NodeSiphonBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

import java.util.function.Supplier;

import static com.puffofficial.electromagictools.ElectroMagicTools.BLOCK_ENTITIES;

public class EMTBlockEntities {
    public static final Supplier<BlockEntityType<NodeSiphonBlockEntity>> NODE_SIPHON =
            BLOCK_ENTITIES.register("node_siphon_block_entity", () ->
                    BlockEntityType.Builder.of(
                            NodeSiphonBlockEntity::new,
                            EMTBlocks.NODE_SIPHON.get()
                    ).build(null) // Pass DataFixerUpper type if needed, or null for modern versions
            );

    public static void init() {}
}
