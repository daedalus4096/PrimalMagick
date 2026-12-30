package com.verdantartifice.primalmagick.client.compat.jei.arcane_crafting;

import com.verdantartifice.primalmagick.client.compat.jei.JeiRecipeTypesPM;
import com.verdantartifice.primalmagick.client.compat.jei.RecipeTransferContextPM;
import com.verdantartifice.primalmagick.common.crafting.IArcaneRecipe;
import com.verdantartifice.primalmagick.common.menus.ArcaneWorkbenchMenu;
import it.unimi.dsi.fastutil.ints.IntArraySet;
import it.unimi.dsi.fastutil.ints.IntSet;
import mezz.jei.api.gui.ingredient.IRecipeSlotView;
import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.RecipeIngredientRole;
import mezz.jei.api.recipe.transfer.IRecipeTransferContext;
import mezz.jei.api.recipe.transfer.IRecipeTransferError;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandler;
import mezz.jei.api.recipe.transfer.IRecipeTransferHandlerHelper;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class ArcaneCraftingRecipeTransferHandler implements IRecipeTransferHandler<ArcaneWorkbenchMenu, RecipeHolder<IArcaneRecipe>> {
    /**
     * Indexes from the crafting recipe inputs that fit into the player crafting grid
     * when we trim the right and bottom edges.
     */
    private static final IntSet PLAYER_INV_INDEXES = IntArraySet.of(0, 1, 2, 3, 4, 5, 6, 7, 8);

    private final IRecipeTransferHandlerHelper handlerHelper;
    private final IRecipeTransferHandler<ArcaneWorkbenchMenu, RecipeHolder<IArcaneRecipe>> handler;

    public ArcaneCraftingRecipeTransferHandler(IRecipeTransferHandlerHelper handlerHelper) {
        this.handlerHelper = handlerHelper;
        var basicInfo = handlerHelper.createBasicRecipeTransferInfo(ArcaneWorkbenchMenu.class, null, JeiRecipeTypesPM.ARCANE_CRAFTING, 1, 9, 11, 36);
        this.handler = handlerHelper.createUnregisteredRecipeTransferHandler(basicInfo);
    }

    @Override
    @NotNull
    public Class<? extends ArcaneWorkbenchMenu> getContainerClass() {
        return handler.getContainerClass();
    }

    @Override
    @NotNull
    public Optional<MenuType<ArcaneWorkbenchMenu>> getMenuType() {
        return handler.getMenuType();
    }

    @Override
    @NotNull
    public IRecipeType<RecipeHolder<IArcaneRecipe>> getRecipeType() {
        return JeiRecipeTypesPM.ARCANE_CRAFTING;
    }

    @SuppressWarnings("removal")
    @Override
    public @Nullable IRecipeTransferError transferRecipe(ArcaneWorkbenchMenu container, RecipeHolder<IArcaneRecipe> recipe, IRecipeSlotsView recipeSlots, Player player, boolean maxTransfer, boolean doTransfer) {
        if (!handlerHelper.recipeTransferHasServerSupport()) {
            Component tooltipMessage = Component.translatable("jei.tooltip.error.recipe.transfer.no.server");
            return this.handlerHelper.createUserErrorWithTooltip(tooltipMessage);
        }

        // Filter the crafting table input slots to non-wand inventory input slots
        List<IRecipeSlotView> slotViews = recipeSlots.getSlotViews(RecipeIngredientRole.INPUT);
        List<IRecipeSlotView> filteredSlotViews = filterSlots(slotViews);
        IRecipeSlotsView filteredRecipeSlots = this.handlerHelper.createRecipeSlotsView(filteredSlotViews);
        return this.handler.transferRecipe(container, recipe, filteredRecipeSlots, player, maxTransfer, doTransfer);
    }

    @Override
    public @Nullable IRecipeTransferError transferRecipe(IRecipeTransferContext<RecipeHolder<IArcaneRecipe>, ArcaneWorkbenchMenu> context, boolean doTransfer) {
        if (!handlerHelper.recipeTransferHasServerSupport()) {
            Component tooltipMessage = Component.translatable("jei.tooltip.error.recipe.transfer.no.server");
            return this.handlerHelper.createUserErrorWithTooltip(tooltipMessage);
        }

        List<IRecipeSlotView> slotViews = context.getRecipeSlots().getSlotViews(RecipeIngredientRole.INPUT);
        List<IRecipeSlotView> filteredSlotViews = filterSlots(slotViews);
        IRecipeSlotsView filteredRecipeSlots = this.handlerHelper.createRecipeSlotsView(filteredSlotViews);
        var filteredContext = RecipeTransferContextPM.copyWithRecipeSlots(context, filteredRecipeSlots);
        return this.handler.transferRecipe(filteredContext, doTransfer);
    }

    private static List<IRecipeSlotView> filterSlots(List<IRecipeSlotView> slotViews) {
        return PLAYER_INV_INDEXES.intStream()
                .mapToObj(slotViews::get)
                .toList();
    }
}
