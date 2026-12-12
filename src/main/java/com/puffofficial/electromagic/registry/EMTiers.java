package com.puffofficial.electromagic.registry;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.ToolMaterial;
import net.neoforged.neoforge.common.Tags;

public final class EMTiers {
    public static final ToolMaterial ELECTRIC_TIER = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            256,
            5.5f,
            2f,
            14,
            Tags.Items.SLIME_BALLS
    );

    public static final ToolMaterial MAGICAL_TIER = new ToolMaterial(
            BlockTags.INCORRECT_FOR_NETHERITE_TOOL,
            512,
            6.5f,
            2f,
            16,
            Tags.Items.SLIME_BALLS
    );
}
