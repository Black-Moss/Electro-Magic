package com.puffofficial.electromagic.data.tag;

import com.leclowndu93150.thaumaturge.registry.TTItemTags;
import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.registry.EMItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ItemTagsProvider;
import org.jspecify.annotations.NonNull;

import java.util.concurrent.CompletableFuture;

public final class ModItemTagsProvider extends ItemTagsProvider {
    public ModItemTagsProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, ElectroMagic.MODID);
    }

    @Override
    protected void addTags(HolderLookup.@NonNull Provider registries) {
        tag(TTItemTags.SCRIBING_TOOLS)
                .add(EMItems.ELECTRIC_SCRIBING_TOOLS.get());
    }

    @Override
    public @NonNull String getName() {
        return "ElectroMagic Item Tags";
    }
}
