package com.puffofficial.electromagictools.common.registry;

import com.puffofficial.electromagictools.api.EMTTiers;
import com.puffofficial.electromagictools.api.content.item.EnergyStorageItem;
import com.puffofficial.electromagictools.api.content.item.VisStorageItem;
import com.puffofficial.electromagictools.api.content.item.tool.electric.ElectricSawItem;
import com.puffofficial.electromagictools.api.content.item.tool.electric.ElectricDrillItem;
import com.puffofficial.electromagictools.api.content.item.tool.elemental.ElementalElectricDrillItem;
import com.puffofficial.electromagictools.api.content.item.tool.elemental.ElementalElectricSawItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.neoforged.neoforge.registries.DeferredItem;

import static com.puffofficial.electromagictools.ElectroMagicTools.ITEMS;

public class EMTItems {
    public static final DeferredItem<VisStorageItem> PLACEHOLDER_BATTERY = ITEMS.registerItem("placeholder_battery", (p) -> new VisStorageItem(p, 120));
    public static final DeferredItem<EnergyStorageItem> ELECTRIC_SCRIBING_TOOLS = ITEMS.registerItem("electric_scribing_tools", EnergyStorageItem::new, new Item.Properties().stacksTo(1).durability(1));


    public static final DeferredItem<ElectricDrillItem> ELECTRIC_DRILL = ITEMS.register("electric_drill",
            p -> new ElectricDrillItem(
                    EMTTiers.ELECTRIC_TIER, new Item.Properties()
            ));
    public static final DeferredItem<ElectricSawItem> ELECTRIC_SAW = ITEMS.register("electric_saw",
            p -> new ElectricSawItem(
                    EMTTiers.ELECTRIC_TIER, new Item.Properties()
            ));

    public static final DeferredItem<ElementalElectricDrillItem> ELEMENTAL_DRILL = ITEMS.register("elemental_drill",
            p -> new ElementalElectricDrillItem(
                    EMTTiers.MAGICAL_TIER, new Item.Properties().rarity(Rarity.RARE)
            ));
    public static final DeferredItem<ElementalElectricSawItem> ELEMENTAL_SAW = ITEMS.register("elemental_saw",
            p -> new ElementalElectricSawItem(
                    EMTTiers.MAGICAL_TIER, new Item.Properties().rarity(Rarity.RARE)
            ));

    public static void init() {}
}
