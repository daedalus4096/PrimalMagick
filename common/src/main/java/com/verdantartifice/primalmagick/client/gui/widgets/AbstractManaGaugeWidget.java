package com.verdantartifice.primalmagick.client.gui.widgets;

import com.verdantartifice.primalmagick.client.util.GuiUtils;
import com.verdantartifice.primalmagick.common.sources.Source;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.AbstractWidget;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import org.jetbrains.annotations.NotNull;

import java.text.DecimalFormat;
import java.util.Collections;

/**
 * Base class for display widgets which show a gauge of a mana pool.
 *
 * @author Daedalus4096
 */
public abstract class AbstractManaGaugeWidget extends AbstractWidget {
    protected static final DecimalFormat MANA_FORMATTER = new DecimalFormat("#######.##");

    protected final Source source;
    protected int maxAmount;
    protected int curAmount;

    protected AbstractManaGaugeWidget(int xPos, int yPos, int width, int height, Source source, int curAmount, int maxAmount) {
        super(xPos, yPos, width, height, Component.empty());
        this.source = source;
        this.curAmount = curAmount;
        this.maxAmount = maxAmount;
    }

    public void setPosition(int newX, int newY) {
        this.setX(newX);
        this.setY(newY);
    }

    public void setCurrentMana(int amount) {
        this.curAmount = amount;
    }

    public void setMaxMana(int amount) {
        this.maxAmount = amount;
    }

    @Override
    public boolean mouseClicked(@NotNull MouseButtonEvent event, boolean doubleClick) {
        // Disable click behavior
        return false;
    }

    protected abstract void extractGaugeBackground(@NotNull GuiGraphicsExtractor pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick);
    protected abstract void extractGaugeContents(@NotNull GuiGraphicsExtractor pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick);
    protected abstract void extractGaugeForeground(@NotNull GuiGraphicsExtractor pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick);

    @Override
    public void extractWidgetRenderState(@NotNull GuiGraphicsExtractor pGuiGraphics, int pMouseX, int pMouseY, float pPartialTick) {
        pGuiGraphics.pose().pushMatrix();
        pGuiGraphics.pose().translate(this.getX(), this.getY());

        // Render gauge background texture
        this.extractGaugeBackground(pGuiGraphics, pMouseX, pMouseY, pPartialTick);

        // Render colored gauge
        this.extractGaugeContents(pGuiGraphics, pMouseX, pMouseY, pPartialTick);

        // Render gauge foreground texture
        this.extractGaugeForeground(pGuiGraphics, pMouseX, pMouseY, pPartialTick);

        pGuiGraphics.pose().popMatrix();

        if (this.isHoveredOrFocused()) {
            Component sourceText = this.source.getNameText();
            Component labelText = Component.translatable("tooltip.primalmagick.source.mana_gauge", sourceText, this.getManaText(), this.getMaxManaText());
            GuiUtils.renderCustomTooltip(pGuiGraphics, Collections.singletonList(labelText), this.getX(), this.getY());
        }
    }

    protected abstract int getGaugeContentsWidth();

    protected int getScaledMana() {
        if (this.maxAmount == -1) {
            return this.getGaugeContentsWidth();
        } else if (this.maxAmount != 0 && this.curAmount != 0) {
            return (this.curAmount * this.getGaugeContentsWidth() / this.maxAmount);
        } else {
            return 0;
        }
    }

    protected MutableComponent getManaText() {
        if (this.maxAmount == -1) {
            // If the given source has infinite mana, show the infinity symbol
            return Component.literal(Character.toString('\u221E'));
        } else {
            // Otherwise show the current whole mana value for that source
            return Component.literal(MANA_FORMATTER.format(this.curAmount / 100.0D));
        }
    }

    public MutableComponent getMaxManaText() {
        if (this.maxAmount == -1) {
            // If the given source has infinite mana, show the infinity symbol
            return Component.literal(Character.toString('\u221E'));
        } else {
            // Otherwise show the max whole mana value for that source
            return Component.literal(MANA_FORMATTER.format(this.maxAmount / 100.0D));
        }
    }

    @Override
    public void updateWidgetNarration(@NotNull NarrationElementOutput output) {
    }
}
