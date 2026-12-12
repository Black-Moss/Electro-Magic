package com.puffofficial.electromagic.registry;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.api.EMTTiers;
import com.puffofficial.electromagic.api.content.item.EnergyStorageItem;
import com.puffofficial.electromagic.api.content.item.VisStorageItem;
import com.puffofficial.electromagic.api.content.item.tool.electric.ElectricDrillItem;
import com.puffofficial.electromagic.api.content.item.tool.electric.ElectricSawItem;
import com.puffofficial.electromagic.api.content.item.tool.elemental.ElementalElectricDrillItem;
import com.puffofficial.electromagic.api.content.item.tool.elemental.ElementalElectricSawItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class EMItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElectroMagic.MODID);

    public static final DeferredItem<BlockItem> NODE_SIPHON = ITEMS.registerSimpleBlockItem(EMBlocks.NODE_SIPHON);

    public static final DeferredItem<VisStorageItem> PLACEHOLDER_BATTERY = ITEMS.registerItem(
            "placeholder_battery", prop ->
                    new VisStorageItem(prop, 120));
    public static final DeferredItem<EnergyStorageItem> ELECTRIC_SCRIBING_TOOLS = ITEMS.registerItem(
            "electric_scribing_tools", EnergyStorageItem::new,
            new Item.Properties()
                    .stacksTo(1)
                    .durability(1));


    public static final DeferredItem<ElectricDrillItem> ELECTRIC_DRILL = ITEMS.register(
            "electric_drill",
            prop -> new ElectricDrillItem(
                    EMTTiers.ELECTRIC_TIER, new Item.Properties()
            ));
    public static final DeferredItem<ElectricSawItem> ELECTRIC_SAW = ITEMS.register(
            "electric_saw", prop -> new ElectricSawItem(
                    EMTTiers.ELECTRIC_TIER, new Item.Properties()
            ));

    public static final DeferredItem<ElementalElectricDrillItem> ELEMENTAL_DRILL = ITEMS.register(
            "elemental_drill", prop -> new ElementalElectricDrillItem(
                    EMTTiers.MAGICAL_TIER, new Item.Properties().rarity(Rarity.RARE)
            ));
    public static final DeferredItem<ElementalElectricSawItem> ELEMENTAL_SAW = ITEMS.register(
            "elemental_saw", prop -> new ElementalElectricSawItem(
                    EMTTiers.MAGICAL_TIER, new Item.Properties().rarity(Rarity.RARE)
            ));
}
