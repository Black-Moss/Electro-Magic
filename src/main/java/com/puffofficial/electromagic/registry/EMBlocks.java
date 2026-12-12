package com.puffofficial.electromagic.registry;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.block.NodeSiphonBlock;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class EMBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ElectroMagic.MODID);

    public static final DeferredBlock<NodeSiphonBlock> NODE_SIPHON = BLOCKS.registerBlock(
            "node_siphon",
            NodeSiphonBlock::new,
            properties -> properties.strength(5.0F, 6.0F).requiresCorrectToolForDrops()
    );
}
