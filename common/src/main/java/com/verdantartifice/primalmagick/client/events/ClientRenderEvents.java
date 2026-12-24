package com.verdantartifice.primalmagick.client.events;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.datafixers.util.Either;
import com.verdantartifice.primalmagick.client.config.KeyBindings;
import com.verdantartifice.primalmagick.client.util.GuiUtils;
import com.verdantartifice.primalmagick.common.affinities.AffinityManager;
import com.verdantartifice.primalmagick.common.affinities.AffinityTooltipComponent;
import com.verdantartifice.primalmagick.common.entities.EntityTypesPM;
import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.research.ResearchManager;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.LevelRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.EntityHitResult;

import java.util.List;

/**
 * Respond to client-only rendering events.
 *
 * @author Daedalus4096
 */
public class ClientRenderEvents {
    public static void onRenderTooltipGatherComponents(ItemStack stack, List<Either<FormattedText, TooltipComponent>> elements) {
        Minecraft mc = Minecraft.getInstance();
        Screen gui = mc.screen;

        // Assemble the tooltip components for showing primal affinities on an item stack
        if (mc.level != null && gui instanceof AbstractContainerScreen && (Services.INPUT.isKeyDown(KeyBindings.VIEW_AFFINITY_KEY) != Services.CONFIG.showAffinities()) && !mc.mouseHandler.isMouseGrabbed() && stack != null && !stack.isEmpty()) {
            AffinityManager.getInstance().getAffinityValues(stack, mc.level).ifPresentOrElse(sources -> {
                if (sources.isEmpty()) {
                    elements.add(Either.left(Component.translatable("tooltip.primalmagick.affinities.none")));
                } else if (!ResearchManager.isScanned(stack, mc.player) && !Services.CONFIG.showUnscannedAffinities()) {
                    elements.add(Either.left(Component.translatable("tooltip.primalmagick.affinities.unknown")));
                } else {
                    elements.add(Either.left(Component.translatable("tooltip.primalmagick.affinities.label")));
                    if (Services.CONFIG.showAffinityIcons()) {
                        elements.add(Either.right(new AffinityTooltipComponent(sources)));
                    } else {
                        sources.getSourcesSorted().forEach(s -> elements.add(Either.left(
                                Component.translatable("tooltip.primalmagick.affinities.text", s.getNameText(), sources.getAmount(s)))));
                    }
                }
            }, () -> {
                // If the optional is empty, that means the asynchronous calculation is still in progress
                elements.add(Either.left(Component.translatable("tooltip.primalmagick.affinities.calculating")));
            });
        }
    }

    public static void onSubmitCustomGeometry(LevelRenderState levelRenderState, SubmitNodeCollector submitNodeCollector, PoseStack poseStack) {
        // If a scanned entity is being looked at with an arcanometer, render a billboard effect with the entity's affinities
        Minecraft mc = Minecraft.getInstance();
        float partialTicks = mc.getDeltaTracker().getGameTimeDeltaPartialTick(true);
        if (mc.hitResult instanceof EntityHitResult target) {
            if (mc.player != null && (mc.player.getMainHandItem().getItem() == ItemsPM.ARCANOMETER.get() || mc.player.getOffhandItem().getItem() == ItemsPM.ARCANOMETER.get())) {
                Entity entity = target.getEntity();
                double interpolatedEntityX = entity.xo + (partialTicks * (entity.getX() - entity.xo));
                double interpolatedEntityY = entity.yo + (partialTicks * (entity.getY() - entity.yo));
                double interpolatedEntityZ = entity.zo + (partialTicks * (entity.getZ() - entity.zo));

                AffinityManager.getInstance().getAffinityValues(entity.getType(), entity.level()).ifPresent(affinities -> {
                    boolean isScanned = ResearchManager.isScanned(EntityReference.of(entity), mc.player);
                    if (isScanned && !affinities.isEmpty()) {
                        GuiUtils.renderSourcesBillboard(poseStack, submitNodeCollector, interpolatedEntityX, interpolatedEntityY + entity.getBbHeight(), interpolatedEntityZ, affinities, partialTicks);
                    }
                });

                if (entity.is(EntityTypesPM.WHITEBOARD.get())) {
                    // FIXME Remove once done iterating
                    GuiUtils.renderTooltipBillboard(poseStack, submitNodeCollector, interpolatedEntityX, interpolatedEntityY, interpolatedEntityZ + 1D, List.of(Component.literal("Line 1"), Component.literal("Line B")), partialTicks);
                }
            }
        }
    }
}
