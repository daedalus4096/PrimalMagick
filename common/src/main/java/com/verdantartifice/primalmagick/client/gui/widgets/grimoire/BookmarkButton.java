package com.verdantartifice.primalmagick.client.gui.widgets.grimoire;

import com.verdantartifice.primalmagick.client.gui.screens.GrimoireScreen;
import com.verdantartifice.primalmagick.common.research.bookmarks.Bookmark;
import com.verdantartifice.primalmagick.common.sounds.SoundsPM;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.NotNull;

public class BookmarkButton extends Button {
    private static final Identifier TEXTURE = ResourceUtils.loc("grimoire/ribbon_grayscale");
    private static final Component CLICK_TOOLTIP = Component.translatable("tooltip.primalmagick.bookmark.left_click").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
    private static final Component SHIFT_CLICK_TOOLTIP = Component.translatable("tooltip.primalmagick.bookmark.shift_click").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
    private static final Component CTRL_CLICK_TOOLTIP = Component.translatable("tooltip.primalmagick.bookmark.ctrl_click").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);

    protected final GrimoireScreen screen;
    protected final Bookmark bookmark;
    protected final AbstractIndexIcon icon;

    public BookmarkButton(int x, int y, GrimoireScreen screen, Bookmark bookmark) {
        super(x, y, 8, 20, Component.empty(), _ -> {}, Button.DEFAULT_NARRATION);
        this.screen = screen;
        this.bookmark = bookmark;
        this.icon = IndexIconFactory.fromEntryIcon(bookmark.icon(), false);
        this.setTooltip(Tooltip.create(CommonComponents.joinLines(
                this.bookmark.tooltip(),
                CommonComponents.EMPTY,
                CLICK_TOOLTIP,
                SHIFT_CLICK_TOOLTIP,
                CTRL_CLICK_TOOLTIP)));
    }

    public Bookmark getBookmark() {
        return this.bookmark;
    }

    public GrimoireScreen getScreen() {
        return this.screen;
    }

    @Override
    protected void extractContents(@NotNull GuiGraphicsExtractor guiGraphics, int pRenderButton1, int pRenderButton2, float pRenderButton3) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            guiGraphics.pose().pushMatrix();

            // Safely fetch the color to tint the bookmark ribbon
            int index = Mth.clamp(this.bookmark.colorIndex(), 0, DyeColor.VALUES.size() - 1);
            int color = ARGB.opaque(DyeColor.VALUES.get(index).getTextureDiffuseColor());

            // When hovered, scale the button up and down to create a pulsing effect
            float scaleMod = this.isHoveredOrFocused() ? Mth.sin(mc.player.tickCount / 3.0F) * 0.05F + 0.025F : 0.0F;
            int dx = this.width / 2;
            guiGraphics.pose().translate(this.getX() + dx, this.getY());
            guiGraphics.pose().scale(1F + scaleMod, 1F + scaleMod);
            guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, TEXTURE, -dx, 0, this.width, this.height, color);
            this.icon.render(guiGraphics, -dx - 2, 2);

            guiGraphics.pose().popMatrix();
        }
    }

    @Override
    public void playDownSound(@NotNull SoundManager soundManager) {
        soundManager.play(SimpleSoundInstance.forUI(SoundsPM.PAGE.get(), 1.0F, 1.0F));
    }

    @Override
    public void onPress(@NotNull InputWithModifiers input) {
        if (input.hasControlDown()) {
            this.screen.deleteBookmark(this.bookmark);
        } else if (input.hasShiftDown()) {
            this.screen.cycleBookmarkColor(this.bookmark);
        } else {
            this.screen.gotoTopic(this.bookmark.target(), false);
        }
    }
}
