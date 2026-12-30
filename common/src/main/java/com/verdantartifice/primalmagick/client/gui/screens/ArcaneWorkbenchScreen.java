package com.verdantartifice.primalmagick.client.gui.screens;

import com.verdantartifice.primalmagick.client.gui.recipe_book.ArcaneCraftingRecipeBookComponent;
import com.verdantartifice.primalmagick.client.gui.widgets.ManaCostWidget;
import com.verdantartifice.primalmagick.common.crafting.display.IManaCostRecipeDisplay;
import com.verdantartifice.primalmagick.common.menus.ArcaneWorkbenchMenu;
import com.verdantartifice.primalmagick.common.menus.slots.IHasCyclingBackgrounds;
import com.verdantartifice.primalmagick.common.menus.slots.IHasTooltip;
import com.verdantartifice.primalmagick.common.network.PacketHandler;
import com.verdantartifice.primalmagick.common.network.packets.data.RequestFullMenuStatePacket;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.SourceList;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.navigation.ScreenPosition;
import net.minecraft.client.gui.screens.inventory.AbstractRecipeBookScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * GUI screen for arcane workbench block.
 *
 * @author Daedalus4096
 */
public class ArcaneWorkbenchScreen extends AbstractRecipeBookScreen<ArcaneWorkbenchMenu> {
    private static final Identifier TEXTURE = ResourceUtils.loc("textures/gui/arcane_workbench.png");
    // Taller than a standard container screen, whose height the recipe book screen base class fixes at construction
    private static final int IMAGE_HEIGHT = 191;

    protected List<ManaCostWidget> costWidgets = new ArrayList<>();

    public ArcaneWorkbenchScreen(ArcaneWorkbenchMenu menu, Inventory inventory, Component title) {
        super(menu, new ArcaneCraftingRecipeBookComponent(menu), inventory, title);
        this.inventoryLabelY = IMAGE_HEIGHT - 94;
    }

    @Override
    protected void init() {
        super.init();

        // The base class centers the screen on the standard container height, so re-center it on the full height
        this.topPos = this.getCenteredTopPos();
        this.initCostWidgets();

        // Request a full re-broadcast of state from the server on initialization. Needed to prevent a bug in PM where,
        // upon closing a JEI recipe GUI, contents of the crafting grid will seemingly disappear. For some reason, this
        // syncing isn't happening automatically.
        PacketHandler.sendToServer(new RequestFullMenuStatePacket(this.menu.containerId));
    }

    private int getCenteredTopPos() {
        return (this.height - IMAGE_HEIGHT) / 2;
    }

    @Override
    @NotNull
    protected ScreenPosition getRecipeBookButtonPosition() {
        // The base class places this button while topPos is still centered on the standard container height
        return new ScreenPosition(this.leftPos + 105, this.getCenteredTopPos() + 77);
    }

    @Override
    public void containerTick() {
        super.containerTick();
        this.menu.slots.forEach(slot -> {
            if (slot instanceof IHasCyclingBackgrounds bgSlot) {
                bgSlot.tickBackgrounds();
            }
        });
    }

    @Override
    protected void extractTooltip(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        super.extractTooltip(graphics, mouseX, mouseY);

        // Render filtered slot tooltips if appropriate
        Optional<Component> tooltipOpt = Optional.empty();
        if (this.hoveredSlot instanceof IHasTooltip tooltipSlot && tooltipSlot.shouldShowTooltip()) {
            tooltipOpt = Optional.ofNullable(tooltipSlot.getTooltip());
        }
        tooltipOpt.ifPresent(tooltip -> graphics.setTooltipForNextFrame(this.font, tooltip, mouseX, mouseY));
    }

    @Override
    public void extractBackground(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {
        super.extractBackground(graphics, mouseX, mouseY, partialTicks);
        int xo = this.leftPos;
        int yo = this.topPos;
        graphics.blit(RenderPipelines.GUI_TEXTURED, TEXTURE, xo, yo, 0.0F, 0.0F, this.imageWidth, IMAGE_HEIGHT, 256, 256);
    }

    @Override
    protected boolean hasClickedOutside(double mx, double my, int xo, int yo) {
        // Clicks on the part of the screen below the standard container height are still inside it
        boolean inExtendedArea = mx >= xo && mx < xo + this.imageWidth && my >= yo + this.imageHeight && my < yo + IMAGE_HEIGHT;
        return super.hasClickedOutside(mx, my, xo, yo) && !inExtendedArea;
    }

    @Override
    public void extractRenderState(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTicks) {
        this.adjustCostWidgets();
        super.extractRenderState(graphics, mouseX, mouseY, partialTicks);
    }

    @Override
    protected void extractLabels(@NotNull GuiGraphicsExtractor graphics, int mouseX, int mouseY) {
        super.extractLabels(graphics, mouseX, mouseY);

        // Generate text in the case that the current recipe, or lack there of, does not have a mana cost
        RecipeDisplay display = this.menu.getActiveRecipeDisplay();
        if (!(display instanceof IManaCostRecipeDisplay manaDisplay) || manaDisplay.manaCosts().isEmpty()) {
            Component text = Component.translatable("label.primalmagick.crafting.no_mana");
            int width = this.font.width(text.getString());
            int x = 1 + (this.imageWidth - width) / 2;
            int y = 18 + (16 - this.font.lineHeight) / 2;
            graphics.text(this.font, text, x, y, ARGB.black(1F), false);
        }
    }

    protected void initCostWidgets() {
        this.costWidgets.clear();
        int widgetSetWidth = Sources.getAllSorted().size() * 18;
        int x = this.leftPos + 1 + (this.imageWidth - widgetSetWidth) / 2;
        int y = this.topPos + 18;
        for (Source source : Sources.getAllSorted()) {
            this.costWidgets.add(this.addRenderableWidget(new ManaCostWidget(source, 0, x, y, this.menu::getWand, this.menu.owner())));
            x += 18;
        }
    }

    protected void adjustCostWidgets() {
        RecipeDisplay activeArcaneRecipe = this.menu.getActiveRecipeDisplay();
        if (activeArcaneRecipe instanceof IManaCostRecipeDisplay display) {
            SourceList manaCosts = display.manaCosts();
            int widgetSetWidth = manaCosts.getSourcesSorted().size() * 18;
            int dx = 0;
            for (ManaCostWidget widget : this.costWidgets) {
                int amount = manaCosts.getAmount(widget.getSource());
                widget.visible = (amount > 0);
                if (widget.visible) {
                    widget.setAmount(amount);
                    widget.setX(this.leftPos + 1 + dx + (this.imageWidth - widgetSetWidth) / 2);
                    dx += 18;
                }
            }
        } else {
            this.costWidgets.forEach(widget -> widget.visible = false);
        }
    }
}
