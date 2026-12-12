package com.puffofficial.electromagic.registry;

import com.puffofficial.electromagic.ElectroMagic;
import com.puffofficial.electromagic.block.entity.NodeSiphonBlockEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class EMBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, ElectroMagic.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<NodeSiphonBlockEntity>> NODE_SIPHON = BLOCK_ENTITIES.register(
            "node_siphon_block_entity", () -> new BlockEntityType<>(
                    NodeSiphonBlockEntity::new,
                    EMBlocks.NODE_SIPHON.get()
            )
    );
}
