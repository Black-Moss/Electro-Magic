package com.puffofficial.electromagic.item;

import com.puffofficial.electromagic.client.helper.ColorHelper;
import com.puffofficial.electromagic.registry.EMDataComponents;
import com.puffofficial.electromagic.registry.EMValues;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class CondensationCoreItem extends Item {
    private final int templateCapacity;
    private final int fluxCapacity;
    private final int fluxPerVis;
    private final int minNodeVis;

    public CondensationCoreItem(
            Properties properties,
            int templateCapacity,
            int fluxCapacity,
            int fluxPerVis,
            int minNodeVis) {
        super(properties.stacksTo(1)
                .component(EMDataComponents.CORE_CHARGE.get(), templateCapacity)
                .component(EMDataComponents.CORE_FLUX.get(), 0));
        this.templateCapacity = templateCapacity;
        this.fluxCapacity = fluxCapacity;
        this.fluxPerVis = fluxPerVis;
        this.minNodeVis = minNodeVis;
    }

    public int getTemplateCapacity() {
        return this.templateCapacity;
    }

    public int getFluxCapacity() {
        return this.fluxCapacity;
    }

    public int getFluxPerVis() {
        return this.fluxPerVis;
    }

    public int getMinNodeVis() {
        return this.minNodeVis;
    }

    public int getCharge(ItemStack stack) {
        return stack.getOrDefault(EMDataComponents.CORE_CHARGE.get(), this.templateCapacity);
    }

    public int getFlux(ItemStack stack) {
        return stack.getOrDefault(EMDataComponents.CORE_FLUX.get(), 0);
    }

    public void setCharge(ItemStack stack, int amount) {
        stack.set(EMDataComponents.CORE_CHARGE.get(), Mth.clamp(amount, 0, this.templateCapacity));
    }

    public void setFlux(ItemStack stack, int amount) {
        stack.set(EMDataComponents.CORE_FLUX.get(), Mth.clamp(amount, 0, this.fluxCapacity));
    }

    public boolean isSpent(ItemStack stack) {
        return this.getCharge(stack) <= 0;
    }

    public boolean isFluxFull(ItemStack stack) {
        return this.getFlux(stack) >= this.fluxCapacity;
    }

    public boolean consumeTemplate(ItemStack stack, int vis) {
        if (vis <= 0) {
            return true;
        }
        int charge = this.getCharge(stack);
        if (charge < vis) {
            return false;
        }
        this.setCharge(stack, charge - vis);
        return true;
    }

    @Override
    public boolean isBarVisible(@NotNull ItemStack stack) {
        return this.getCharge(stack) < this.templateCapacity;
    }

    @Override
    public int getBarWidth(@NotNull ItemStack stack) {
        if (this.templateCapacity <= 0) {
            return 0;
        }
        return Math.round((float) this.getCharge(stack) * 13.0F / (float) this.templateCapacity);
    }

    @Override
    public int getBarColor(@NotNull ItemStack stack) {
        if (this.templateCapacity <= 0) {
            return EMValues.EnergyColors.DISCHARGED;
        }
        return ColorHelper.lerpColor(
                EMValues.EnergyColors.DISCHARGED,
                EMValues.EnergyColors.CHARGED,
                (float) this.getCharge(stack) / (float) this.templateCapacity);
    }

    @SuppressWarnings("deprecation")
    @Override
    public void appendHoverText(
            @NotNull ItemStack stack,
            @NotNull Item.TooltipContext context,
            @NotNull TooltipDisplay display,
            @NotNull Consumer<Component> tooltipComponents,
            @NotNull TooltipFlag tooltipFlag) {
        tooltipComponents.accept(Component.translatable("tooltip.electromagic.core_template",
                this.getCharge(stack), this.templateCapacity).withColor(this.getBarColor(stack)));
        tooltipComponents.accept(Component.translatable("tooltip.electromagic.core_flux",
                this.getFlux(stack), this.fluxCapacity).withColor(0x9a6ad4));
        tooltipComponents.accept(Component.translatable("tooltip.electromagic.core_flux_per_vis",
                this.fluxPerVis));
        if (this.isSpent(stack)) {
            tooltipComponents.accept(Component.translatable("tooltip.electromagic.core_spent").withColor(EMValues.EnergyColors.DISCHARGED));
        }
    }
}
