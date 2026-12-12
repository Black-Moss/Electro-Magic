package com.puffofficial.electromagic.data;

import com.blackmoss.lazycat.api.recipe.thaumaturge.ThaumaturgeUtils;
import com.blackmoss.lazycat.recipe.LazyCatRecipeProvider;
import com.blackmoss.lazycat.recipe.thaumaturge.InfusionBuilder;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.aspect.TTAspects;
import com.leclowndu93150.thaumaturge.api.items.InfusionEnchantment;
import com.leclowndu93150.thaumaturge.content.equipment.InfusionEnchantments;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.registry.EMItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Ingredient;
import org.jspecify.annotations.NonNull;

import java.util.Map;
import java.util.concurrent.CompletableFuture;

public final class ModRecipeProvider extends LazyCatRecipeProvider {
    private ModRecipeProvider(HolderLookup.Provider registries, RecipeOutput output, String modid) {
        super(registries, output, modid);
    }

    @Override
    protected void addRecipes() {
        DataComponentPatch patch = DataComponentPatch.builder()
                .set(TTDataComponents.INFUSION_ENCHANTMENTS.get(), new InfusionEnchantments(Map.of(
                        InfusionEnchantment.REFINING, 1,
                        InfusionEnchantment.SOUNDING, 2)))
                .build();

        new InfusionBuilder(
                context,
                new ItemStackTemplate(EMItems.ELEMENTAL_DRILL.get(), patch),
                EMItems.ELECTRIC_DRILL.get())
                .aspect(TTAspects.INSTRUMENTUM, 120)
                .aspect(TTAspects.IGNIS, 50)
                .aspect(TTAspects.POTENTIA, 100)
                .component(TTItems.ELEMENTAL_PICKAXE.get())
                .component(crystal(TTAspects.IGNIS))
                .component(crystal(TTAspects.IGNIS))
                .instability(2)
                .save();
    }

    private Ingredient crystal(ResourceKey<IAspect> aspect) {
        return ThaumaturgeUtils.crystal(registries, aspect);
    }

    public static final class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected @NonNull RecipeProvider createRecipeProvider(HolderLookup.@NonNull Provider registries, @NonNull RecipeOutput output) {
            return new ModRecipeProvider(registries, output, ElectroMagic.MODID);
        }

        @Override
        public @NonNull String getName() {
            return "Electro Magic Recipes";
        }
    }
}
