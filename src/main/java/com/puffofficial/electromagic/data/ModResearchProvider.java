package com.puffofficial.electromagic.data;

import com.blackmoss.lazycat.thaumaturge.research.LazyCatResearchProvider;
import com.leclowndu93150.thaumaturge.api.aspect.TTAspects;
import com.leclowndu93150.thaumaturge.api.capability.KnowledgeType;
import com.leclowndu93150.thaumaturge.api.research.TTResearchCategories;
import com.puffofficial.electromagic.ElectroMagic;
import net.minecraft.data.PackOutput;

public final class ModResearchProvider extends LazyCatResearchProvider {
    public ModResearchProvider(PackOutput output) {
        super(output, ElectroMagic.MODID);
    }

    @Override
    protected void addResearch() {
        context.category("electromagic:electromagic")
                .background("electromagic:textures/research/electromagic_background.png")
                .overlayBackground("electromagic:textures/research/electromagic_overlay.png")
                .formula(TTAspects.MACHINA)
                .formula(TTAspects.INSTRUMENTUM)
                .formula(TTAspects.POTENTIA)
                .save();

        context.entry("electromagic:electromagic", "base_electromagic")
                .parent("thaumaturge:elemental_tools")
                .position(0, 0)
                .stage()
                .requiredKnowledge(KnowledgeType.THEORY, TTResearchCategories.INFUSION)
                .end()
                .noteAspect(TTAspects.MACHINA)
                .noteAspect(TTAspects.POTENTIA, 10)
                .noteAspect(TTAspects.SENSUS)
                .complexity(2)
                .save();
    }
}
