package com.puffofficial.electromagictools.common.client;

import com.leclowndu93150.thaumaturge.TTIds;
import com.leclowndu93150.thaumaturge.client.golem.GolemMeshes;
import com.leclowndu93150.thaumaturge.client.model.mesh.TTMesh;
import com.leclowndu93150.thaumaturge.client.model.mesh.TTMeshPart;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.puffofficial.electromagictools.ElectroMagicTools;
import com.puffofficial.electromagictools.api.content.block.entity.NodeSiphonBlockEntity;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.resources.ResourceLocation;

import javax.annotation.Nullable;
import javax.annotation.ParametersAreNonnullByDefault;

@SuppressWarnings("unused")
public class NodeSiphonRenderer implements BlockEntityRenderer<NodeSiphonBlockEntity> {
    public NodeSiphonRenderer(BlockEntityRendererProvider.Context context) {}

    private static final ResourceLocation MODEL = TTIds.rl("models/mesh/node_stabilizer.ttmesh");
    private static final ResourceLocation TEXTURE = ElectroMagicTools.id("textures/block/node_siphon.png");
    private static final ResourceLocation OVERLAY_TEXTURE = ElectroMagicTools.id("textures/block/node_siphon_over.png");
    private static final RenderType BASE = RenderType.entityCutout(TEXTURE);
    private static final RenderType OVERLAY = RenderType.entityTranslucent(OVERLAY_TEXTURE);

    @ParametersAreNonnullByDefault
    @Override
    public void render(NodeSiphonBlockEntity nodeSiphonBlockEntity, float v, PoseStack poseStack, MultiBufferSource multiBufferSource, int light, int overlay) {
        poseStack.pushPose();
        poseStack.translate(0.5F, 1.0F, 0.5F);
        poseStack.mulPose(Axis.XP.rotationDegrees(90.0F));
        submitParts(nodeSiphonBlockEntity.getCount(), poseStack, multiBufferSource, light);
        poseStack.popPose();
    }

    public static void submitParts(int count, PoseStack poseStack, MultiBufferSource buffers, int light) {
        TTMesh mesh = GolemMeshes.get(MODEL);
        TTMeshPart lock = findPart(mesh, "lock");
        TTMeshPart piston = findPart(mesh, "piston");

        float extension = Math.min(50, count) / 137.0F;

        if (lock != null) {
            GolemMeshes.renderPart(lock, poseStack.last(), buffers.getBuffer(BASE), light, 0xFFFFFFFF);
        }
        if (piston != null) {
            for (int arm = 0; arm < 4; arm++) {
                poseStack.pushPose();
                poseStack.mulPose(Axis.ZP.rotationDegrees(90.0F * arm));
                poseStack.mulPose(Axis.YP.rotationDegrees(45.0F));
                poseStack.translate(0.0F, 0.0F, extension);
                PoseStack.Pose armPose = poseStack.last();
                GolemMeshes.renderPart(piston, armPose, buffers.getBuffer(BASE), light, 0xFFFFFFFF);
                GolemMeshes.renderPart(piston, armPose, buffers.getBuffer(OVERLAY), light, 0xFFFFFFFF);
                poseStack.popPose();
            }
        }
    }

    private static @Nullable TTMeshPart findPart(TTMesh mesh, String name) {
        for(TTMeshPart part : mesh.parts()) {
            if (name.equals(part.name())) {
                return part;
            }
        }
        return null;
    }

    @ParametersAreNonnullByDefault
    @Override
    public boolean shouldRenderOffScreen(NodeSiphonBlockEntity blockEntity) {
        return true;
    }
}
