package com.puffofficial.electromagic.compat.jade;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.client.helper.FormattingHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.NonNull;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;

public enum NodeSiphonComponentProvider implements IBlockComponentProvider {
    INSTANCE;

    @Override
    public void appendTooltip(ITooltip iTooltip, BlockAccessor blockAccessor, @NonNull IPluginConfig iPluginConfig) {
        int currentEnergy = blockAccessor.getServerData().getInt("energyStored").orElse(0);
        int maxEnergy = blockAccessor.getServerData().getInt("maxEnergyStored").orElse(0);
        int processedEnergy = blockAccessor.getServerData().getInt("processedEnergy").orElse(0);

        iTooltip.add(Component.translatable("config.jade.plugin_electromagic.node_siphon.current_output",
                FormattingHelper.formatEnergy(currentEnergy)));
        iTooltip.add(Component.translatable("config.jade.plugin_electromagic.node_siphon.energy_for_processing",
                FormattingHelper.formatEnergy(processedEnergy)));
        iTooltip.add(Component.literal(
                FormattingHelper.formatEnergy(currentEnergy).getString() + " / " + FormattingHelper.formatEnergy(maxEnergy).getString()));
    }

    @Override
    public @NonNull Identifier getUid() {
        return ElectroMagic.id("node_siphon");
    }
}
