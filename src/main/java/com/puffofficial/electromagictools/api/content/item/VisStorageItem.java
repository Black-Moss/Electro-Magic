package com.puffofficial.electromagictools.api.content.item;

import com.leclowndu93150.thaumaturge.api.items.ChargeDisplay;
import com.leclowndu93150.thaumaturge.api.items.ChargeProfile;
import com.leclowndu93150.thaumaturge.registry.TTDataComponents;
import net.minecraft.world.item.Item;

public class VisStorageItem extends Item {
    public VisStorageItem(Properties properties, int capacity) {
        super(properties.stacksTo(1).component(
                TTDataComponents.RECHARGEABLE.get(), new ChargeProfile(capacity, ChargeDisplay.ON_CHANGE)
        ));
    }
}
