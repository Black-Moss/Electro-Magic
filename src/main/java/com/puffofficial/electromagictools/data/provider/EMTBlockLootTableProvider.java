package com.puffofficial.electromagictools.data.provider;

import com.puffofficial.electromagictools.ElectroMagicTools;
import com.puffofficial.electromagictools.common.registry.EMTBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Set;

@SuppressWarnings("unused")
public class EMTBlockLootTableProvider extends BlockLootSubProvider {
    public EMTBlockLootTableProvider(HolderLookup.Provider provider) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
    }

    @Override
    protected void generate() {
        dropSelf(EMTBlocks.NODE_SIPHON.get());
    }

    @ParametersAreNonnullByDefault
    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ElectroMagicTools.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }

}
