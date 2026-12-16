package com.verdantartifice.primalmagick.client.gui.grimoire;

import com.verdantartifice.primalmagick.client.gui.screens.GrimoireScreen;
import com.verdantartifice.primalmagick.client.gui.widgets.grimoire.LinguisticsButton;
import com.verdantartifice.primalmagick.common.books.BookLanguage;
import com.verdantartifice.primalmagick.common.books.LinguisticsManager;
import com.verdantartifice.primalmagick.common.misc.IconDefinition;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.research.topics.OtherResearchTopic;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Items;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

/**
 * Grimoire page showing the list of discovered static book languages.
 * 
 * @author Daedalus4096
 */
public class LinguisticsIndexPage extends AbstractPage {
    public static final OtherResearchTopic TOPIC = new OtherResearchTopic("linguistics", 0, Optional.of(IconDefinition.of(Items.WRITABLE_BOOK)));

    protected boolean firstPage;

    public LinguisticsIndexPage() {
        this(false);
    }
    
    public LinguisticsIndexPage(boolean first) {
        this.firstPage = first;
    }
    
    @Override
    public void extractRenderState(GuiGraphicsExtractor guiGraphics, int side, int x, int y, int mouseX, int mouseY) {
        // Just render the title; buttons have already been added
        if (this.isFirstPage() && side == 0) {
            this.extractTitleRenderState(guiGraphics, side, x, y, mouseX, mouseY, null);
        }
    }

    public boolean isFirstPage() {
        return this.firstPage;
    }
    
    @Override
    public Component getTitleText() {
        return Component.translatable("grimoire.primalmagick.linguistics_header");
    }

    @Override
    public void initWidgets(GrimoireScreen screen, int side, int x, int y) {
        // Add a button to the screen for each discovered language
        Minecraft mc = Minecraft.getInstance();
        List<Holder.Reference<BookLanguage>> known = mc.level == null ? List.of() : mc.level.registryAccess().lookupOrThrow(RegistryKeysPM.BOOK_LANGUAGES).listElements()
                .filter(lang -> LinguisticsManager.isLanguageKnown(mc.player, lang))
                .sorted(Comparator.comparing(a -> a.value().getName().getString()))
                .toList();
        for (Holder.Reference<BookLanguage> lang : known) {
            screen.addWidgetToScreen(new LinguisticsButton(x + 12 + (side * 140), y, lang.value().getName(), screen, lang));
            y += 12;
        }
    }
}
