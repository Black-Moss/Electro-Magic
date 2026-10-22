package com.puffofficial.electromagictools.data.provider;

import com.leclowndu93150.thaumaturge.registry.TTItemTags;
import com.puffofficial.electromagictools.ElectroMagicTools;
import com.puffofficial.electromagictools.common.registry.EMTItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.concurrent.CompletableFuture;

public class EMTItemTagProvider extends ItemTagsProvider {
    public EMTItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, ElectroMagicTools.MODID, existingFileHelper);
    }

    @ParametersAreNonnullByDefault
    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(TTItemTags.SCRIBING_TOOLS).add(EMTItems.ELECTRIC_SCRIBING_TOOLS.get());
    }
}
