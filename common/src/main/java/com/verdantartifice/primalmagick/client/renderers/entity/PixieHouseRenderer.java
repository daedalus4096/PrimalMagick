package com.verdantartifice.primalmagick.client.renderers.entity;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.verdantartifice.primalmagick.client.renderers.entity.layers.PixieHouseOccupantLayer;
import com.verdantartifice.primalmagick.client.renderers.entity.model.PixieHouseModel;
import com.verdantartifice.primalmagick.client.renderers.entity.state.PixieHouseRenderState;
import com.verdantartifice.primalmagick.client.renderers.entity.state.PixieRenderState;
import com.verdantartifice.primalmagick.client.renderers.models.ModelLayersPM;
import com.verdantartifice.primalmagick.common.entities.misc.PixieHouseEntity;
import com.verdantartifice.primalmagick.common.entities.pixies.IPixie;
import com.verdantartifice.primalmagick.common.entities.pixies.PixieRank;
import com.verdantartifice.primalmagick.common.items.misc.DrainedPixieItem;
import com.verdantartifice.primalmagick.common.items.misc.IPixieItem;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.entity.LivingEntityRenderer;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;

public class PixieHouseRenderer extends LivingEntityRenderer<PixieHouseEntity, PixieHouseRenderState, PixieHouseModel> {
    public static final Identifier DEFAULT_SKIN_LOCATION = ResourceUtils.loc("textures/entity/pixie_house.png");
    private static final float FLAT_WING_AGE = (float)(Math.PI / 2.6F);

    public PixieHouseRenderer(EntityRendererProvider.Context pContext) {
        super(pContext, new PixieHouseModel(pContext.bakeLayer(ModelLayersPM.PIXIE_HOUSE)), 0.0F);
        this.addLayer(new PixieHouseOccupantLayer(this, pContext));
    }

    @Override
    @NotNull
    public Identifier getTextureLocation(@NotNull PixieHouseRenderState renderState) {
        return DEFAULT_SKIN_LOCATION;
    }

    @Override
    protected void setupRotations(@NotNull PixieHouseRenderState pRenderState, @NotNull PoseStack pPoseStack, float pBodyRot, float pScale) {
        super.setupRotations(pRenderState, pPoseStack, pBodyRot, pScale);
        if (pRenderState.wiggle < PixieHouseEntity.WOBBLE_TIME) {
            pPoseStack.mulPose(Axis.YP.rotationDegrees(Mth.sin(pRenderState.wiggle / 1.5F * (float)Math.PI) * 3.0F));
        }
    }

    @Override
    protected boolean shouldShowName(PixieHouseEntity pEntity, double pDistanceToCameraSq) {
        double f = pEntity.isCrouching() ? 32.0D : 64.0D;
        return !(pDistanceToCameraSq >= (f * f)) && pEntity.isCustomNameVisible();
    }

    @Override
    @NotNull
    public PixieHouseRenderState createRenderState() {
        return new PixieHouseRenderState();
    }

    @Override
    public void extractRenderState(@NotNull PixieHouseEntity pEntity, @NotNull PixieHouseRenderState pRenderState, float pPartialTicks) {
        super.extractRenderState(pEntity, pRenderState, pPartialTicks);
        pRenderState.wiggle = (float)(pEntity.level().getGameTime() - pEntity.lastHit) + pPartialTicks;

        ItemStack pixieStack = pEntity.getHousedPixie();
        if (!pixieStack.isEmpty() && pEntity.getDeployedPixieReference().isEmpty()) {
            PixieRenderState occupantState = new PixieRenderState();
            Item pixieStackItem = pixieStack.getItem();
            if (pixieStackItem instanceof DrainedPixieItem drainedItem) {
                occupantState.drained = true;
                occupantState.rank = drainedItem.getPixieRank();
                occupantState.dustColor = drainedItem.getPixieSource().getColor();
                occupantState.ageInTicks = FLAT_WING_AGE;   // Keep wings flat if drained
            } else if (pixieStackItem instanceof IPixieItem pixieItem) {
                occupantState.drained = false;
                occupantState.rank = pixieItem.getPixieRank();
                occupantState.dustColor = pixieItem.getPixieSource().getColor();
                occupantState.ageInTicks = pRenderState.ageInTicks; // Flap wings if healthy
                occupantState.walkAnimationSpeed = 1F;  // Tilt body forward if healthy
            } else {
                occupantState.drained = true;
                occupantState.rank = PixieRank.BASIC;
                occupantState.dustColor = ARGB.transparent(Sources.EARTH.getColor());
            }
            RandomSource random = pEntity.getRandom();
            occupantState.dustSourceX = random.nextGaussian() * 0.125D;
            occupantState.dustSourceZ = random.nextGaussian() * 0.125D;
            pRenderState.occupantState = occupantState;
        }
    }
}
