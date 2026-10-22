package com.puffofficial.electromagictools.mixin;

import com.leclowndu93150.thaumaturge.api.items.InfusionEnchantment;
import com.leclowndu93150.thaumaturge.content.equipment.*;
import com.leclowndu93150.thaumaturge.registry.TTSounds;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.puffofficial.electromagictools.api.EMTValues;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.injection.At;

import java.util.Objects;


/*
* Basically just copying enchantments and making so they consume energy instead of durability,
* Should work with other mods, unless they add their own electric tools with FE capability and specifically those 2 infusion enchantments, then they will use EMT's values by default.
*/

@SuppressWarnings("unused")
@Mixin(InfusionEnchantmentEvents.class)
public class InfusionEnchantmentsMixin {

    @WrapOperation(method = "onBreakBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V"))
    private static void electromagictools$onBreakBlock(ItemStack stack, int amount, LivingEntity entity, EquipmentSlot slot, Operation<Void> original) {
        if (stack.getCapability(Capabilities.EnergyStorage.ITEM) != null && stack.getCapability(Capabilities.EnergyStorage.ITEM).getEnergyStored() >= EMTValues.ENERGY_PER_BLOCK) {
            IEnergyStorage capabilityStack = stack.getCapability(Capabilities.EnergyStorage.ITEM);

            assert capabilityStack != null;
            capabilityStack.extractEnergy(EMTValues.ENERGY_PER_BLOCK, false);
        } else original.call(stack, amount, entity, slot);
    }

    @WrapOperation(method = "onRightClickBlock", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;hurtAndBreak(ILnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/entity/EquipmentSlot;)V"))
    private static void electromagictools$onRightClickBlock(ItemStack stack, int amount, LivingEntity entity, EquipmentSlot slot, Operation<Void> original) {
        if (stack.getCapability(Capabilities.EnergyStorage.ITEM) != null && stack.getCapability(Capabilities.EnergyStorage.ITEM).getEnergyStored() >= EMTValues.ENERGY_PER_SOUND) {
            IEnergyStorage capabilityStack = stack.getCapability(Capabilities.EnergyStorage.ITEM);

            assert capabilityStack != null;
            capabilityStack.extractEnergy(EMTValues.ENERGY_PER_SOUND, false);
        } else original.call(stack, amount, entity, slot);
    }
}
