package com.puffofficial.electromagic.item;

import com.puffofficial.electromagic.client.helper.ColorHelper;
import com.puffofficial.electromagic.api.EMEnergy;
import com.puffofficial.electromagic.client.helper.TooltipHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

import static com.puffofficial.electromagic.registry.EMValues.EnergyColors;

public class EnergyStorageItem extends Item {
    public EnergyStorageItem(Properties properties) {
        super(properties);
    }

    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        return capabilityStack != null && capabilityStack.getAmountAsInt() > 0;
    }

    @Override
    public int getBarWidth(@NonNull ItemStack stack) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack == null) {
            return 0;
        }
        return Math.round((float) capabilityStack.getAmountAsInt() * 13.0F / (float) capabilityStack.getCapacityAsInt());
    }

    @Override
    public int getBarColor(@NonNull ItemStack stack) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack == null) {
            return EnergyColors.DISCHARGED;
        }
        return ColorHelper.lerpColor(
                EnergyColors.DISCHARGED,
                EnergyColors.CHARGED,
                (float) capabilityStack.getAmountAsInt() / capabilityStack.getCapacityAsInt());
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(
            @NotNull ItemStack stack,
            @NotNull Item.TooltipContext context,
            @NotNull TooltipDisplay display,
            @NotNull Consumer<Component> tooltipComponents,
            @NotNull TooltipFlag tooltipFlag) {
        TooltipHelper.energyTooltip(stack, tooltipComponents, getBarColor(stack));
    }
}
