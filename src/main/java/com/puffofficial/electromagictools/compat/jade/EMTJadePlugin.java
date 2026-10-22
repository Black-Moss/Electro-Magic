package com.puffofficial.electromagictools.compat.jade;

import com.puffofficial.electromagictools.api.content.block.NodeSiphonBlock;
import com.puffofficial.electromagictools.api.content.block.entity.NodeSiphonBlockEntity;
import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@SuppressWarnings("unused")
@WailaPlugin
public class EMTJadePlugin implements IWailaPlugin {
    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(NodeSiphonComponentProvider.INSTANCE, NodeSiphonBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(NodeSiphonComponentProvider.INSTANCE, NodeSiphonBlock.class);
    }
}
