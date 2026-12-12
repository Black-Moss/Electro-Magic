package com.puffofficial.electromagic.client;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.client.block.NodeSiphonRenderer;
import com.puffofficial.electromagic.registry.EMBlockEntities;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = ElectroMagic.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = ElectroMagic.MODID, value = Dist.CLIENT)
public class ElectroMagicClient {
    public ElectroMagicClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    public static void onRegister(EntityRenderersEvent.RegisterRenderers event) {
        event.registerBlockEntityRenderer(EMBlockEntities.NODE_SIPHON.get(), NodeSiphonRenderer::new);
    }
}
