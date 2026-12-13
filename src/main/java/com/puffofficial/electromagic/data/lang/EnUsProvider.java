package com.puffofficial.electromagic.data.lang;

import com.blackmoss.lazycat.lang.LazyCatLanguageProvider;
import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.registry.EMBlocks;
import com.puffofficial.electromagic.registry.EMCreativeTab;
import com.puffofficial.electromagic.registry.EMItems;
import net.minecraft.data.PackOutput;

public final class EnUsProvider extends LazyCatLanguageProvider {
    public EnUsProvider(PackOutput output) {
        super(output, ElectroMagic.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        tooltip();
        research();
        jade();

        addCreativeModeTab(EMCreativeTab.ELECTRO_MAGIC.get(), "Electro Magic");

//        addItem(EMItems.PLACEHOLDER_BATTERY, "Placeholder Battery");
        addItem(EMItems.ELECTRIC_SCRIBING_TOOLS, "Electric Scribing Tools");
//        addItem(EMItems.ELECTRIC_DRILL, "Electric Drill");
//        addItem(EMItems.ELECTRIC_SAW, "Electric Saw");
//        addItem(EMItems.ELEMENTAL_DRILL, "Electric Drill of the Core");
//        addItem(EMItems.ELEMENTAL_SAW, "Electric Saw of the Stream");
        addItem(EMItems.COARSE_CONDENSATION_CORE, "Coarse Condensation Core");
        addItem(EMItems.FINE_CONDENSATION_CORE, "Fine Condensation Core");
        addItem(EMItems.DEEP_CONDENSATION_CORE, "Deep Condensation Core");

        addBlock(EMBlocks.NODE_SIPHON, "Node Siphon");
    }

    private void tooltip() {
        addTooltip("energy_stored", "§7Energy Stored: %s/%s");
        addTooltip("energy_per_operation", "§7Energy Per Operation: %s");
        addTooltip("energy_per_tick_special_operation", "§7Energy Per Special Operation Tick: %s");
        addTooltip("energy_special_operation", "§7Energy Per Special Operation: %s");
        addTooltip("core_template", "§7Template Left: %s/%s");
        addTooltip("core_flux", "§7Stored Flux: %s/%s");
        addTooltip("core_flux_per_vis", "§7Flux per 1 vis: %s");
        addTooltip("core_spent", "§cTemplate exhausted, this core is spent");
    }

    private void research() {
        addResearchCategory("electromagic", "Electro Magic");
        addResearch("base_electromagic", "Vis and Energy",
                "I for sure can say that vis and regular energy are different things, but what if I try to unify them in to one? " +
                        "<BR>What if it unlocks new methods of energy production? Replacing Vis with energy and vice-versa?",
                "Whilst being completely different things, vis and energy have the same nature, they're different only in a method how you use them. " +
                        "<BR>I should try converting vis in to energy.");
    }

    private void jade() {
        add("config.jade.plugin_electromagic.node_siphon", "Node Siphon");

        add("config.jade.plugin_electromagic.node_siphon.current_output", "Current Output: %s");
        add("config.jade.plugin_electromagic.node_siphon.energy_for_processing", "Energy For Processing: %s");
    }
}
