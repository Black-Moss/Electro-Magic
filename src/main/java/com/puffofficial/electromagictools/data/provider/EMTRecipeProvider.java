package com.puffofficial.electromagictools.data.provider;

import com.leclowndu93150.thaumaturge.api.aspect.AspectInstance;
import com.leclowndu93150.thaumaturge.api.aspect.IAspect;
import com.leclowndu93150.thaumaturge.api.aspect.TTAspects;
import com.leclowndu93150.thaumaturge.api.items.InfusionEnchantment;
import com.leclowndu93150.thaumaturge.api.recipe.ResearchGate;
import com.leclowndu93150.thaumaturge.content.equipment.InfusionEnchantments;
import com.leclowndu93150.thaumaturge.data.recipe.builders.InfusionRecipeBuilder;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import com.leclowndu93150.thaumaturge.registry.TTItems;
import com.puffofficial.electromagictools.ElectroMagicTools;
import com.puffofficial.electromagictools.common.registry.EMTItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.neoforged.neoforge.common.crafting.DataComponentIngredient;
import org.jetbrains.annotations.NotNull;

import javax.annotation.ParametersAreNonnullByDefault;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

@SuppressWarnings({"unused", "deprecated"})
public class EMTRecipeProvider extends RecipeProvider {

    private RecipeOutput output;
    private HolderLookup.Provider registries;
    private HolderLookup<Item> items;

    public EMTRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(output, lookupProvider);
    }
    private static ResearchGate gate(String path) {
        return new ResearchGate(ElectroMagicTools.id(path), Optional.empty(), false);
    }

    private static ResearchGate gate(String path, int stage) {
        return new ResearchGate(ElectroMagicTools.id(path), Optional.of(stage), false);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) {
        throw new IllegalStateException("buildRecipes(RecipeOutput, HolderLookup.Provider) is the entrypoint");
    }

    @ParametersAreNonnullByDefault
    @Override
    protected void buildRecipes(RecipeOutput recipeOutput, HolderLookup.Provider provider) {
        this.output = recipeOutput;
        this.registries = provider;
        this.items = provider.lookupOrThrow(Registries.ITEM);
        buildInfusionRecipes();
    }

    private void buildInfusionRecipes() {
        new InfusionRecipeBuilder(
                registries.lookupOrThrow(IAspect.REGISTRY_KEY),
                RecipeCategory.MISC,
                enchantedTool(EMTItems.ELEMENTAL_DRILL.asItem(), Map.of(InfusionEnchantment.REFINING, 1, InfusionEnchantment.SOUNDING, 2)),
                Ingredient.of(EMTItems.ELECTRIC_DRILL.get()))
                .aspect(TTAspects.INSTRUMENTUM, 120)
                .aspect(TTAspects.IGNIS, 50)
                .aspect(TTAspects.POTENTIA, 100)
                .component(Ingredient.of(TTItems.ELEMENTAL_PICKAXE.get()))
                .component(crystal(TTAspects.IGNIS))
                .component(crystal(TTAspects.IGNIS))
                .instability(2)
                .save(output);
    }

    private Ingredient crystal(ResourceKey<IAspect> aspect) {
        HolderLookup<IAspect> aspects = registries.lookupOrThrow(IAspect.REGISTRY_KEY);
        return DataComponentIngredient.of(
                false,
                TTDataComponents.CRYSTAL_ASPECT.get(),
                new AspectInstance(aspects.getOrThrow(aspect), 1),
                TTItems.ESSENTIA_CRYSTAL.get());
    }

    private static ItemStack enchantedTool(Item item, Map<InfusionEnchantment, Integer> enchantments) {
        DataComponentPatch patch = DataComponentPatch.builder()
                .set(TTDataComponents.INFUSION_ENCHANTMENTS.get(), new InfusionEnchantments(enchantments))
                .build();
        return new ItemStack(item.builtInRegistryHolder(), 1, patch);
    }
}
