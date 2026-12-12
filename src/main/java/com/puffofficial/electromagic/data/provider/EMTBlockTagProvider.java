package com.puffofficial.electromagic.data.provider;

import com.puffofficial.electromagic.ElectroMagic;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.concurrent.CompletableFuture;

public class EMTBlockTagProvider extends BlockTagsProvider {
    public EMTBlockTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, ElectroMagic.MODID, existingFileHelper);
    }

    @ParametersAreNonnullByDefault
    @Override
    protected void addTags(HolderLookup.Provider provider) {
    }
}
