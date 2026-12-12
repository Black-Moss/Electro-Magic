package com.puffofficial.electromagic;

import com.puffofficial.electromagic.api.EMDataComponents;
import com.puffofficial.electromagic.config.Config;
import com.puffofficial.electromagic.registry.EMBlockEntities;
import com.puffofficial.electromagic.registry.EMBlocks;
import com.puffofficial.electromagic.registry.EMCreativeTab;
import com.puffofficial.electromagic.registry.EMItems;
import net.minecraft.resources.ResourceLocation;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;

@SuppressWarnings("unused")
@Mod(ElectroMagic.MODID)
public class ElectroMagic {
    public static final String MODID = "electromagic";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MODID, path);
    }

    public ElectroMagic(IEventBus modEventBus, ModContainer modContainer) {
        EMCreativeTab.CREATIVE_MODE_TABS.register(modEventBus);
        EMDataComponents.DATA_COMPONENT_TYPES.register(modEventBus);
        EMItems.ITEMS.register(modEventBus);
        EMBlocks.BLOCKS.register(modEventBus);
        EMBlockEntities.BLOCK_ENTITIES.register(modEventBus);

        modContainer.registerConfig(ModConfig.Type.COMMON, Config.SPEC);
    }
}
