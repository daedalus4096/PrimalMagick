package com.verdantartifice.primalmagick.mixin.client;

import com.verdantartifice.primalmagick.common.crafting.display.ShapedArcaneCraftingRecipeDisplay;
import net.minecraft.client.gui.screens.recipebook.OverlayRecipeComponent;
import net.minecraft.recipebook.PlaceRecipeHelper;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.ArrayList;
import java.util.List;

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
                        List<ItemStack> itemsx = ingredient.resolveForStacks(context);
                        if (!itemsx.isEmpty()) {
                            result.add(primalmagick_createGridPos(gridXPos, gridYPos, itemsx));
                        }
                    });
                    break;
                default:
            }
            cir.setReturnValue(result);
        }
    }

    @Unique
    private static OverlayRecipeComponent.OverlayRecipeButton.Pos primalmagick_createGridPos(int gridXPos, int gridYPos, List<ItemStack> itemStacks) {
        return new OverlayRecipeComponent.OverlayRecipeButton.Pos(3 + gridXPos * 7, 3 + gridYPos * 7, itemStacks);
    }
}
