package com.verdantartifice.primalmagick.client.renderers.itemstack;

import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.client.renderers.entity.model.AbstractSpellPylonModel;
import com.verdantartifice.primalmagick.client.renderers.entity.model.EnchantedSpellPylonModel;
import com.verdantartifice.primalmagick.client.renderers.models.ModelLayersPM;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.resources.model.sprite.SpriteId;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public class EnchantedSpellPylonSpecialRenderer extends AbstractSpellPylonSpecialRenderer {
    public static final Identifier TEXTURE = ResourceUtils.loc("textures/entity/spell_pylon/enchanted.png");
    public static final SpriteId SPRITE = Sheets.BLOCK_ENTITIES_MAPPER.apply(ResourceUtils.loc("spell_pylon/enchanted"));

    public EnchantedSpellPylonSpecialRenderer(AbstractSpellPylonModel model) {
        super(model);
    }

    @Override
    protected @NotNull Identifier getTexture() {
        return TEXTURE;
    }

    public record Unbaked() implements NoDataSpecialModelRenderer.Unbaked {
        public static final EnchantedSpellPylonSpecialRenderer.Unbaked INSTANCE = new EnchantedSpellPylonSpecialRenderer.Unbaked();
        public static final MapCodec<EnchantedSpellPylonSpecialRenderer.Unbaked> MAP_CODEC = MapCodec.unit(INSTANCE);

        @Override
        public EnchantedSpellPylonSpecialRenderer bake(@NotNull BakingContext bakingContext) {
            return new EnchantedSpellPylonSpecialRenderer(new EnchantedSpellPylonModel(bakingContext.entityModelSet().bakeLayer(ModelLayersPM.ENCHANTED_SPELL_PYLON)));
        }

        @Override
        @NotNull
        public MapCodec<EnchantedSpellPylonSpecialRenderer.Unbaked> type() {
            return MAP_CODEC;
        }
    }
}
