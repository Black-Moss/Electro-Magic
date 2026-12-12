package com.puffofficial.electromagic.item.tool.electric;

import com.puffofficial.electromagic.registry.EMValues;
import com.puffofficial.electromagic.api.EMEnergy;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ToolMaterial;
import net.minecraft.world.item.component.Tool;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.jetbrains.annotations.NotNull;

public class ElectricDrillItem extends ElectricToolItem {
    public ElectricDrillItem(ToolMaterial material, Item.Properties properties) {
        super(material, BlockTags.MINEABLE_WITH_PICKAXE, properties);
    }

    @Override
    public boolean mineBlock(
            ItemStack stack,
            @NotNull Level level,
            @NotNull BlockState state,
            @NotNull BlockPos pos,
            @NotNull LivingEntity miningEntity) {
        Tool tool = stack.get(DataComponents.TOOL);
        EnergyHandler capabilityStack = EMEnergy.item(stack);

        if (capabilityStack != null && tool != null) {
            if (!level.isClientSide() && state.getDestroySpeed(level, pos) != 0.0F && tool.damagePerBlock() > 0) {
                if (capabilityStack.getAmountAsInt() >= EMValues.ENERGY_PER_BLOCK) {
                    EMEnergy.extract(capabilityStack, EMValues.ENERGY_PER_BLOCK);
                } else {
                    stack.hurtAndBreak(tool.damagePerBlock(), miningEntity, EquipmentSlot.MAINHAND);
                }
                return true;
            }
        }
        return false;
    }
}
