package com.puffofficial.electromagictools.common.registry;

import com.puffofficial.electromagictools.api.content.block.NodeSiphonBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;

import static com.puffofficial.electromagictools.ElectroMagicTools.BLOCKS;
import static com.puffofficial.electromagictools.ElectroMagicTools.ITEMS;

public class EMTBlocks {
    public static final DeferredBlock<NodeSiphonBlock> NODE_SIPHON = BLOCKS.registerBlock("node_siphon",
            (p) -> new NodeSiphonBlock(BlockBehaviour.Properties.ofFullCopy(Blocks.IRON_BLOCK)));
    public static final DeferredItem<BlockItem> NODE_SIPHON_ITEM = ITEMS.registerSimpleBlockItem(NODE_SIPHON);

    public static void init() {}
}
