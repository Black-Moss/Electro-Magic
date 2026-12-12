package com.puffofficial.electromagic.item.tool.electric;

import com.puffofficial.electromagic.registry.EMValues;
import com.puffofficial.electromagic.registry.EMValues.EnergyColors;
import com.puffofficial.electromagic.client.helper.ColorHelper;
import com.puffofficial.electromagic.api.EMEnergy;
import com.puffofficial.electromagic.client.helper.TooltipHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.NonNull;

import java.util.function.Consumer;

public class ElectricToolItem extends Item {
    public ElectricToolItem(ToolMaterial material, TagKey<Block> blocks, Item.Properties properties) {
        super(material.applyToolProperties(properties, blocks, 1.0F, -2.8F, 1.0F));
    }

    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack != null && capabilityStack.getAmountAsInt() > 0) {
            return true;
        }
        return stack.getDamageValue() > 0;
    }

    @Override
    public int getBarWidth(@NonNull ItemStack stack) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack != null && capabilityStack.getAmountAsInt() > 0) {
            return Math.round((float) capabilityStack.getAmountAsInt() * 13.0F / (float) capabilityStack.getCapacityAsInt());
        }
        if (stack.getDamageValue() > 0) {
            return super.getBarWidth(stack);
        }
        return 0;
    }

    @Override
    public int getBarColor(@NonNull ItemStack stack) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack != null && capabilityStack.getAmountAsInt() > 0) {
            return ColorHelper.lerpColor(
                    EnergyColors.DISCHARGED,
                    EnergyColors.CHARGED,
                    (float) capabilityStack.getAmountAsInt() / capabilityStack.getCapacityAsInt()
            );
        }
        return super.getBarColor(stack);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(
            @NotNull ItemStack stack,
            @NotNull Item.TooltipContext context,
            @NotNull TooltipDisplay display,
            @NotNull Consumer<Component> tooltipComponents,
            @NotNull TooltipFlag tooltipFlag) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack != null && capabilityStack.getAmountAsInt() > 0) {
            TooltipHelper.energyTooltip(stack, tooltipComponents, getBarColor(stack));
        } else {
            TooltipHelper.energyTooltip(stack, tooltipComponents, EnergyColors.DISCHARGED);
        }
        TooltipHelper.energyConsumptionPerOperationTooltip(tooltipComponents, EMValues.ENERGY_PER_BLOCK);
    }
}
