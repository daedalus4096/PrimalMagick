package com.verdantartifice.primalmagick.client.gui.screens.spell_pylons;

import com.verdantartifice.primalmagick.client.gui.screens.AbstractContainerScreenPM;
import com.verdantartifice.primalmagick.common.menus.AbstractSpellPylonMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import org.jspecify.annotations.NonNull;

public abstract class AbstractSpellPylonScreen<T extends AbstractSpellPylonMenu> extends AbstractContainerScreenPM<T> {
    public AbstractSpellPylonScreen(T menu, Inventory inv, Component title, int width, int height) {
        super(menu, inv, title, width, height);
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    public void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        super.extractContents(graphics, mouseX, mouseY, a);
    }

    @Override
    protected void extractTooltip(@NonNull GuiGraphicsExtractor pGuiGraphics, int pX, int pY) {
        super.extractTooltip(pGuiGraphics, pX, pY);
    }

    protected abstract Identifier getBackgroundTexture();

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float a) {
        // Render background texture
        graphics.blit(RenderPipelines.GUI_TEXTURED, this.getBackgroundTexture(), this.leftPos, this.topPos, 0, 0, this.imageWidth, this.imageHeight, 256, 256);
    }
}
