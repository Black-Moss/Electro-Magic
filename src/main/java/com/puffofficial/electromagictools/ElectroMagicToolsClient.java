package com.puffofficial.electromagictools;

import com.mojang.blaze3d.vertex.PoseStack;
import com.puffofficial.electromagictools.common.client.NodeSiphonItemRenderer;
import com.puffofficial.electromagictools.common.registry.EMTBlocks;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStack;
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

@SuppressWarnings("unused")
@Mod(value = ElectroMagicTools.MODID, dist = Dist.CLIENT)
@EventBusSubscriber(modid = ElectroMagicTools.MODID, value = Dist.CLIENT)
public class ElectroMagicToolsClient {
    public ElectroMagicToolsClient(ModContainer container) {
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
        }, EMTBlocks.NODE_SIPHON_ITEM);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {}
}
