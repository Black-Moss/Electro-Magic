package com.puffofficial.electromagic.client.helper;

import com.puffofficial.electromagic.api.EMEnergy;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;

import java.util.Objects;
import java.util.function.Consumer;

public final class TooltipHelper {
    public static void energyTooltip(ItemStack stack, Consumer<Component> tooltip, int color) {
        Objects.requireNonNull(stack, "stack");
        Objects.requireNonNull(tooltip, "tooltip");
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack != null) {
            tooltip.accept(Component.translatable("tooltip.electromagic.energy_stored",
                            FormattingHelper.formatEnergy(capabilityStack.getAmountAsInt()),
                            FormattingHelper.formatEnergy(capabilityStack.getCapacityAsInt()))
                    .withColor(color));
        }
    }

    public static void energyConsumptionPerOperationTooltip(Consumer<Component> tooltip, int energy) {
        Objects.requireNonNull(tooltip, "tooltip");
        tooltip.accept(Component.translatable("tooltip.electromagic.energy_per_operation",
                FormattingHelper.formatEnergy(energy)));
    }

    public static void energyPerSpecialOperationTick(Consumer<Component> tooltip, int energy) {
        Objects.requireNonNull(tooltip, "tooltip");
        tooltip.accept(Component.translatable("tooltip.electromagic.energy_per_tick_special_operation",
                FormattingHelper.formatEnergy(energy)));
    }

    public static void energyPerSpecialOperation(Consumer<Component> tooltip, int energy) {
        Objects.requireNonNull(tooltip, "tooltip");
        tooltip.accept(Component.translatable("tooltip.electromagic.energy_special_operation",
                FormattingHelper.formatEnergy(energy)));
    }
}
