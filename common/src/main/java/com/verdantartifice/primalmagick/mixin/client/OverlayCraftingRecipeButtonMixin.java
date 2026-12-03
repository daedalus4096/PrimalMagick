package com.verdantartifice.primalmagick.mixin.client;

import net.minecraft.client.gui.screens.recipebook.OverlayRecipeComponent;
import net.minecraft.util.context.ContextMap;
import net.minecraft.world.item.crafting.display.RecipeDisplay;
import net.minecraft.world.item.crafting.display.RecipeDisplayId;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.List;

@Mixin(OverlayRecipeComponent.OverlayCraftingRecipeButton.class)
public abstract class OverlayCraftingRecipeButtonMixin extends OverlayRecipeComponent.OverlayRecipeButton {
    public OverlayCraftingRecipeButtonMixin(int x, int y, RecipeDisplayId id, RecipeDisplay recipe, ContextMap context, boolean isCraftable) {
        super(x, y, id, isCraftable, calculateIngredientsPositions(recipe, context));
    }

    @Shadow
    private static List<OverlayRecipeComponent.OverlayRecipeButton.Pos> calculateIngredientsPositions(RecipeDisplay recipe, ContextMap context) {
        return List.of();
    }

    @Inject(method = "calculateIngredientsPositions", at = @At("TAIL"), cancellable = true)
    private static void primalmagick_onCalculateIngredientsPositions(RecipeDisplay recipe, ContextMap context, CallbackInfoReturnable<List<OverlayRecipeComponent.OverlayRecipeButton.Pos>> cir) {
        // TODO Stub
    }
}
