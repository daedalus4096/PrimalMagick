package com.verdantartifice.primalmagick.mixin.client;

import com.verdantartifice.primalmagick.common.crafting.display.DissolutionRecipeDisplay;
import net.minecraft.client.gui.screens.recipebook.OverlayRecipeComponent;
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
import java.util.Objects;

/**
 * Mixin to allow the furnace-style recipe book overlay button to recognize additional types of recipes.
 *
 * @author Daedalus4096
 */
@Mixin(OverlayRecipeComponent.OverlaySmeltingRecipeButton.class)
public class OverlaySmeltingRecipeButtonMixin {
    @Inject(method = "calculateIngredientsPositions", at = @At("TAIL"), cancellable = true)
    private static void primalmagick_onCalculateIngredientsPositions(RecipeDisplay recipe, ContextMap context, CallbackInfoReturnable<List<OverlayRecipeComponent.OverlayRecipeButton.Pos>> cir) {
        // Only process if the vanilla method didn't find a matching recipe display type
        List<OverlayRecipeComponent.OverlayRecipeButton.Pos> result = new ArrayList<>();
        if (cir.getReturnValue().isEmpty()) {
            if (Objects.requireNonNull(recipe) instanceof DissolutionRecipeDisplay dissolutionDisplay) {
                List<ItemStack> items = dissolutionDisplay.ingredient().resolveForStacks(context);
                if (!items.isEmpty()) {
                    result.add(primalmagick_createGridPos(1, 1, items));
                }
            }
            cir.setReturnValue(result);
        }
    }

    @Unique
    private static OverlayRecipeComponent.OverlayRecipeButton.Pos primalmagick_createGridPos(int gridXPos, int gridYPos, List<ItemStack> itemStacks) {
        return new OverlayRecipeComponent.OverlayRecipeButton.Pos(3 + gridXPos * 7, 3 + gridYPos * 7, itemStacks);
    }
}
