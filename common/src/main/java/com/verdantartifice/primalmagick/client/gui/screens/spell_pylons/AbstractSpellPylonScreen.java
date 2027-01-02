package com.verdantartifice.primalmagick.client.gui.screens.spell_pylons;

import com.verdantartifice.primalmagick.client.gui.screens.AbstractContainerScreenPM;
import com.verdantartifice.primalmagick.common.menus.AbstractSpellPylonMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.NotNull;

public abstract class AbstractSpellPylonScreen<T extends AbstractSpellPylonMenu> extends AbstractContainerScreenPM<T> {
    // TODO Remove when pylon inventory is implemented and named
    protected static final Component PYLON_INV_TITLE = Component.literal("Pylon Inventory");

    protected final Component pylonInventoryTitle;
    protected int pylonInventoryLabelX;
    protected int pylonInventoryLabelY;

    public AbstractSpellPylonScreen(T menu, Inventory inv, Component title, int width, int height) {
        super(menu, inv, title, width, height);
        this.pylonInventoryTitle = PYLON_INV_TITLE;
        this.pylonInventoryLabelX = 8;
        this.pylonInventoryLabelY = this.imageHeight - 125;
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public void extractContents(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractContents(graphics, mouseX, mouseY, a);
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
