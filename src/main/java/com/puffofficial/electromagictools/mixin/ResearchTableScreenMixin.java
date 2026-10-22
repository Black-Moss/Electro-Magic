package com.puffofficial.electromagictools.mixin;

import com.leclowndu93150.thaumaturge.client.screen.research.ResearchTableScreen;
import com.puffofficial.electromagictools.api.EMTValues;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.energy.IEnergyStorage;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@SuppressWarnings("unused")
@Mixin(ResearchTableScreen.class)
public class ResearchTableScreenMixin {

    @Inject(method = "hasInkReady()Z", at = @At("HEAD"), cancellable = true)
    private void electromagictools$hasInkReady(CallbackInfoReturnable<Boolean> cir) {
        ResearchTableScreen menu = (ResearchTableScreen) (Object) this;
        var tools = menu.getMenu().slots.getFirst().getItem();
        IEnergyStorage energy = tools.getCapability(Capabilities.EnergyStorage.ITEM);
        if (energy != null) {
            cir.setReturnValue(energy.getEnergyStored() >= EMTValues.ENERGY_PER_SCRIBING);
        }
    }
}
