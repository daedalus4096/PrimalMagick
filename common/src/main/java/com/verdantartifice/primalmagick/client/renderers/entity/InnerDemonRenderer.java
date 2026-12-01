package com.verdantartifice.primalmagick.client.renderers.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.verdantartifice.primalmagick.client.renderers.entity.layers.InnerDemonArmorLayer;
import com.verdantartifice.primalmagick.client.renderers.entity.model.InnerDemonModel;
import com.verdantartifice.primalmagick.client.renderers.entity.state.InnerDemonRenderState;
import com.verdantartifice.primalmagick.client.renderers.models.ModelLayersPM;
import com.verdantartifice.primalmagick.common.entities.misc.InnerDemonEntity;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.EnderDragonRenderer;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.HumanoidMobRenderer;
import net.minecraft.client.renderer.state.level.CameraRenderState;
import net.minecraft.client.resources.DefaultPlayerSkin;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import org.jetbrains.annotations.NotNull;

/**
 * Entity renderer for an inner demon.
 * 
 * @author Daedalus4096
 */
public class InnerDemonRenderer extends HumanoidMobRenderer<InnerDemonEntity, InnerDemonRenderState, InnerDemonModel> {
    protected static final float SCALE = 2.0F;

    public InnerDemonRenderer(EntityRendererProvider.Context context) {
        super(context, new InnerDemonModel(context.bakeLayer(ModelLayersPM.INNER_DEMON_WIDE)), new InnerDemonModel(context.bakeLayer(ModelLayersPM.INNER_DEMON_SLIM)), 0.5F * SCALE);

        // Register an armor layer for each type of player model; only the one that matches the player's skin will be shown
        this.addLayer(new InnerDemonArmorLayer(this, context.getModelSet(), PlayerModelType.WIDE));
        this.addLayer(new InnerDemonArmorLayer(this, context.getModelSet(), PlayerModelType.SLIM));
    }

    @Override
    @NotNull
    public InnerDemonRenderState createRenderState() {
        return new InnerDemonRenderState();
    }

    @Override
    public void extractRenderState(@NotNull InnerDemonEntity entity, @NotNull InnerDemonRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        var player = Minecraft.getInstance().player;
        state.skin = player == null ? DefaultPlayerSkin.getDefaultSkin() : player.getSkin();
        state.beamOffsets = entity.getCrystalsInRange().stream()
                .map(crystal -> crystal.getPosition(partialTicks)
                        .add(0.0, SinCrystalRenderer.getDeltaY(crystal.tickCount + partialTicks), 0.0)
                        .subtract(entity.getPosition(partialTicks)))
                .toList();

        // Dirty hacks here. The inner demon needs to support two different mob models: one for wide skins and one
        // for slim. Unfortunately, we can't identify which one is needed from the player data at the time the renderer
        // is constructed and the models are baked. One option would be to bake both and finalize which is used during
        // the first call to submit. However, because this class extends from AgeableMobRenderer, the submit method's
        // super call already overwrites the renderer's model based on whether the mob is a baby. This means that any
        // changes made to this.model during submit would be overwritten immediately. Fortunately, however, inner demons
        // are never babies, so the model selection process can be hijacked for our own ends. For our purposes, then,
        // slim players see a demon with the "baby" model and wide players see a demon with the "adult" model.
        state.isBaby = state.skin.model() == PlayerModelType.SLIM;
    }

    @Override
    @NotNull
    public Identifier getTextureLocation(@NotNull InnerDemonRenderState state) {
        // Use the viewing player's skin texture
        return state.skin.body().texturePath();
    }

    @Override
    protected void scale(@NotNull InnerDemonRenderState state, @NotNull PoseStack poseStack) {
        poseStack.scale(SCALE, SCALE, SCALE);
    }

    @Override
    public void submit(@NotNull InnerDemonRenderState state, @NotNull PoseStack poseStack,
                       @NotNull SubmitNodeCollector submitNodeCollector, @NotNull CameraRenderState camera) {
        super.submit(state, poseStack, submitNodeCollector, camera);

        // Render beams for each in-range sin crystal
        state.beamOffsets.forEach(beamOffset -> EnderDragonRenderer.submitCrystalBeams(
                (float)beamOffset.x(),
                (float)beamOffset.y(),
                (float)beamOffset.z(),
                state.ageInTicks,
                poseStack,
                submitNodeCollector,
                state.lightCoords));
    }
}
