package com.puffofficial.electromagic.client;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.registry.EMBlockEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

@SuppressWarnings("unused")
@EventBusSubscriber(modid = ElectroMagic.MODID, value = Dist.CLIENT)
public class EMBERenderer {
    @SubscribeEvent
    public static void onRegister(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(EMBlockEntities.NODE_SIPHON.get(), NodeSiphonRenderer::new);
    }
}
