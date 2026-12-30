package com.verdantartifice.primalmagick.client.compat.jei;

import mezz.jei.api.gui.ingredient.IRecipeSlotsView;
import mezz.jei.api.recipe.transfer.IRecipeTransferContext;
import mezz.jei.api.recipe.transfer.RecipeTransferResult;
import mezz.jei.api.recipe.types.IRecipeType;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import org.jetbrains.annotations.NotNull;

import java.util.function.BiConsumer;

public class RecipeTransferContextPM<R, C extends AbstractContainerMenu> implements IRecipeTransferContext<R, C> {
    private final int transferId;
    private final R recipe;
    private final IRecipeType<R> recipeType;
    private final AbstractContainerScreen<C> screen;
    private final IRecipeSlotsView recipeSlots;
    private final Player player;
    private final boolean maxTransfer;
    private final BiConsumer<IRecipeTransferContext<R, C>, RecipeTransferResult> completionHandler;

    private RecipeTransferContextPM(
            int transferId,
            R recipe,
            IRecipeType<R> recipeType,
            AbstractContainerScreen<C> screen,
            IRecipeSlotsView recipeSlots,
            Player player,
            boolean maxTransfer,
            BiConsumer<IRecipeTransferContext<R, C>, RecipeTransferResult> completionHandler
    ) {
        this.transferId = transferId;
        this.recipe = recipe;
        this.recipeType = recipeType;
        this.screen = screen;
        this.recipeSlots = recipeSlots;
        this.player = player;
        this.maxTransfer = maxTransfer;
        this.completionHandler = completionHandler;
    }

    public static <R, C extends AbstractContainerMenu> RecipeTransferContextPM<R, C> copyWithRecipeSlots(
            IRecipeTransferContext<R, C> context,
            IRecipeSlotsView recipeSlots
    ) {
        return new RecipeTransferContextPM<>(
                context.getTransferId(),
                context.getRecipe(),
                context.getRecipeType(),
                context.getScreen(),
                recipeSlots,
                context.getPlayer(),
                context.isMaxTransfer(),
                (_, result) -> context.completeRecipeTransfer(result)
        );
    }

    @Override
    public int getTransferId() {
        return this.transferId;
    }

    @Override
    public void completeRecipeTransfer(@NotNull RecipeTransferResult result) {
        this.completionHandler.accept(this, result);
    }

    @Override
    @NotNull
    public R getRecipe() {
        return this.recipe;
    }

    @Override
    @NotNull
    public IRecipeType<R> getRecipeType() {
        return this.recipeType;
    }

    @Override
    @NotNull
    public C getContainer() {
        return this.screen.getMenu();
    }

    @Override
    @NotNull
    public AbstractContainerScreen<C> getScreen() {
        return this.screen;
    }

    @Override
    @NotNull
    public IRecipeSlotsView getRecipeSlots() {
        return this.recipeSlots;
    }

    @Override
    @NotNull
    public Player getPlayer() {
        return this.player;
    }

    @Override
    public boolean isMaxTransfer() {
        return this.maxTransfer;
    }
}
