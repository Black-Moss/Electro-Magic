package com.puffofficial.electromagic.registry;

import com.leclowndu93150.thaumaturge.api.items.InfusionEnchantment;
import com.puffofficial.electromagic.ElectroMagic;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.registries.DeferredHolder;
import com.leclowndu93150.thaumaturge.content.equipment.InfusionEnchantmentHelper;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class EMCreativeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ElectroMagic.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> ELECTRO_MAGIC = CREATIVE_MODE_TABS.register(ElectroMagic.MODID, () -> CreativeModeTab.builder()
            .title(Component.translatable("item_group.electromagic"))
            .withTabsBefore(CreativeModeTabs.COMBAT)
            .icon(EMItems.ELEMENTAL_DRILL.asItem()::getDefaultInstance)
            .displayItems((parameters, output) -> {
                output.accept(EMItems.ELECTRIC_DRILL);
                output.accept(EMItems.ELECTRIC_SAW);
                output.accept(EMItems.PLACEHOLDER_BATTERY);
                output.accept(EMItems.ELECTRIC_SCRIBING_TOOLS);

                output.accept(EMItems.NODE_SIPHON);

                ItemStack elementalDrill = new ItemStack(EMItems.ELEMENTAL_DRILL.get());
                InfusionEnchantmentHelper.add(elementalDrill, InfusionEnchantment.REFINING, 1);
                InfusionEnchantmentHelper.add(elementalDrill, InfusionEnchantment.SOUNDING, 2);
                output.accept(elementalDrill);

                ItemStack elementalSaw = new ItemStack(EMItems.ELEMENTAL_SAW.get());
                InfusionEnchantmentHelper.add(elementalSaw, InfusionEnchantment.BURROWING, 1);
                InfusionEnchantmentHelper.add(elementalSaw, InfusionEnchantment.COLLECTOR, 1);
                output.accept(elementalSaw);
            }).build());
}
