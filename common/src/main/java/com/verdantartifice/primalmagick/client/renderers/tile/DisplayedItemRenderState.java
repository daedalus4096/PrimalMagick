package com.verdantartifice.primalmagick.client.renderers.tile;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.verdantartifice.primalmagick.common.items.wands.MundaneWandItem;
import com.verdantartifice.primalmagick.common.wands.IStaff;
import com.verdantartifice.primalmagick.common.wands.IWand;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.item.ItemModelResolver;
import net.minecraft.client.renderer.item.ItemStackRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Render state for an item stack that a block entity displays spinning above or inside itself, such as a wand on a
 * charger or an offering on a pedestal. The item is centered on the origin of the current pose so that it spins in
 * place about the block's axis.
 * <p>
 * Most items are drawn in the GUI display context, as they were before 26.1. Wands and staves are the exception.
 * Their special renderers draw sub-models through {@code SubModelRenderHelper}, which offsets them by a further half
 * block, and their GUI transforms are tuned to hide that offset only when viewed flat. In the fixed (item frame)
 * display context the offset is fully cancelled, so wands are drawn in that context instead, then tilted and scaled
 * to match the diagonal pose and size their GUI transforms gave them before 26.1.
 */
public class DisplayedItemRenderState {
    private final ItemStackRenderState item = new ItemStackRenderState();
    private float wandScale;    // Zero when the displayed item is not a wand

    public void update(@NotNull ItemModelResolver resolver, @NotNull ItemStack stack, @Nullable Level level) {
        ItemStack displayStack = stack.copyWithCount(1);
        this.wandScale = getWandScale(displayStack.getItem());
        ItemDisplayContext context = this.wandScale > 0F ? ItemDisplayContext.FIXED : ItemDisplayContext.GUI;
        resolver.updateForTopItem(this.item, displayStack, context, level, null, 0);
    }

    public boolean isEmpty() {
        return this.item.isEmpty();
    }

    public void submit(@NotNull PoseStack poseStack, @NotNull SubmitNodeCollector submitNodeCollector, int lightCoords) {
        poseStack.pushPose();
        if (this.wandScale > 0F) {
            poseStack.mulPose(Axis.ZP.rotationDegrees(45));
            poseStack.scale(this.wandScale, this.wandScale, this.wandScale);
        }
        this.item.submit(poseStack, submitNodeCollector, lightCoords, OverlayTexture.NO_OVERLAY, 0);
        poseStack.popPose();
    }

    /**
     * Ratio of each wand model's pre-26.1 GUI scale to its current fixed scale.
     */
    private static float getWandScale(@NotNull Item item) {
        if (!(item instanceof IWand)) {
            return 0F;
        } else if (item instanceof MundaneWandItem) {
            return 1.5F;    // GUI scale 1.5, fixed scale 1.0
        } else if (item instanceof IStaff) {
            return 1.5F;    // GUI scale 0.75, fixed scale 0.5
        } else {
            return 1.14F;   // GUI scale 1.14, fixed scale 1.0
        }
    }
}
