package com.puffofficial.electromagictools.compat.jade;

import com.puffofficial.electromagictools.ElectroMagicTools;
import com.puffofficial.electromagictools.api.EMTValues;
import com.puffofficial.electromagictools.api.content.block.entity.NodeSiphonBlockEntity;
import com.puffofficial.electromagictools.api.helpers.FormattingHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.BoxStyle;
import snownee.jade.api.ui.IElement;
import snownee.jade.api.ui.IElementHelper;
import snownee.jade.api.ui.ScreenDirection;

public enum NodeSiphonComponentProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, BlockAccessor blockAccessor, IPluginConfig iPluginConfig) {
        int currentEnergy = blockAccessor.getServerData().getInt("energyStored");
        int maxEnergy = blockAccessor.getServerData().getInt("maxEnergyStored");

        iTooltip.add(Component.translatable("electromagictools.jade.energy_for_processing",
                        FormattingHelper.formatEnergy(blockAccessor.getServerData().getInt("processedEnergy"))
        ));

        IElementHelper helper = IElementHelper.get();

        // 2. Create text to display over/next to the bar
        Component text = Component.literal(FormattingHelper.formatEnergy(currentEnergy).getString() + " / " + FormattingHelper.formatEnergy(maxEnergy).getString());

        // 3. Create the progress bar element
        // Arguments: progress ratio (0.0f - 1.0f), text component, options, progress bar style/color
        float ratio = (float) currentEnergy / maxEnergy;
        IElement progressBar = helper.progress(ratio, text, helper.progressStyle().textColor(0xffffff).color(EMTValues.EnergyColors.CHARGED_SECONDARY, EMTValues.EnergyColors.CHARGED), BoxStyle.getNestedBox(), true);

        // 4. Append it to the tooltip
        iTooltip.add(progressBar);
    }

    @Override
    public ResourceLocation getUid() {
        return ElectroMagicTools.id("node_siphon");
    }

    @Override
    public void appendServerData(CompoundTag compoundTag, BlockAccessor blockAccessor) {
        NodeSiphonBlockEntity nodeSiphonBlockEntity = (NodeSiphonBlockEntity) blockAccessor.getBlockEntity();
        compoundTag.putInt("processedEnergy", nodeSiphonBlockEntity.getProcessedEnergy());
        compoundTag.putInt("energyStored", nodeSiphonBlockEntity.getEnergyStorage().getEnergyStored());
        compoundTag.putInt("maxEnergyStored", nodeSiphonBlockEntity.getEnergyStorage().getMaxEnergyStored());

    }
}
