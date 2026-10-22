package com.puffofficial.electromagictools.api.content.item.tool.elemental;

import com.puffofficial.electromagictools.api.EMTValues;
import com.puffofficial.electromagictools.api.helpers.TooltipHelper;
import com.puffofficial.electromagictools.api.content.item.tool.electric.ElectricDrillItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.TooltipFlag;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class ElementalElectricDrillItem extends ElectricDrillItem {
    private static final int USE_DURATION_TICKS = 72000;
    private static final double MAGNET_RANGE = 10.0;

    public ElementalElectricDrillItem(Tier tier, Properties properties) {
        super(tier, properties);
    }
    @Override
    public void appendHoverText(@NotNull ItemStack stack, @NotNull TooltipContext context, @NotNull List<Component> tooltipComponents, @NotNull TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        TooltipHelper.energyPerSpecialOperation(tooltipComponents, EMTValues.ENERGY_PER_SOUND, 3);
    }
}
