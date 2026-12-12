package com.puffofficial.electromagic.registry;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.api.capability.ItemEnergyStorage;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

@SuppressWarnings("unused")
@EventBusSubscriber(modid = ElectroMagic.MODID)
public class EMCapabilities {
    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
        registerEnergyStorageItem(event, 50000, EMItems.ELECTRIC_DRILL.get());
        registerEnergyStorageItem(event, 50000, EMItems.ELECTRIC_SAW.get());

        registerEnergyStorageItem(event, 100000, EMItems.ELEMENTAL_DRILL.get());
        registerEnergyStorageItem(event, 100000, EMItems.ELEMENTAL_SAW.get());

        registerEnergyStorageItem(event, 25000, EMItems.ELECTRIC_SCRIBING_TOOLS.get());

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                EMBlockEntities.NODE_SIPHON.get(),
                (entity, side) -> {
                    if (side == Direction.UP) {
                        return entity.getEnergyStorage();
                    }
                    return null;
                }
        );
    }


    private static void registerEnergyStorageItem (RegisterCapabilitiesEvent event, int capacity, Item... item) {
        event.registerItem(
                Capabilities.EnergyStorage.ITEM,
                (stack, context) -> new ItemEnergyStorage(stack, capacity),
                item
        );
    }
}
