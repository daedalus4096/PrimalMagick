package com.verdantartifice.primalmagick.common.init;

import com.verdantartifice.primalmagick.common.items.ItemsPM;
import net.minecraft.world.level.block.ComposterBlock;

/**
 * Point of registration for mod recipe types, as well as other crafting related things.
 * 
 * @author Daedalus4096
 */
public class InitRecipes {
    public static void initCompostables() {
        ComposterBlock.COMPOSTABLES.put(ItemsPM.MOONWOOD_SAPLING.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ItemsPM.MOONWOOD_LEAVES.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ItemsPM.SUNWOOD_SAPLING.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ItemsPM.SUNWOOD_LEAVES.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ItemsPM.HALLOWOOD_SAPLING.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ItemsPM.HALLOWOOD_LEAVES.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ItemsPM.HYDROMELON_SEEDS.get(), 0.3F);
        ComposterBlock.COMPOSTABLES.put(ItemsPM.HYDROMELON.get(), 0.65F);
        ComposterBlock.COMPOSTABLES.put(ItemsPM.BLOOD_ROSE.get(), 0.85F);
        ComposterBlock.COMPOSTABLES.put(ItemsPM.EMBERFLOWER.get(), 0.85F);
    }
}
