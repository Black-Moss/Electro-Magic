package com.puffofficial.electromagic;

import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.data.worldgen.aspect.AspectBootstrap;
import com.mojang.logging.LogUtils;
import com.puffofficial.electromagic.config.ElectroMagicServerConfig;
import com.puffofficial.electromagic.data.ModBlockLootSubProvider;
import com.puffofficial.electromagic.data.ModModelProvider;
import com.puffofficial.electromagic.data.ModRecipeProvider;
import com.puffofficial.electromagic.data.ModResearchProvider;
import com.puffofficial.electromagic.data.lang.EnUsProvider;
import com.puffofficial.electromagic.data.lang.ZhCnProvider;
import com.puffofficial.electromagic.data.tag.ModBlockTagsProvider;
import com.puffofficial.electromagic.data.tag.ModItemTagsProvider;
import com.puffofficial.electromagic.registry.*;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.slf4j.Logger;

import java.util.List;
import java.util.Set;

@Mod(ElectroMagic.MODID)
public class ElectroMagic {
    public static final String MODID = "electromagic";
    public static final Logger LOGGER = LogUtils.getLogger();

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    public ElectroMagic(IEventBus modEventBus, ModContainer modContainer) {
        EMCreativeTab.CREATIVE_MODE_TABS.register(modEventBus);
        EMDataComponents.DATA_COMPONENT_TYPES.register(modEventBus);
        EMItems.ITEMS.register(modEventBus);
        EMBlocks.BLOCKS.register(modEventBus);
        EMBlockEntities.BLOCK_ENTITIES.register(modEventBus);

        modEventBus.addListener(ElectroMagic::onGatherData);

        modContainer.registerConfig(ModConfig.Type.SERVER, ElectroMagicServerConfig.SPEC);
    }

    public static void onGatherData(GatherDataEvent.Client event) {
        RegistrySetBuilder registries = new RegistrySetBuilder()
                .add(IAspect.REGISTRY_KEY, AspectBootstrap::bootstrap);
        event.createDatapackRegistryObjects(registries);

        event.createProvider(EnUsProvider::new);
        event.createProvider(ZhCnProvider::new);

        event.createProvider(ModRecipeProvider.Runner::new);
        event.createProvider(ModResearchProvider::new);

        event.createProvider(ModItemTagsProvider::new);
        event.createProvider(ModBlockTagsProvider::new);

        event.createProvider(ModModelProvider::new);

        event.createProvider((output, provider) -> new LootTableProvider(
                output,
                Set.of(),
                List.of(new LootTableProvider.SubProviderEntry(
                        ModBlockLootSubProvider::new, LootContextParamSets.BLOCK)),
                provider));
    }
}
