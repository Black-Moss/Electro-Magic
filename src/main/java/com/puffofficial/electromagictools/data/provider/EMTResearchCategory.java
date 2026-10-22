package com.puffofficial.electromagictools.data.provider;

import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.AspectList;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.aspect.TTAspects;
import com.leclowndu93150.thaumaturge.api.research.IResearchCategory;
import com.leclowndu93150.thaumaturge.content.research.ResearchCategory;
import com.puffofficial.electromagictools.ElectroMagicTools;
import net.minecraft.core.HolderGetter;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;

import java.util.List;
import java.util.Optional;

public class EMTResearchCategory {
    private static final ResourceLocation BACK_OVER = ElectroMagicTools.id("textures/research/research_category_overlay.png");

    public static void bootstrap(BootstrapContext<IResearchCategory> ctx) {
        HolderGetter<IAspect> aspects = ctx.lookup(IAspect.REGISTRY_KEY);

        register(
                ctx,
                ResourceKey.create(IResearchCategory.REGISTRY_KEY, ElectroMagicTools.id("electromagictools")),
                Optional.empty(),
                AspectList.ofEntries(List.of(
                        aspect(aspects, TTAspects.MACHINA, 5),
                        aspect(aspects, TTAspects.INSTRUMENTUM, 5),
                        aspect(aspects, TTAspects.POTENTIA, 5)
                        )),
                ElectroMagicTools.id("textures/research/research_category_logo.png"),
                ElectroMagicTools.id("textures/research/research_category_background.png"),
                6
        );
    }

    private static void register(
            BootstrapContext<IResearchCategory> ctx,
            ResourceKey<IResearchCategory> key,
            Optional<ResourceLocation> requiredResearch,
            AspectList formula,
            ResourceLocation icon,
            ResourceLocation background,
            int index) {
        ctx.register(
                key, new ResearchCategory(requiredResearch, formula, icon, background, Optional.of(BACK_OVER), index));
    }

    private static AspectInstance aspect(HolderGetter<IAspect> aspects, ResourceKey<IAspect> key, int amount) {
        return new AspectInstance(aspects.getOrThrow(key), amount);
    }
}
