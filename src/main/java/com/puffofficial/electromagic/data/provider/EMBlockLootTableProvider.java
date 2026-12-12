package com.puffofficial.electromagic.data.provider;

import com.puffofficial.electromagic.registry.EMBlocks;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import org.jspecify.annotations.NonNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Set;

public class EMBlockLootTableProvider extends BlockLootSubProvider {
    public EMBlockLootTableProvider(HolderLookup.Provider provider) {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags(), provider);
    }

    @Override
    protected void generate() {
        dropSelf(EMBlocks.NODE_SIPHON.get());
    }

    @ParametersAreNonnullByDefault
    @Override
    protected @NonNull Iterable<Block> getKnownBlocks() {
        return EMBlocks.BLOCKS.getEntries().stream().map(Holder::value)::iterator;
    }
}
