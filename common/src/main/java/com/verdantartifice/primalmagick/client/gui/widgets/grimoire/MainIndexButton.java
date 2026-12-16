package com.verdantartifice.primalmagick.client.gui.widgets.grimoire;

import com.verdantartifice.primalmagick.client.gui.screens.GrimoireScreen;
import com.verdantartifice.primalmagick.common.research.topics.MainIndexResearchTopic;
import com.verdantartifice.primalmagick.common.sounds.SoundsPM;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.resources.sounds.SimpleSoundInstance;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.Mth;
import org.jetbrains.annotations.NotNull;

/**
 * GUI button to go to the main index in the grimoire.
 * 
 * @author Daedalus4096
 */
public class MainIndexButton extends Button {
    private static final Identifier TEXTURE = ResourceUtils.loc("grimoire/ribbon");
    private static final Component CLICK_TOOLTIP = Component.translatable("tooltip.primalmagick.bookmark_main.left_click").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
    private static final float BASE_SCALE = 1F;

    protected GrimoireScreen screen;

    public MainIndexButton(int x, int y, GrimoireScreen screen) {
        super(x, y, 10, 26, Component.empty(), new Handler(), Button.DEFAULT_NARRATION);
        this.screen = screen;
        this.setTooltip(Tooltip.create(CLICK_TOOLTIP));
    }
    
    public GrimoireScreen getScreen() {
        return this.screen;
    }
    
    @Override
    public void extractContents(@NotNull GuiGraphicsExtractor guiGraphics, int p_renderButton_1_, int p_renderButton_2_, float p_renderButton_3_) {
        Minecraft mc = Minecraft.getInstance();
        if (mc.player != null) {
            guiGraphics.pose().pushMatrix();

            // When hovered, scale the button up and down to create a pulsing effect
            float scaleMod = this.isHoveredOrFocused() ? Mth.sin(mc.player.tickCount / 3.0F) * 0.05F + 0.025F : 0.0F;
            int dx = this.width / 2;
            guiGraphics.pose().translate(this.getX() + dx, this.getY());
            guiGraphics.pose().scale(BASE_SCALE + scaleMod, BASE_SCALE + scaleMod);
            guiGraphics.blitSprite(RenderPipelines.GUI_TEXTURED, TEXTURE, -dx, 0, this.width, this.height);

            guiGraphics.pose().popMatrix();
        }
    }

    @Override
    public void playDownSound(SoundManager handler) {
        handler.play(SimpleSoundInstance.forUI(SoundsPM.PAGE.get(), 1.0F, 1.0F));
    }

    private static class Handler implements OnPress {
        @Override
        public void onPress(@NotNull Button button) {
            if (button instanceof MainIndexButton indexButton) {
                // Set the new grimoire topic and open a new screen for it
                indexButton.getScreen().gotoTopic(MainIndexResearchTopic.INSTANCE, false);
            }
        }
    }
}
