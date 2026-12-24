package com.verdantartifice.primalmagick.client.renderers.entity.state;

import net.minecraft.client.renderer.entity.state.EntityRenderState;
import net.minecraft.core.Direction;

public class WhiteboardRenderState extends EntityRenderState {
    public Direction direction = Direction.NORTH;
    public int[] lightCoordsPerBlock = new int[0];
    public boolean isBlank = true;
    public boolean hasUnlearned = false;
    public boolean showTooltip = false;
    public int boardEntryCount;
    public int unlearnedCount;
    public int contributableCount;
    public float partialTicks;
}
