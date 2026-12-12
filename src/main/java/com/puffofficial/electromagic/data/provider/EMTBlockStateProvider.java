package com.puffofficial.electromagic.data.provider;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.registry.EMBlocks;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.client.model.generators.BlockStateProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredBlock;

@SuppressWarnings("unused")
public class EMTBlockStateProvider extends BlockStateProvider {

    public EMTBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, ElectroMagic.MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        simpleBlockWithItem(EMBlocks.NODE_SIPHON.get(), models().getExistingFile(ElectroMagic.id("block/node_siphon")));
    }

    private void blockWithItem(DeferredBlock<?> deferredBlock){
        simpleBlockWithItem(deferredBlock.get(), cubeAll(deferredBlock.get()));
    }
}
