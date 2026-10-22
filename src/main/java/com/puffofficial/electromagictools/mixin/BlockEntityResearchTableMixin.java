package com.puffofficial.electromagictools.mixin;

import com.leclowndu93150.thaumaturge.content.research.table.BlockEntityResearchTable;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.puffofficial.electromagictools.ElectroMagicTools;
import com.puffofficial.electromagictools.api.EMTValues;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings("unused")
@Mixin(BlockEntityResearchTable.class)
public abstract class BlockEntityResearchTableMixin {
    @Inject(method = "hasInkReady()Z", at = @At("HEAD"), cancellable = true)
    private void electromagictools$hasInkReady(CallbackInfoReturnable<Boolean> cir) {
        BlockEntityResearchTable self = (BlockEntityResearchTable) (Object) this;
        ItemStack tools = self.items().getStackInSlot(0).copyWithCount(1);
        IEnergyStorage energy = tools.getCapability(Capabilities.EnergyStorage.ITEM);
        if (energy != null) {
            cir.setReturnValue(
                    energy.getEnergyStored() >= EMTValues.ENERGY_PER_SCRIBING
            );
        }
    }

    @WrapOperation(method = "consumeInk", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;setDamageValue(I)V"))
    private void electromagictools$consumeInk(ItemStack stack, int damage, Operation<Void> original) {
        IEnergyStorage energy = stack.getCapability(Capabilities.EnergyStorage.ITEM);
        if (energy != null && energy.getEnergyStored() >= EMTValues.ENERGY_PER_SCRIBING) {
            energy.extractEnergy(EMTValues.ENERGY_PER_SCRIBING, false);
        } else original.call(stack, damage);
    }
}
