package com.puffofficial.electromagictools.data;

import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.research.IResearchCategory;
import com.leclowndu93150.thaumaturge.data.tag.TTItemTagsProvider;
import com.leclowndu93150.thaumaturge.data.worldgen.aspect.AspectBootstrap;
import com.puffofficial.electromagictools.ElectroMagicTools;
import com.puffofficial.electromagictools.data.provider.*;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;

import java.util.Collections;
import java.util.List;
import java.util.concurrent.CompletableFuture;

@EventBusSubscriber(modid = ElectroMagicTools.MODID)
public class EMTDataGen {
    private EMTDataGen() {}

    @SubscribeEvent
    public static void onGatherDataEvent(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();

        event.createDatapackRegistryObjects(new RegistrySetBuilder()
                .add(IAspect.REGISTRY_KEY, AspectBootstrap::bootstrap)
                .add(IResearchCategory.REGISTRY_KEY, EMTResearchCategory::bootstrap));

        event.createProvider(EMTLangProvider::new);
        event.createProvider(EMTRecipeProvider::new);
        event.createBlockAndItemTags(
                (o, l) -> new EMTBlockTagProvider(o,l,existingFileHelper),
                (o,l, b) -> new EMTItemTagProvider(o,l,b,existingFileHelper)
        );

        generator.addProvider(event.includeClient(), new EMTItemModelProvider(output, existingFileHelper));
        generator.addProvider(event.includeClient(), new EMTBlockStateProvider(output, existingFileHelper));
        generator.addProvider(event.includeServer(), new LootTableProvider(output, Collections.emptySet(),
                List.of(new LootTableProvider.SubProviderEntry(EMTBlockLootTableProvider::new, LootContextParamSets.BLOCK)), lookupProvider));
    }
}
