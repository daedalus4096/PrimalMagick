package com.verdantartifice.primalmagick.mixin.client;

import com.verdantartifice.primalmagick.common.menus.DissolutionChamberMenu;
import net.minecraft.client.gui.screens.recipebook.RecipeBookComponent;
import net.minecraft.client.gui.screens.recipebook.RecipeBookPage;
import net.minecraft.util.Mth;
import net.minecraft.world.inventory.AbstractFurnaceMenu;
import net.minecraft.world.inventory.RecipeBookMenu;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

/**
 * Mixin to allow the recipe book component to use the furnace-style overlay for menus beyond just the core furnaces.
 *
 * @param <T> the type of menu this component serves
 * @author Daedalus4096
 */
@Mixin(RecipeBookComponent.class)
public abstract class RecipeBookComponentMixin<T extends RecipeBookMenu> {
    @Final
    @Mutable
    @Shadow
    private RecipeBookPage recipeBookPage;

    @Shadow
    private float time;

    @Inject(method = "<init>", at = @At("TAIL"))
    @SuppressWarnings("unchecked")
    protected void primalmagick_onConstruct(T menu, List<RecipeBookComponent.TabInfo> tabInfos, CallbackInfo ci) {
        this.recipeBookPage = new RecipeBookPage((RecipeBookComponent<T>)(Object)this, () -> Mth.floor(this.time / 30.0F),
                menu instanceof AbstractFurnaceMenu || menu instanceof DissolutionChamberMenu);
    }
}
