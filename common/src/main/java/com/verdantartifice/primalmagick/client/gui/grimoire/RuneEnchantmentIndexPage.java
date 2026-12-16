package com.verdantartifice.primalmagick.client.gui.grimoire;

import com.verdantartifice.primalmagick.client.gui.screens.GrimoireScreen;
import com.verdantartifice.primalmagick.client.gui.widgets.grimoire.RuneEnchantmentButton;
import com.verdantartifice.primalmagick.common.misc.IconDefinition;
import com.verdantartifice.primalmagick.common.research.topics.OtherResearchTopic;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantment;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Grimoire page showing the list of discovered rune enchantments.
 * 
 * @author Daedalus4096
 */
public class RuneEnchantmentIndexPage extends AbstractPage {
    // FIXME Get the icon location from the discipline somehow
    public static final OtherResearchTopic TOPIC = new OtherResearchTopic("rune_enchantments", 0, Optional.of(IconDefinition.of(ResourceUtils.loc("textures/gui/sprites/research/discipline_runeworking.png"))));

    protected List<Holder<Enchantment>> contents = new ArrayList<>();
    protected boolean firstPage;

    public RuneEnchantmentIndexPage() {
        this(false);
    }
    
    public RuneEnchantmentIndexPage(boolean first) {
        this.firstPage = first;
    }
    
    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphics, int side, int x, int y, int mouseX, int mouseY) {
        // Just render the title; buttons have already been added
        if (this.isFirstPage() && side == 0) {
            this.extractTitleRenderState(guiGraphics, side, x, y, mouseX, mouseY, null);
        }
    }
    
    @Nonnull
    public List<Holder<Enchantment>> getEnchantments() {
        return Collections.unmodifiableList(this.contents);
    }
    
    public boolean addEnchantment(Holder<Enchantment> enchant) {
        return this.contents.add(enchant);
    }

    public boolean isFirstPage() {
        return this.firstPage;
    }
    
    @Override
    public Component getTitleText() {
        return Component.translatable("grimoire.primalmagick.rune_enchantment_header");
    }

    @Override
    public void initWidgets(GrimoireScreen screen, int side, int x, int y) {
        // Add a button to the screen for each enchantment in the page's contents
        for (Holder<Enchantment> enchant : this.getEnchantments()) {
            Component text = enchant.value().description();
            screen.addWidgetToScreen(new RuneEnchantmentButton(x + 12 + (side * 140), y, text, screen, enchant));
            y += 12;
        }
    }
}
