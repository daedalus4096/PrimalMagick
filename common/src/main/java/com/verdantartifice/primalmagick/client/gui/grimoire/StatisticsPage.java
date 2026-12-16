package com.verdantartifice.primalmagick.client.gui.grimoire;

import com.verdantartifice.primalmagick.client.gui.screens.GrimoireScreen;
import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.misc.IconDefinition;
import com.verdantartifice.primalmagick.common.research.topics.OtherResearchTopic;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;

import javax.annotation.Nonnull;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

/**
 * Grimoire page showing the player's mod-relevant statistics (e.g. the number of times they cast
 * a spell).
 * 
 * @author Daedalus4096
 */
public class StatisticsPage extends AbstractPage {
    public static final OtherResearchTopic TOPIC = new OtherResearchTopic("stats", 0, Optional.of(IconDefinition.of(ItemsPM.THEORY_NOTES.get())));
    
    protected List<IPageElement> contents = new ArrayList<>();
    protected boolean firstPage;
    
    public StatisticsPage() {
        this(false);
    }
    
    public StatisticsPage(boolean first) {
        this.firstPage = first;
    }
    
    @Nonnull
    public List<IPageElement> getElements() {
        return Collections.unmodifiableList(this.contents);
    }
    
    public boolean addElement(IPageElement element) {
        return this.contents.add(element);
    }
    
    public boolean isFirstPage() {
        return this.firstPage;
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphics, int side, int x, int y, int mouseX, int mouseY) {
        // Draw title page if applicable
        if (this.isFirstPage() && side == 0) {
            this.extractTitleRenderState(guiGraphics, side, x, y, mouseX, mouseY, null);
            y += 53;
        } else {
            y += 25;
        }
        
        // Render page contents
        for (IPageElement content : this.contents) {
            content.render(guiGraphics, side, x, y);
            y = content.getNextY(y);
        }
    }

    @Override
    public Component getTitleText() {
        return Component.translatable("grimoire.primalmagick.stats_header");
    }

    @Override
    public void initWidgets(GrimoireScreen screen, int side, int x, int y) {}
}
