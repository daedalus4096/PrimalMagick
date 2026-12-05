package com.verdantartifice.primalmagick.common.items.wands;

import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.components.ManaStorageDataComponent;
import com.verdantartifice.primalmagick.common.sources.Source;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Item definition for a mundane wand.  Unlike modular wands, mundane wands cannot be inscribed with
 * spells.  They don't do much and are primarily meant to start the player on their progression path.
 * 
 * @author Daedalus4096
 */
public abstract class MundaneWandItem extends AbstractWandItem {
    public static final int MAX_MANA = 2500;

    public MundaneWandItem(Item.Properties properties) {
        super(properties);
    }

    @Override
    public @NotNull ItemStack getDefaultInstance() {
        ItemStack retVal = super.getDefaultInstance();
        retVal.set(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.emptyWand(MAX_MANA));
        return retVal;
    }

    @Override
    public int getMaxMana(ItemStack stack, @Nullable Source source) {
        // With no gem, a mundane wand's mana capacity is low and fixed
        return MAX_MANA;
    }
    
    @Override
    public int getBaseCostModifier(ItemStack stack) {
        // With no cap, a mundane wand gets no bonus to mana effectiveness
        return 0;
    }

    @Override
    public int getSiphonAmount(ItemStack stack) {
        // With no cap, a mundane wand siphons the minimum amount
        return 100;
    }

    @Override
    public boolean isGlamoured(@NotNull ItemStack stack) {
        // Mundane wands can't have glamours applied
        return false;
    }
}
