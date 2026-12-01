package com.verdantartifice.primalmagick.client.books;

import net.minecraft.client.gui.ActiveTextCollector;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.TextAlignment;
import net.minecraft.client.renderer.state.gui.GuiTextRenderState;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.util.ARGB;
import net.minecraft.util.FormattedCharSequence;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public class BookTextCollector implements ActiveTextCollector, Consumer<Style> {
    private final Font font;
    private final GuiGraphicsExtractor.HoveredTextEffects hoveredTextEffects;

    private ActiveTextCollector.Parameters defaultParameters;
    private GuiGraphicsExtractor guiGraphicsExtractor;
    private int mouseX;
    private int mouseY;

    public BookTextCollector(Font font, GuiGraphicsExtractor.HoveredTextEffects hoveredTextEffects) {
        this.font = font;
        this.hoveredTextEffects = hoveredTextEffects;
    }

    public void setGraphicsExtractor(GuiGraphicsExtractor guiGraphicsExtractor) {
        this.guiGraphicsExtractor = guiGraphicsExtractor;
    }

    public void setMousePosition(int x, int y) {
        this.mouseX = x;
        this.mouseY = y;
    }

    @Override
    public Parameters defaultParameters() {
        return this.defaultParameters;
    }

    @Override
    public void defaultParameters(@NotNull Parameters parameters) {
        this.defaultParameters = parameters;
    }

    @Override
    public void accept(Style style) {
        if (this.guiGraphicsExtractor != null) {
            if (this.hoveredTextEffects.allowTooltip && style.getHoverEvent() != null) {
                this.guiGraphicsExtractor.hoveredTextStyle = style;
            }
            if (this.hoveredTextEffects.allowCursorChanges && style.getClickEvent() != null) {
                this.guiGraphicsExtractor.clickableTextStyle = style;
            }
        }
    }

    @Override
    public void accept(@NotNull TextAlignment alignment, int anchorX, int y, @NotNull ActiveTextCollector.Parameters parameters, @NotNull FormattedCharSequence text) {
        boolean needsFullStyleScan = this.hoveredTextEffects.allowCursorChanges || this.hoveredTextEffects.allowTooltip;
        int leftX = alignment.calculateLeft(anchorX, this.font, text);
        GuiTextRenderState renderState = new GuiTextRenderState(this.font, text, parameters.pose(), leftX, y, ARGB.black(parameters.opacity()), 0, false, needsFullStyleScan, parameters.scissor());
        if (this.guiGraphicsExtractor != null && ARGB.as8BitChannel(parameters.opacity()) != 0) {
            this.guiGraphicsExtractor.guiRenderState.addText(renderState);
        }
        if (needsFullStyleScan) {
            ActiveTextCollector.findElementUnderCursor(renderState, (float)this.mouseX, (float)this.mouseY, this);
        }
    }

    @Override
    public void acceptScrolling(@NotNull Component message, int centerX, int left, int right, int top, int bottom, @NotNull ActiveTextCollector.Parameters parameters) {
        int lineWidth = this.font.width(message);
        int lineHeight = 9;
        this.defaultScrollingHelper(message, centerX, left, right, top, bottom, lineWidth, lineHeight, parameters);
    }
}
