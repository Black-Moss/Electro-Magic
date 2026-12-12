package com.puffofficial.electromagic.compat.jade;

import com.puffofficial.electromagic.block.NodeSiphonBlock;
import com.puffofficial.electromagic.block.entity.NodeSiphonBlockEntity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin
public class ElectroMagicJadePlugin implements IWailaPlugin {
    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(NodeSiphonDataProvider.INSTANCE, NodeSiphonBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(NodeSiphonComponentProvider.INSTANCE, NodeSiphonBlock.class);
    }
}
