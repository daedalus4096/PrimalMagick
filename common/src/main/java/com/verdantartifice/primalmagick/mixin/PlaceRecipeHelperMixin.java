package com.verdantartifice.primalmagick.mixin;

import com.verdantartifice.primalmagick.common.crafting.ShapedArcaneRecipe;
import net.minecraft.recipebook.PlaceRecipeHelper;
import net.minecraft.world.item.crafting.Recipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Mixin to allow the proper placement of shaped arcane recipes from the recipe book.
 *
 * @author Daedalus4096
 */
@Mixin(PlaceRecipeHelper.class)
public interface PlaceRecipeHelperMixin {
    @Inject(method = "placeRecipe(IILnet/minecraft/world/item/crafting/Recipe;Ljava/lang/Iterable;Lnet/minecraft/recipebook/PlaceRecipeHelper$Output;)V", at = @At("HEAD"), cancellable = true)
    private static <T> void primalmagick_placeRecipe(int gridWidth, int gridHeight, Recipe<?> recipe, Iterable<T> entries, PlaceRecipeHelper.Output<T> output, CallbackInfo callbackInfo) {
        // The vanilla PlaceRecipeHelper currently only does shaped placement for recipes of the type ShapedRecipe
        if (recipe instanceof ShapedArcaneRecipe shapedArcaneRecipe) {
            PlaceRecipeHelper.placeRecipe(gridWidth, gridHeight, shapedArcaneRecipe.getWidth(), shapedArcaneRecipe.getHeight(), entries, output);
            callbackInfo.cancel();
        }
    }
}
