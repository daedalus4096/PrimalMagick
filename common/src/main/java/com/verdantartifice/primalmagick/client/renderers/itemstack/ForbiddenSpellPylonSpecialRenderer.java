package com.verdantartifice.primalmagick.client.renderers.itemstack;

import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.client.renderers.entity.model.AbstractSpellPylonModel;
import com.verdantartifice.primalmagick.client.renderers.entity.model.ForbiddenSpellPylonModel;
import com.verdantartifice.primalmagick.client.renderers.models.ModelLayersPM;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class ForbiddenSpellPylonSpecialRenderer extends AbstractSpellPylonSpecialRenderer {
    public static final Identifier TEXTURE = ResourceUtils.loc("textures/entity/spell_pylon/forbidden.png");
    public static final SpriteId SPRITE = Sheets.BLOCK_ENTITIES_MAPPER.apply(ResourceUtils.loc("spell_pylon/forbidden"));

    public ForbiddenSpellPylonSpecialRenderer(AbstractSpellPylonModel model) {
        super(model);
    }

    @Override
    protected @NotNull Identifier getTexture() {
        return TEXTURE;
    }

    public record Unbaked() implements NoDataSpecialModelRenderer.Unbaked {
        public static final ForbiddenSpellPylonSpecialRenderer.Unbaked INSTANCE = new ForbiddenSpellPylonSpecialRenderer.Unbaked();
        public static final MapCodec<ForbiddenSpellPylonSpecialRenderer.Unbaked> MAP_CODEC = MapCodec.unit(INSTANCE);

        @Override
        public ForbiddenSpellPylonSpecialRenderer bake(@NotNull BakingContext bakingContext) {
            return new ForbiddenSpellPylonSpecialRenderer(new ForbiddenSpellPylonModel(bakingContext.entityModelSet().bakeLayer(ModelLayersPM.FORBIDDEN_SPELL_PYLON)));
        }

        @Override
        @NotNull
        public MapCodec<ForbiddenSpellPylonSpecialRenderer.Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
