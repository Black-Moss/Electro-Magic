package com.puffofficial.electromagic.registry;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.item.CondensationCoreItem;
import com.puffofficial.electromagic.item.EnergyStorageItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class EMItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(ElectroMagic.MODID);

    public static final DeferredItem<BlockItem> NODE_SIPHON = ITEMS.registerSimpleBlockItem(EMBlocks.NODE_SIPHON);

//    public static final DeferredItem<VisStorageItem> PLACEHOLDER_BATTERY = ITEMS.registerItem(
//            "placeholder_battery", prop ->
//                    new VisStorageItem(prop, 120));
    public static final DeferredItem<EnergyStorageItem> ELECTRIC_SCRIBING_TOOLS = ITEMS.registerItem(
            "electric_scribing_tools", prop ->
                    new EnergyStorageItem(prop.stacksTo(1).durability(1)));

//    public static final DeferredItem<ElectricDrillItem> ELECTRIC_DRILL = ITEMS.registerItem(
//            "electric_drill", prop ->
//                    new ElectricDrillItem(EMTiers.ELECTRIC_TIER, prop));
//    public static final DeferredItem<ElectricSawItem> ELECTRIC_SAW = ITEMS.registerItem(
//            "electric_saw", prop ->
//                    new ElectricSawItem(EMTiers.ELECTRIC_TIER, prop));

//    public static final DeferredItem<ElementalElectricDrillItem> ELEMENTAL_DRILL = ITEMS.registerItem(
//            "elemental_drill", prop ->
//                    new ElementalElectricDrillItem(EMTiers.MAGICAL_TIER, prop.rarity(Rarity.RARE)));
//    public static final DeferredItem<ElementalElectricSawItem> ELEMENTAL_SAW = ITEMS.registerItem(
//            "elemental_saw", prop ->
//                    new ElementalElectricSawItem(EMTiers.MAGICAL_TIER, prop.rarity(Rarity.RARE)));

    public static final DeferredItem<CondensationCoreItem> COARSE_CONDENSATION_CORE = ITEMS.registerItem(
            "coarse_condensation_core", prop ->
                    new CondensationCoreItem(prop,
                            8, 12, 2, 0));
    public static final DeferredItem<CondensationCoreItem> FINE_CONDENSATION_CORE = ITEMS.registerItem(
            "fine_condensation_core", prop ->
                    new CondensationCoreItem(prop.rarity(Rarity.UNCOMMON),
                            32, 68, 3, 32));
    public static final DeferredItem<CondensationCoreItem> DEEP_CONDENSATION_CORE = ITEMS.registerItem(
            "deep_condensation_core", prop ->
                    new CondensationCoreItem(prop.rarity(Rarity.RARE),
                            128, 448, 5, 64));
}
