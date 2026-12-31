package com.verdantartifice.primalmagick.client.renderers.entity.state;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import net.minecraft.world.entity.AnimationState;

public class SpellPylonRenderState extends LivingEntityRenderState {
    public float ageSalt;
    public double[] rodYOffsets = new double[0];

    public final AnimationState surgeAnimationState = new AnimationState();

    public float getSaltedAgeInTicks() {
        return this.ageInTicks + this.ageSalt;
    }
}
