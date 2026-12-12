package com.puffofficial.electromagic.mixin;

import com.leclowndu93150.thaumaturge.content.research.table.BlockEntityResearchTable;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.puffofficial.electromagic.registry.EMValues;
import com.puffofficial.electromagic.api.EMEnergy;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BlockEntityResearchTable.class)
public abstract class BlockEntityResearchTableMixin {
    @Inject(method = "hasInkReady()Z", at = @At("HEAD"), cancellable = true)
    private void electromagic$hasInkReady(CallbackInfoReturnable<Boolean> cir) {
        BlockEntityResearchTable self = (BlockEntityResearchTable) (Object) this;
        ItemStack tools = self.items().copyToList().getFirst().copyWithCount(1);
        EnergyHandler energy = EMEnergy.item(tools);
        if (energy != null) {
            cir.setReturnValue(energy.getAmountAsInt() >= EMValues.ENERGY_PER_SCRIBING);
        }
    }

    @WrapOperation(method = "consumeInk", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;setDamageValue(I)V"))
    private void electromagic$consumeInk(ItemStack stack, int value, Operation<Void> original) {
        EnergyHandler energy = EMEnergy.item(stack);
        if (energy != null && energy.getAmountAsInt() >= EMValues.ENERGY_PER_SCRIBING) {
            EMEnergy.extract(energy, EMValues.ENERGY_PER_SCRIBING);
        } else {
            original.call(stack, value);
        }
    }
}
