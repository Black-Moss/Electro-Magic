package com.puffofficial.electromagictools.common.client;

import com.puffofficial.electromagictools.ElectroMagicTools;
import com.puffofficial.electromagictools.common.registry.EMTBlockEntities;
import com.puffofficial.electromagictools.common.registry.EMTBlocks;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@EventBusSubscriber(modid = ElectroMagicTools.MODID, value = Dist.CLIENT)
public class EMTBERenderer {
    @SubscribeEvent
    public static void onRegister(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(EMTBlockEntities.NODE_SIPHON.get(), NodeSiphonRenderer::new);
    }
}
