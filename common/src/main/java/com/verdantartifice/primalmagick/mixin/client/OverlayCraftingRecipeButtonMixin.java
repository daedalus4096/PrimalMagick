package com.verdantartifice.primalmagick.mixin.client;

import com.verdantartifice.primalmagick.common.crafting.display.ConcoctingRecipeDisplay;
import com.verdantartifice.primalmagick.common.crafting.display.ShapedArcaneCraftingRecipeDisplay;
import com.verdantartifice.primalmagick.common.crafting.display.ShapelessArcaneCraftingRecipeDisplay;
import net.minecraft.client.gui.screens.recipebook.OverlayRecipeComponent;
import net.minecraft.recipebook.PlaceRecipeHelper;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.SlotDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/**
 * Mixin to allow the grid-style recipe book overlay button to recognize additional types of recipes.
 *
 * @author Daedalus4096
 */
@Mixin(OverlayRecipeComponent.OverlayCraftingRecipeButton.class)
public abstract class OverlayCraftingRecipeButtonMixin {
    @Inject(method = "calculateIngredientsPositions", at = @At("TAIL"), cancellable = true)
    private static void primalmagick_onCalculateIngredientsPositions(RecipeDisplay recipe, ContextMap context, CallbackInfoReturnable<List<OverlayRecipeComponent.OverlayRecipeButton.Pos>> cir) {
        // Only process if the vanilla method didn't find a matching recipe display type
        List<OverlayRecipeComponent.OverlayRecipeButton.Pos> result = new ArrayList<>();
        if (cir.getReturnValue().isEmpty()) {
            switch (recipe) {
                case ShapedArcaneCraftingRecipeDisplay shapedArcaneDisplay:
                    PlaceRecipeHelper.placeRecipe(3, 3, shapedArcaneDisplay.width(), shapedArcaneDisplay.height(), shapedArcaneDisplay.ingredients(), (ingredient, gridIndex, gridXPos, gridYPos) -> {
                        List<ItemStack> ingredientItems = ingredient.resolveForStacks(context);
                        if (!ingredientItems.isEmpty()) {
                            result.add(primalmagick_createGridPos(gridXPos, gridYPos, ingredientItems));
                        }
                    });
                    break;
                case ShapelessArcaneCraftingRecipeDisplay shapelessArcaneDisplay:
                    primalmagick_addShapelessIngredients(shapelessArcaneDisplay.ingredients(), context, result::add);
                    break;
                case ConcoctingRecipeDisplay concoctingDisplay:
                    primalmagick_addShapelessIngredients(concoctingDisplay.ingredients(), context, result::add);
                    break;
                default:
            }
            cir.setReturnValue(result);
        }
    }

    @Unique
    private static void primalmagick_addShapelessIngredients(List<SlotDisplay> ingredients, ContextMap context, Consumer<OverlayRecipeComponent.OverlayRecipeButton.Pos> consumer) {
        for (int index = 0; index < ingredients.size(); index++) {
            List<ItemStack> items = ingredients.get(index).resolveForStacks(context);
            if (!items.isEmpty()) {
                consumer.accept(primalmagick_createGridPos(index % 3, index / 3, items));
            }
        }
    }

    @Unique
    private static OverlayRecipeComponent.OverlayRecipeButton.Pos primalmagick_createGridPos(int gridXPos, int gridYPos, List<ItemStack> itemStacks) {
        return new OverlayRecipeComponent.OverlayRecipeButton.Pos(3 + gridXPos * 7, 3 + gridYPos * 7, itemStacks);
    }
}
