package com.puffofficial.electromagic.mixin;

import com.leclowndu93150.thaumaturge.content.equipment.*;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.puffofficial.electromagic.api.EMTValues;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Objects;

@SuppressWarnings("unused")
@Mixin(InfusionEnchantmentEvents.class)
public class InfusionEnchantmentsMixin {
    @WrapOperation(
            method = "onBreakBlock",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V"))
    private static void electromagic$onBreakBlock(
            ItemStack stack,
            int amount,
            LivingEntity entity,
            EquipmentSlot slot,
            Operation<Void> original) {
        if (stack.getCapability(Capabilities.EnergyStorage.ITEM) != null
                && Objects.requireNonNull(stack.getCapability(Capabilities.EnergyStorage.ITEM)).getEnergyStored() >= EMTValues.ENERGY_PER_BLOCK) {
            IEnergyStorage capabilityStack = stack.getCapability(Capabilities.EnergyStorage.ITEM);

            assert capabilityStack != null;
            capabilityStack.extractEnergy(EMTValues.ENERGY_PER_BLOCK, false);
        } else original.call(stack, amount, entity, slot);
    }

    @WrapOperation(
            method = "onRightClickBlock",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V"))
    private static void electromagic$onRightClickBlock(
            ItemStack stack,
            int amount,
            LivingEntity entity,
            EquipmentSlot slot,
            Operation<Void> original) {
        if (stack.getCapability(Capabilities.EnergyStorage.ITEM) != null
                && Objects.requireNonNull(stack.getCapability(Capabilities.EnergyStorage.ITEM)).getEnergyStored() >= EMTValues.ENERGY_PER_SOUND) {
            IEnergyStorage capabilityStack = stack.getCapability(Capabilities.EnergyStorage.ITEM);

            assert capabilityStack != null;
            capabilityStack.extractEnergy(EMTValues.ENERGY_PER_SOUND, false);
        } else original.call(stack, amount, entity, slot);
    }
}
