package com.verdantartifice.primalmagick.client.renderers.itemstack;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Transformation;
import com.verdantartifice.primalmagick.client.renderers.entity.model.AbstractSpellPylonModel;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;
import org.joml.Vector3f;
import org.joml.Vector3fc;

import java.util.function.Consumer;

/**
 * Custom item stack renderer for a spell pylon.
 *
 * @author Daedalus4096
 */
public abstract class AbstractSpellPylonSpecialRenderer implements NoDataSpecialModelRenderer {
    public static final Transformation DEFAULT_TRANSFORMATION = new Transformation(
            new Vector3f(0.1F, 0.3F, 0.0F),
            null,
            new Vector3f(0.7F, -0.7F, -0.7F),
            null);

    protected final AbstractSpellPylonModel model;

    protected AbstractSpellPylonSpecialRenderer(AbstractSpellPylonModel model) {
        this.model = model;
    }

    @NotNull
    protected abstract Identifier getTexture();

    @Override
    public void submit(@NotNull PoseStack poseStack, @NotNull SubmitNodeCollector submitNodeCollector, int lightCoords, int overlayCoords, boolean hasFoil, int outlineColor) {
        submitNodeCollector.submitModelPart(
                this.model.root(),
                poseStack,
                this.model.renderType(this.getTexture()),
                lightCoords,
                overlayCoords,
                null,
                false,
                hasFoil,
                -1,
                null,
                outlineColor
        );
    }

    @Override
    public void getExtents(@NotNull Consumer<Vector3fc> consumer) {
        PoseStack poseStack = new PoseStack();
        this.model.root().getExtentsForGui(poseStack, consumer);
    }
}
