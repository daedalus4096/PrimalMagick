package com.verdantartifice.primalmagick.client.gui.widgets;

import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import org.jetbrains.annotations.NotNull;

/**
 * Class for a large, vertical mana gauge widget.
 * 
 * @author Daedalus4096
 */
public class ManaGaugeWidget extends AbstractManaGaugeWidget {
    protected static final Identifier TEXTURE = ResourceUtils.loc("textures/gui/mana_gauge.png");

    public ManaGaugeWidget(int xPos, int yPos, Source source, int curAmount, int maxAmount) {
        super(xPos, yPos, 12, 52, source, curAmount, maxAmount);
    }

    @Override
    protected void extractGaugeBackground(@NotNull GuiGraphicsExtractor pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        pGuiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, 0, 0, 12, 0, this.width, this.height, 256, 256, -1);
    }

    @Override
    protected void extractGaugeContents(@NotNull GuiGraphicsExtractor pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        int mana = this.getScaledMana();
        pGuiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, 1, 51 - mana, 1, 1, 10, mana, 256, 256, ARGB.opaque(this.source.getColor()));
    }

    @Override
    protected void extractGaugeForeground(@NotNull GuiGraphicsExtractor pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        pGuiGraphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, 0, 0, 24, 0, this.width, this.height, 256, 256, -1);
    }

    @Override
    protected int getGaugeContentsWidth() {
        return 50;
    }
}
