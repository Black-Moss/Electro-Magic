package com.puffofficial.electromagic.item.tool.elemental;

import com.leclowndu93150.thaumaturge.api.items.IChanneledItem;
import com.leclowndu93150.thaumaturge.client.effect.ClientEffects;
import com.leclowndu93150.thaumaturge.content.equipment.ItemMagnet;
import com.puffofficial.electromagic.registry.EMValues;
import com.puffofficial.electromagic.api.EMEnergy;
import com.puffofficial.electromagic.client.helper.TooltipHelper;
import com.puffofficial.electromagic.item.tool.electric.ElectricSawItem;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.*;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.transfer.energy.EnergyHandler;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class ElementalElectricSawItem extends ElectricSawItem implements IChanneledItem {
    private static final int USE_DURATION_TICKS = 72000;
    private static final double MAGNET_RANGE = 10.0;

    public ElementalElectricSawItem(ToolMaterial material, Item.Properties properties) {
        super(material, properties);
    }

    @Override
    public @NotNull ItemUseAnimation getUseAnimation(@NotNull ItemStack stack) {
        return ItemUseAnimation.BOW;
    }

    @Override
    public int getUseDuration(@NotNull ItemStack stack, @NotNull LivingEntity user) {
        return USE_DURATION_TICKS;
    }

    @Override
    public @NotNull InteractionResult use(@NotNull Level level, Player player, @NotNull InteractionHand hand) {
        player.startUsingItem(hand);
        return InteractionResult.CONSUME;
    }

    @Override
    public void onUseTick(
            @NotNull Level level,
            @NotNull LivingEntity user,
            @NotNull ItemStack stack,
            int remainingUseDuration) {
        EnergyHandler capabilityStack = EMEnergy.item(stack);
        if (capabilityStack == null) {
            return;
        }

        if (capabilityStack.getAmountAsInt() > EMValues.ENERGY_PEL_TICK_PULL) {
            EMEnergy.extract(capabilityStack, EMValues.ENERGY_PEL_TICK_PULL);

            Vec3 anchor = new Vec3(user.getX(), user.getY() - user.getBbHeight() / 2.0, user.getZ());
            for (ItemEntity item : level.getEntitiesOfClass(
                    ItemEntity.class, user.getBoundingBox().inflate(MAGNET_RANGE), ItemEntity::isAlive)) {
                Vec3 position = item.position();
                if (position.distanceToSqr(anchor) == 0.0) {
                    continue;
                }
                item.setDeltaMovement(ItemMagnet.pull(item.getDeltaMovement(), position, anchor));
                if (level.isClientSide()) {
                    double jitterX = level.getRandom().triangle(0.0, 0.2);
                    double jitterY = level.getRandom().triangle(0.0, 0.2);
                    double jitterZ = level.getRandom().triangle(0.0, 0.2);
                    ClientEffects.followingBubble(
                            level, position.x + jitterX, position.y + item.getBbHeight() + jitterY, position.z + jitterZ);
                }
            }
        }
    }

    @Override
    public void appendHoverText(
            @NotNull ItemStack stack,
            @NotNull Item.TooltipContext context,
            @NotNull TooltipDisplay display,
            @NotNull Consumer<Component> tooltipComponents,
            @NotNull TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, display, tooltipComponents, tooltipFlag);
        TooltipHelper.energyPerSpecialOperationTick(tooltipComponents, EMValues.ENERGY_PEL_TICK_PULL);
    }
}
