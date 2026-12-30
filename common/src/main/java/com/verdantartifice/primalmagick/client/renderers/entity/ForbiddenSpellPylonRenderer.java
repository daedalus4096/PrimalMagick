package com.verdantartifice.primalmagick.client.renderers.entity;

import com.verdantartifice.primalmagick.client.renderers.entity.model.ForbiddenSpellPylonModel;
import com.verdantartifice.primalmagick.client.renderers.entity.state.SpellPylonRenderState;
import com.verdantartifice.primalmagick.client.renderers.models.ModelLayersPM;
import com.verdantartifice.primalmagick.common.entities.spell_pylons.ForbiddenSpellPylonEntity;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class ForbiddenSpellPylonRenderer extends AbstractSpellPylonRenderer<ForbiddenSpellPylonEntity, ForbiddenSpellPylonModel> {
    public static final Identifier DEFAULT_SKIN_LOCATION = ResourceUtils.loc("textures/entity/spell_pylon/forbidden.png");

    public ForbiddenSpellPylonRenderer(EntityRendererProvider.Context context) {
        super(context, new ForbiddenSpellPylonModel(context.bakeLayer(ModelLayersPM.FORBIDDEN_SPELL_PYLON)));
    }

    @Override
    @NotNull
    public Identifier getTextureLocation(@NotNull SpellPylonRenderState spellPylonRenderState) {
        return DEFAULT_SKIN_LOCATION;
    }
}
