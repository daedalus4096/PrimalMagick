package com.verdantartifice.primalmagick.client.renderers.entity.layers;

import com.verdantartifice.primalmagick.client.renderers.entity.model.InnerDemonModel;
import com.verdantartifice.primalmagick.client.renderers.entity.state.InnerDemonRenderState;
import com.verdantartifice.primalmagick.client.renderers.models.ModelLayersPM;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.entity.RenderLayerParent;
import net.minecraft.client.renderer.entity.layers.EnergySwirlLayer;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.PlayerModelType;
import org.jetbrains.annotations.NotNull;

/**
 * Layer renderer for the energy field surrounding an inner demon.
 * 
 * @author Daedalus4096
 */
public class InnerDemonArmorLayer extends EnergySwirlLayer<InnerDemonRenderState, InnerDemonModel> {
    protected static final Identifier TEXTURE = ResourceUtils.loc("textures/entity/inner_demon/inner_demon_armor.png");
    protected final InnerDemonModel model;
    protected final PlayerModelType modelType;

    public InnerDemonArmorLayer(RenderLayerParent<InnerDemonRenderState, InnerDemonModel> renderer, EntityModelSet modelSet, PlayerModelType modelType) {
        super(renderer);
        this.modelType = modelType;
        this.model = new InnerDemonModel(modelSet.bakeLayer(modelType == PlayerModelType.SLIM ? ModelLayersPM.INNER_DEMON_SLIM : ModelLayersPM.INNER_DEMON_WIDE));
    }

    @Override
    protected boolean isPowered(@NotNull InnerDemonRenderState state) {
        return state.skin.model() == this.modelType;
    }

    @Override
    protected float xOffset(float p_225634_1_) {
        return p_225634_1_ * 0.01F;
    }

    @Override
    @NotNull
    protected Identifier getTextureLocation() {
        return TEXTURE;
    }

    @Override
    @NotNull
    protected InnerDemonModel model() {
        return this.model;
    }
}
