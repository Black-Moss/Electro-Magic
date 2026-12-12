package com.puffofficial.electromagic.item.tool.elemental;

import com.puffofficial.electromagic.registry.EMValues;
import com.puffofficial.electromagic.client.helper.TooltipHelper;
import com.puffofficial.electromagic.item.tool.electric.ElectricDrillItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class ElementalElectricDrillItem extends ElectricDrillItem {
    public ElementalElectricDrillItem(ToolMaterial material, Properties properties) {
        super(material, properties);
    }

    @Override
    public void appendHoverText(
            @NotNull ItemStack stack,
            @NotNull Item.TooltipContext context,
            @NotNull TooltipDisplay display,
            @NotNull Consumer<Component> tooltipComponents,
            @NotNull TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, display, tooltipComponents, tooltipFlag);
        TooltipHelper.energyPerSpecialOperation(tooltipComponents, EMValues.ENERGY_PER_SOUND);
    }
}
