package com.verdantartifice.primalmagick.client.renderers.itemstack;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.wands.Appearance;
import com.verdantartifice.primalmagick.common.wands.ModularWandDataComponent;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3fc;

import java.util.function.Consumer;

/**
 * Custom item stack renderer for a modular wand or staff. Renders the wand's core, cap, and gem
 * component models, as determined by the item stack's appearance data.
 *
 * @see com.verdantartifice.primalmagick.common.items.wands.ModularWandItem
 * @see com.verdantartifice.primalmagick.common.items.wands.ModularStaffItem
 */
public class ModularWandSpecialRenderer implements SpecialModelRenderer<Appearance> {
    @Override
    public void submit(
            @Nullable Appearance appearance,
            @NotNull PoseStack poseStack,
            @NotNull SubmitNodeCollector submitNodeCollector,
            int lightCoords,
            int overlayCoords,
            boolean hasFoil,
            int outlineColor) {
        if (appearance != null) {
            // Render each wand component
            SubModelRenderHelper.submitItemModel(appearance.core(), ItemStack.EMPTY, poseStack, submitNodeCollector, lightCoords, overlayCoords, hasFoil, outlineColor);
            SubModelRenderHelper.submitItemModel(appearance.cap(), ItemStack.EMPTY, poseStack, submitNodeCollector, lightCoords, overlayCoords, hasFoil, outlineColor);
            SubModelRenderHelper.submitItemModel(appearance.gem(), ItemStack.EMPTY, poseStack, submitNodeCollector, lightCoords, overlayCoords, hasFoil, outlineColor);
        } else {
            SubModelRenderHelper.submitItemModel(MissingTextureAtlasSprite.getLocation(), ItemStack.EMPTY, poseStack, submitNodeCollector, lightCoords, overlayCoords, hasFoil, outlineColor);
        }
    }

    @Override
    public void getExtents(@NotNull Consumer<Vector3fc> consumer) {
        SubModelRenderHelper.unitCubeExtents(consumer);
    }

    @Override
    public @Nullable Appearance extractArgument(@NotNull ItemStack itemStack) {
        if (itemStack.has(DataComponentsPM.MODULAR_WAND.get())) {
            return itemStack.getOrDefault(DataComponentsPM.MODULAR_WAND.get(), ModularWandDataComponent.BASIC).appearance();
        } else {
            return null;
        }
    }

    public record Unbaked() implements SpecialModelRenderer.Unbaked<Appearance> {
        public static final ModularWandSpecialRenderer.Unbaked INSTANCE = new ModularWandSpecialRenderer.Unbaked();
        public static final MapCodec<ModularWandSpecialRenderer.Unbaked> MAP_CODEC = MapCodec.unit(INSTANCE);

        @Override
        public ModularWandSpecialRenderer bake(@NotNull BakingContext bakingContext) {
            return new ModularWandSpecialRenderer();
        }

        @Override
        @NotNull
        public MapCodec<ModularWandSpecialRenderer.Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
