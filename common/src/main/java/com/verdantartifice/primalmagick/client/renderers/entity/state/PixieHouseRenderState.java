package com.verdantartifice.primalmagick.client.renderers.entity.state;

import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;
import org.jetbrains.annotations.Nullable;

public class PixieHouseRenderState extends LivingEntityRenderState {
    public float wiggle;
    @Nullable
    public PixieRenderState occupantState;
}
