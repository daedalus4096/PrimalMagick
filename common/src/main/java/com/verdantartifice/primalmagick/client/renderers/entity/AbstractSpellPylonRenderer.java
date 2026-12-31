package com.verdantartifice.primalmagick.client.renderers.entity;

import com.verdantartifice.primalmagick.client.renderers.entity.model.AbstractSpellPylonModel;
import com.verdantartifice.primalmagick.client.renderers.entity.state.SpellPylonRenderState;
import com.verdantartifice.primalmagick.common.entities.spell_pylons.AbstractSpellPylonEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractSpellPylonRenderer<T extends AbstractSpellPylonEntity, M extends AbstractSpellPylonModel> extends LivingEntityRenderer<T, SpellPylonRenderState, M> {
    public AbstractSpellPylonRenderer(EntityRendererProvider.Context context, M model) {
        super(context, model, 0F);
    }

    @Override
    @NotNull
    public SpellPylonRenderState createRenderState() {
        return new SpellPylonRenderState();
    }

    @Override
    public void extractRenderState(@NotNull T entity, @NotNull SpellPylonRenderState state, float partialTicks) {
        super.extractRenderState(entity, state, partialTicks);
        state.ageSalt = entity.getAgeSalt();
        state.rodYOffsets = entity.getRodYOffsets(partialTicks);
        state.surgeAnimationState.copyFrom(entity.surgeAnimationState);
    }

    @Override
    protected boolean shouldShowName(T pEntity, double pDistanceToCameraSq) {
        double f = pEntity.isCrouching() ? 32.0D : 64.0D;
        return !(pDistanceToCameraSq >= (f * f)) && pEntity.isCustomNameVisible();
    }
}
