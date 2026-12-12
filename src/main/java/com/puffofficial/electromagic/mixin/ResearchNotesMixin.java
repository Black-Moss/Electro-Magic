package com.puffofficial.electromagic.mixin;

import com.leclowndu93150.thaumaturge.content.research.note.ResearchNotes;
import com.leclowndu93150.thaumaturge.registry.TTItemTags;
import com.puffofficial.electromagic.registry.EMValues;
import com.puffofficial.electromagic.api.EMEnergy;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ResearchNotes.class)
public class ResearchNotesMixin {
    @Inject(
            method = "consumeInk(Lnet/minecraft/world/entity/player/Player;Z)Z",
            at = @At(value = "HEAD"),
            cancellable = true)
    private static void electromagic$consumeInk(Player player, boolean simulate, CallbackInfoReturnable<Boolean> cir) {
        Inventory inv = player.getInventory();
        for (int i = 0; i < inv.getContainerSize(); i++) {
            ItemStack stack = inv.getItem(i);
            if (stack.is(TTItemTags.SCRIBING_TOOLS)) {
                EnergyHandler capabilityStack = EMEnergy.item(stack);
                if (capabilityStack != null && capabilityStack.getAmountAsInt() >= EMValues.ENERGY_PER_SCRIBING) {
                    if (!simulate) {
                        EMEnergy.extract(capabilityStack, EMValues.ENERGY_PER_SCRIBING);
                    }
                    cir.setReturnValue(true);
                    return;
                }
            }
        }
    }
}
