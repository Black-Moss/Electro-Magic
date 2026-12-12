package com.puffofficial.electromagic.mixin;

import com.leclowndu93150.thaumaturge.client.screen.research.ResearchTableScreen;
import com.puffofficial.electromagic.registry.EMValues;
import com.puffofficial.electromagic.api.EMEnergy;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(ResearchTableScreen.class)
public class ResearchTableScreenMixin {
    @Inject(method = "hasInkReady()Z", at = @At("HEAD"), cancellable = true)
    private void electromagic$hasInkReady(CallbackInfoReturnable<Boolean> cir) {
        ResearchTableScreen menu = (ResearchTableScreen) (Object) this;
        var tools = menu.getMenu().slots.getFirst().getItem();
        EnergyHandler energy = EMEnergy.item(tools);
        if (energy != null) {
            cir.setReturnValue(energy.getAmountAsInt() >= EMValues.ENERGY_PER_SCRIBING);
        }
    }
}
