package com.puffofficial.electromagic.mixin;

import com.leclowndu93150.thaumaturge.content.equipment.*;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.puffofficial.electromagic.registry.EMValues;
import com.puffofficial.electromagic.api.EMEnergy;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(InfusionEnchantmentEvents.class)
public class InfusionEnchantmentsMixin {
    @WrapOperation(
            method = "onBreakBlock",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V"))
    private static void electromagic$onBreakBlock(
            ItemStack stack,
            int amount,
            LivingEntity owner,
            EquipmentSlot slot,
            Operation<Void> original) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack != null && capabilityStack.getAmountAsInt() >= EMValues.ENERGY_PER_BLOCK) {
            EMEnergy.extract(capabilityStack, EMValues.ENERGY_PER_BLOCK);
        } else {
            original.call(stack, amount, owner, slot);
        }
    }

    @WrapOperation(
            method = "onRightClickBlock",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V"))
    private static void electromagic$onRightClickBlock(
            ItemStack stack,
            int amount,
            LivingEntity owner,
            EquipmentSlot slot,
            Operation<Void> original) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack != null && capabilityStack.getAmountAsInt() >= EMValues.ENERGY_PER_SOUND) {
            EMEnergy.extract(capabilityStack, EMValues.ENERGY_PER_SOUND);
        } else {
            original.call(stack, amount, owner, slot);
        }
    }
}
