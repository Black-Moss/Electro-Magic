package com.puffofficial.electromagic.client.block;

import com.leclowndu93150.thaumaturge.client.render.blockentity.NodeStabilizerRenderState;
import com.leclowndu93150.thaumaturge.client.render.blockentity.NodeStabilizerRenderer;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.puffofficial.electromagic.block.entity.NodeSiphonBlockEntity;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.feature.ModelFeatureRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.world.phys.Vec3;
import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

public class NodeSiphonRenderer implements BlockEntityRenderer<NodeSiphonBlockEntity, NodeStabilizerRenderState> {
    public NodeSiphonRenderer(BlockEntityRendererProvider.Context context) {
    }

    @Override
    public @NonNull NodeStabilizerRenderState createRenderState() {
        return new NodeStabilizerRenderState();
    }

    @Override
    public void extractRenderState(
            @NonNull NodeSiphonBlockEntity blockEntity,
            @NonNull NodeStabilizerRenderState state,
            float partialTick,
            @NonNull Vec3 cameraPosition,
            ModelFeatureRenderer.@Nullable CrumblingOverlay breakProgress) {
        BlockEntityRenderer.super.extractRenderState(blockEntity, state, partialTick, cameraPosition, breakProgress);
        state.count = blockEntity.getCount();
    }

    @Override
    public void submit(
            @NonNull NodeStabilizerRenderState state,
            @NonNull PoseStack poseStack,
            @NonNull SubmitNodeCollector collector,
            @NonNull CameraRenderState camera) {
        poseStack.pushPose();
        poseStack.translate(0.5F, 1.0F, 0.5F);
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        NodeStabilizerRenderer.submitParts(state.count, false, 0.0F, poseStack, collector, state.light);
        poseStack.popPose();
    }

    @Override
    public boolean shouldRenderOffScreen() {
        return true;
    }
}
