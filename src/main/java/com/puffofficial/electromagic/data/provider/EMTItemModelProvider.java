package com.puffofficial.electromagic.data.provider;


import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.registry.EMBlocks;
import com.puffofficial.electromagic.registry.EMItems;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;


@SuppressWarnings("unused")
public final class EMTItemModelProvider extends ItemModelProvider {

    public EMTItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ElectroMagic.MODID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        basicItem(EMItems.PLACEHOLDER_BATTERY.get());

        simpleBlockItem(EMBlocks.NODE_SIPHON.get());
    }
}
