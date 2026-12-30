package com.verdantartifice.primalmagick.client.renderers.entity;

import com.verdantartifice.primalmagick.client.renderers.entity.model.EnchantedSpellPylonModel;
import com.verdantartifice.primalmagick.client.renderers.entity.state.SpellPylonRenderState;
import com.verdantartifice.primalmagick.client.renderers.models.ModelLayersPM;
import com.verdantartifice.primalmagick.common.entities.spell_pylons.EnchantedSpellPylonEntity;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class EnchantedSpellPylonRenderer extends AbstractSpellPylonRenderer<EnchantedSpellPylonEntity, EnchantedSpellPylonModel> {
    public static final Identifier DEFAULT_SKIN_LOCATION = ResourceUtils.loc("textures/entity/spell_pylon/enchanted.png");

    public EnchantedSpellPylonRenderer(EntityRendererProvider.Context context) {
        super(context, new EnchantedSpellPylonModel(context.bakeLayer(ModelLayersPM.ENCHANTED_SPELL_PYLON)));
    }

    @Override
    @NotNull
    public Identifier getTextureLocation(@NotNull SpellPylonRenderState spellPylonRenderState) {
        return DEFAULT_SKIN_LOCATION;
    }
}
