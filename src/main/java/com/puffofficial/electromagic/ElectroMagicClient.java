package com.puffofficial.electromagic;

import com.puffofficial.electromagic.client.NodeSiphonItemRenderer;
import com.puffofficial.electromagic.registry.EMItems;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.jetbrains.annotations.NotNull;

@Mod(value = ElectroMagic.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = ElectroMagic.MODID, value = Dist.CLIENT)
public class ElectroMagicClient {
    public ElectroMagicClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }

    @SubscribeEvent
    public static void registerClientExtension(RegisterClientExtensionsEvent event) {
        event.registerItem(new IClientItemExtensions() {
            private final NodeSiphonItemRenderer renderer = new NodeSiphonItemRenderer();

            @NotNull
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return this.renderer;
            }
        }, EMItems.NODE_SIPHON);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {
    }
}
