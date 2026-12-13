package com.puffofficial.electromagic.registry;

import com.puffofficial.electromagic.ElectroMagic;
import net.minecraft.core.Direction;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.energy.ItemAccessEnergyHandler;

@EventBusSubscriber(modid = ElectroMagic.MODID)
public class EMCapabilities {
    @SubscribeEvent
    public static void onRegisterCapabilities(RegisterCapabilitiesEvent event) {
//        registerEnergyStorageItem(event, 50000, EMItems.ELECTRIC_DRILL.get());
//        registerEnergyStorageItem(event, 50000, EMItems.ELECTRIC_SAW.get());
//
//        registerEnergyStorageItem(event, 100000, EMItems.ELEMENTAL_DRILL.get());
//        registerEnergyStorageItem(event, 100000, EMItems.ELEMENTAL_SAW.get());

        registerEnergyStorageItem(event, 25000, EMItems.ELECTRIC_SCRIBING_TOOLS.get());

        event.registerBlockEntity(
                Capabilities.Energy.BLOCK,
                EMBlockEntities.NODE_SIPHON.get(),
                (entity, side) -> side == Direction.UP ? entity.getEnergyStorage() : null
        );
    }

    private static void registerEnergyStorageItem(RegisterCapabilitiesEvent event, int capacity, Item... item) {
        event.registerItem(
                Capabilities.Energy.ITEM,
                (stack, context) -> new ItemAccessEnergyHandler(context, EMDataComponents.ENERGY.get(), capacity),
                item
        );
    }
}
