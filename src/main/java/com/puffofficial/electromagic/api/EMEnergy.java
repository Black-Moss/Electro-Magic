package com.puffofficial.electromagic.api;

import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.transfer.access.ItemAccess;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import net.neoforged.neoforge.transfer.transaction.Transaction;

import java.util.Objects;

public final class EMEnergy {
    public static EnergyHandler item(ItemStack stack) {
        Objects.requireNonNull(stack, "stack");
        return stack.getCapability(Capabilities.Energy.ITEM, ItemAccess.forStack(stack));
    }

    public static int extract(EnergyHandler handler, int amount) {
        Objects.requireNonNull(handler, "handler");
        try (Transaction transaction = Transaction.openRoot()) {
            int extracted = handler.extract(amount, transaction);
            transaction.commit();
            return extracted;
        }
    }

    public static int insert(EnergyHandler handler, int amount) {
        Objects.requireNonNull(handler, "handler");
        try (Transaction transaction = Transaction.openRoot()) {
            int inserted = handler.insert(amount, transaction);
            transaction.commit();
            return inserted;
        }
    }
}
