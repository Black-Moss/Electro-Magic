package com.puffofficial.electromagic.registry;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.api.content.block.NodeSiphonBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;


public final class EMBlocks {
    public static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(ElectroMagic.MODID);

    public static final DeferredBlock<NodeSiphonBlock> NODE_SIPHON = BLOCKS.registerBlock(
            "node_siphon", prop -> new NodeSiphonBlock(BlockBehaviour.Properties
                    .ofFullCopy(Blocks.IRON_BLOCK)));
}
