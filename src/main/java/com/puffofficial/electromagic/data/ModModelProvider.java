package com.puffofficial.electromagic.data;

import com.blackmoss.lazycat.model.LazyCatModelProvider;
import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.registry.EMBlocks;
import com.puffofficial.electromagic.registry.EMItems;
import net.minecraft.data.PackOutput;

public final class ModModelProvider extends LazyCatModelProvider {
    public ModModelProvider(PackOutput output) {
        super(output, ElectroMagic.MODID);
    }

    @Override
    protected void addModels() {
        blockCustom(EMBlocks.NODE_SIPHON.get());
//        itemFlat(EMItems.PLACEHOLDER_BATTERY.get());
        plainModel(EMItems.ELECTRIC_SCRIBING_TOOLS.get(), ElectroMagic.id("item/placeholder_item"));
//        itemTwoLayered(
//                EMItems.ELECTRIC_DRILL.get(),
//                ElectroMagic.id("item/tool/drill/electric"),
//                ElectroMagic.id("item/tool/drill/head_default")
//        );
//        itemTwoLayered(
//                EMItems.ELECTRIC_SAW.get(),
//                ElectroMagic.id("item/tool/saw/electric"),
//                ElectroMagic.id("item/tool/saw/head_default")
//        );
//        itemTwoLayered(
//                EMItems.ELEMENTAL_DRILL.get(),
//                ElectroMagic.id("item/tool/drill/magical"),
//                ElectroMagic.id("item/tool/drill/head_elemental")
//        );
//        itemTwoLayered(
//                EMItems.ELEMENTAL_SAW.get(),
//                ElectroMagic.id("item/tool/saw/magical"),
//                ElectroMagic.id("item/tool/saw/head_elemental")
//        );
        plainModel(EMItems.COARSE_CONDENSATION_CORE.get(), ElectroMagic.id("item/placeholder_item"));
        plainModel(EMItems.FINE_CONDENSATION_CORE.get(), ElectroMagic.id("item/placeholder_item"));
        plainModel(EMItems.DEEP_CONDENSATION_CORE.get(), ElectroMagic.id("item/placeholder_item"));
    }
}
