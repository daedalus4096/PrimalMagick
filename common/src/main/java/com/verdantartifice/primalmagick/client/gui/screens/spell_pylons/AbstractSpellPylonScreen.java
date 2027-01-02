package com.verdantartifice.primalmagick.client.gui.screens.spell_pylons;

import com.verdantartifice.primalmagick.client.gui.screens.AbstractContainerScreenPM;
import com.verdantartifice.primalmagick.client.gui.widgets.ManaGaugeSmallWidget;
import com.verdantartifice.primalmagick.common.menus.AbstractSpellPylonMenu;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.Sources;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.NotNull;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public abstract class AbstractSpellPylonScreen<T extends AbstractSpellPylonMenu> extends AbstractContainerScreenPM<T> {
    // TODO Localize
    protected static final Component PYLON_INV_TITLE = Component.literal("Pylon Inventory");
    protected static final int AVAILABLE_GAUGE_HEIGHT = 71;
    protected static final int GAUGE_START_Y = 36;
    protected static final int GAUGE_HEIGHT = 7;

    protected final Component pylonInventoryTitle;
    protected int pylonInventoryLabelX;
    protected int pylonInventoryLabelY;

    protected final Map<Source, ManaGaugeSmallWidget> manaGauges = new HashMap<>();

    public AbstractSpellPylonScreen(T menu, Inventory inv, Component title, int width, int height) {
        super(menu, inv, title, width, height);
        this.pylonInventoryTitle = PYLON_INV_TITLE;
        this.pylonInventoryLabelX = 8;
        this.pylonInventoryLabelY = this.imageHeight - 125;
    }

    @Override
    protected void init() {
        super.init();
        Minecraft mc = Minecraft.getInstance();
        List<Source> knownSources = Sources.getAllSorted().stream().filter(s -> s.isDiscovered(mc.player)).toList();
        int gapHeight = (AVAILABLE_GAUGE_HEIGHT - (GAUGE_HEIGHT * knownSources.size())) / (knownSources.size() - 1);
        int bonusEdge = AVAILABLE_GAUGE_HEIGHT - (GAUGE_HEIGHT * knownSources.size()) - (gapHeight * (knownSources.size() - 1));
        int yOffset = GAUGE_START_Y + (bonusEdge / 2);
        for (Source source : knownSources) {
            this.manaGauges.put(source, this.addRenderableWidget(new ManaGaugeSmallWidget(this.leftPos + 11, this.topPos + yOffset, source, this.menu.getCurrentMana(source), this.menu.getMaxMana(source))));
            yOffset += (GAUGE_HEIGHT + gapHeight);
        }
    }

    @Override
    public void extractContents(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {
        this.manaGauges.forEach((source, gauge) -> {
            gauge.setCurrentMana(this.menu.getCurrentMana(source));
            gauge.setMaxMana(this.menu.getMaxMana(source));
        });
        super.extractContents(graphics, mouseX, mouseY, partialTicks);
    }

    @Override
    protected void extractLabels(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        super.extractLabels(graphics, mouseX, mouseY);
        graphics.text(this.font, this.pylonInventoryTitle, this.pylonInventoryLabelX, this.pylonInventoryLabelY, -12566464, false);
    }

    @Override
    protected void extractTooltip(@NotNull GuiGraphicsExtractor pGuiGraphics, int pX, int pY) {
        super.extractTooltip(pGuiGraphics, pX, pY);
    }

    protected abstract Identifier getBackgroundTexture();

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        // Render background texture
        graphics.blit(RenderPipelines.GUI_TEXTURED, this.getBackgroundTexture(), this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
    }
}
