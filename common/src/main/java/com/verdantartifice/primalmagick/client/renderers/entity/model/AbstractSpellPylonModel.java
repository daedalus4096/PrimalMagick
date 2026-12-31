package com.verdantartifice.primalmagick.client.renderers.entity.model;

import com.verdantartifice.primalmagick.client.renderers.entity.animations.SpellPylonAnimations;
import com.verdantartifice.primalmagick.client.renderers.entity.state.SpellPylonRenderState;
import net.minecraft.client.animation.KeyframeAnimation;
import net.minecraft.client.model.EntityModel;
import net.minecraft.client.model.geom.ModelPart;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;
import org.joml.Math;
import org.joml.Vector3f;

public class AbstractSpellPylonModel extends EntityModel<SpellPylonRenderState> {
    // Made with Blockbench 5.2.4
    // Exported for Minecraft version 1.17 or later with Mojang mappings
    private final ModelPart core;
    private final ModelPart rods;
    private final ModelPart rod1;
    private final ModelPart rod1offset;
    private final ModelPart rod2;
    private final ModelPart rod2offset;
    private final ModelPart rod3;
    private final ModelPart rod3offset;
    private final ModelPart base;
    private final ModelPart spike1;
    private final ModelPart spike2;
    private final ModelPart spike3;
    private final ModelPart spike4;

    private final ModelPart[] rodParts;

    private final KeyframeAnimation surge;

    public AbstractSpellPylonModel(ModelPart root) {
        super(root);

        this.core = root.getChild("core");
        this.rods = root.getChild("rods");
        this.rod1 = this.rods.getChild("rod1");
        this.rod1offset = this.rod1.getChild("rod1offset");
        this.rod2 = this.rods.getChild("rod2");
        this.rod2offset = this.rod2.getChild("rod2offset");
        this.rod3 = this.rods.getChild("rod3");
        this.rod3offset = this.rod3.getChild("rod3offset");
        this.base = root.getChild("base");
        this.spike1 = this.base.getChild("spike1");
        this.spike2 = this.base.getChild("spike2");
        this.spike3 = this.base.getChild("spike3");
        this.spike4 = this.base.getChild("spike4");

        this.rodParts = new ModelPart[] { this.rod1, this.rod2, this.rod3 };

        this.surge = SpellPylonAnimations.SURGE.bake(root);
    }

    @Override
    public void setupAnim(@NotNull SpellPylonRenderState state) {
        super.setupAnim(state);
        this.core.offsetPos(new Vector3f(0F, 2F * Mth.sin(state.getSaltedAgeInTicks() * Math.PI / 2F / 20F), 0F));
        this.core.yRot = (float)(-state.getSaltedAgeInTicks() / 20D * Math.PI * 2D / 3D);
        this.rods.yRot = (float)(state.getSaltedAgeInTicks() / 20D * Math.PI * 2D / 3D);
        for (int index = 0; index < Math.min(state.rodYOffsets.length, this.rodParts.length); index++) {
            this.rodParts[index].offsetPos(new Vector3f(0F, (float)state.rodYOffsets[index], 0F));
        }
        this.surge.apply(state.surgeAnimationState, state.ageInTicks);
    }
}
