package com.puffofficial.electromagic.data.tag;

import com.puffofficial.electromagic.ElectroMagic;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public final class ModBlockTagsProvider extends BlockTagsProvider {
    public ModBlockTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, ElectroMagic.MODID);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider registries) {
    }

    @Override
    public @NonNull String getName() {
        return "ElectroMagic Block Tags";
    }
}
