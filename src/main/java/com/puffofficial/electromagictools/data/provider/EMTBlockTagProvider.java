package com.puffofficial.electromagictools.data.provider;

import com.leclowndu93150.thaumaturge.registry.TTItemTags;
import com.puffofficial.electromagictools.ElectroMagicTools;
import com.puffofficial.electromagictools.common.registry.EMTItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public class EMTBlockTagProvider extends BlockTagsProvider {
    public EMTBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ElectroMagicTools.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
    }
}
