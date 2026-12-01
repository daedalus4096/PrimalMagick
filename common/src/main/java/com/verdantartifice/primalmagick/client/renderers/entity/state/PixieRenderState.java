package com.verdantartifice.primalmagick.client.renderers.entity.state;

import com.verdantartifice.primalmagick.common.entities.pixies.PixieRank;
import net.minecraft.client.renderer.entity.state.LivingEntityRenderState;

public class PixieRenderState extends LivingEntityRenderState {
    public boolean drained = false;
    public PixieRank rank = PixieRank.BASIC;
    public double dustSourceX;
    public double dustSourceZ;
    public int dustColor;
}
