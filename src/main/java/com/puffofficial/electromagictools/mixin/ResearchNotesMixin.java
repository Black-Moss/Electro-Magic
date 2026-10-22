package com.puffofficial.electromagictools.mixin;

import com.leclowndu93150.thaumaturge.content.research.note.ResearchNotes;
import com.leclowndu93150.thaumaturge.registry.TTItemTags;
import com.puffofficial.electromagictools.api.EMTValues;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings("unused")
@Mixin(ResearchNotes.class)
public class ResearchNotesMixin {

    @Inject(method = "consumeInk(Lnet/minecraft/world/entity/player/Player;Z)Z", at = @At(value = "HEAD"), cancellable = true)
    private static void electromagictools$consumeInk(Player player, boolean simulate, CallbackInfoReturnable<Boolean> cir) {
        Inventory inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (stack.is(TTItemTags.SCRIBING_TOOLS) && stack.getCapability(Capabilities.EnergyStorage.ITEM) != null) {
                IEnergyStorage capabilityStack = stack.getCapability(Capabilities.EnergyStorage.ITEM);
                assert capabilityStack != null;
                if (capabilityStack.getEnergyStored() >= EMTValues.ENERGY_PER_SCRIBING) {
                    if (!simulate) {
                        capabilityStack.extractEnergy(EMTValues.ENERGY_PER_SCRIBING, false);
                    }
                    cir.setReturnValue(true);
                } else cir.setReturnValue(false);
            }
        }
    }
}
