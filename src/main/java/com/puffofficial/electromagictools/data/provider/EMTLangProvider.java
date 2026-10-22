package com.puffofficial.electromagictools.data.provider;

import com.puffofficial.electromagictools.ElectroMagicTools;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.LanguageProvider;

public class EMTLangProvider extends LanguageProvider {
    public EMTLangProvider(PackOutput output) {
        super(output, ElectroMagicTools.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.electromagictools", "ElectroMagic Tools");

        // Items
        add("item.electromagictools.electric_drill", "Electric Drill");
        add("item.electromagictools.electric_saw", "Electric Saw");
        add("item.electromagictools.elemental_drill", "Electric Drill of the Core");
        add("item.electromagictools.elemental_saw", "Electric Saw of the Stream");
        add("item.electromagictools.arcane_analyzer", "Arcane Analyzer");

        // Blocks
        add("block.electromagictools.node_siphon", "Node Siphon");

        // Jade
        add("electromagictools.jade.current_output", "Current Output: %s");
        add("electromagictools.jade.energy_for_processing", "Energy For Processing: %s");

        // Tooltips and stuff
        add("electromagictools.energy_stored", "§7Energy Stored: %s/%s");
        add("electromagictools.energy_per_operation", "§7Energy Per Operation: %s");
        add("electromagictools.energy_per_tick_special_operation", "§7Energy Per Special Operation Tick: %s");
        add("electromagictools.energy_special_operation", "§7Energy Per Special Operation: %s");


        // Research
        add("research_category.electromagictools.electromagictools", "ElectroMagic Tools");

        add("research.electromagictools.introduction.name", "Vis and Energy");
        add("research.electromagictools.introduction.stage_0", "I for sure can say that vis and regular energy are different things, but what if I try to unify them in to one? <BR>What if it unlocks new methods of energy production? Replacing Vis with energy and vice-versa?");
        add("research.electromagictools.introduction.completed", "Whilst being completely different things, vis and energy have the same nature, they're different only in a method how you use them. <BR>I should try converting vis in to energy.");
    }
}
