package com.puffofficial.electromagic.data.lang;

import com.blackmoss.lazycat.lang.LazyCatLanguageProvider;
import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.registry.EMBlocks;
import com.puffofficial.electromagic.registry.EMItems;
import net.minecraft.data.PackOutput;

public class EnUsProvider extends LazyCatLanguageProvider {
    public EnUsProvider(PackOutput output) {
        super(output, ElectroMagic.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("item_group.electromagic", "ElectroMagic Tools");

        // Items
        add(EMItems.PLACEHOLDER_BATTERY.get(), "Placeholder Battery");
        add(EMItems.ELECTRIC_SCRIBING_TOOLS.get(), "Electric Scribing Tools");
        add(EMItems.ELECTRIC_DRILL.get(), "Electric Drill");
        add(EMItems.ELECTRIC_SAW.get(), "Electric Saw");
        add(EMItems.ELEMENTAL_DRILL.get(), "Electric Drill of the Core");
        add(EMItems.ELEMENTAL_SAW.get(), "Electric Saw of the Stream");

        // Blocks
        add(EMBlocks.NODE_SIPHON.get(), "Node Siphon");

        // Jade
        add("electromagic.jade.current_output", "Current Output: %s");
        add("electromagic.jade.energy_for_processing", "Energy For Processing: %s");

        // Tooltips and stuff
        addTooltip("energy_stored", "§7Energy Stored: %s/%s");
        addTooltip("energy_per_operation", "§7Energy Per Operation: %s");
        addTooltip("energy_per_tick_special_operation", "§7Energy Per Special Operation Tick: %s");
        addTooltip("energy_special_operation", "§7Energy Per Special Operation: %s");

        // Research
        add("research_category.electromagic.electromagic", "ElectroMagic Tools");

        add("research.electromagic.introduction.name", "Vis and Energy");
        add("research.electromagic.introduction.stage_0", "I for sure can say that vis and regular energy are different things, but what if I try to unify them in to one? <BR>What if it unlocks new methods of energy production? Replacing Vis with energy and vice-versa?");
        add("research.electromagic.introduction.completed", "Whilst being completely different things, vis and energy have the same nature, they're different only in a method how you use them. <BR>I should try converting vis in to energy.");
    }
}
