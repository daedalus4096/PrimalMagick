package com.verdantartifice.primalmagick.common.items.wands;

import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.wands.FormFactor;
import com.verdantartifice.primalmagick.common.wands.WandCore;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Item definition for a wand core.  May be used to construct modular wands.
 * 
 * @author Daedalus4096
 */
public class WandCoreItem extends Item {
    protected static final List<WandCoreItem> CORES = new ArrayList<>();
    
    public WandCoreItem(WandCore core, Properties properties) {
        super(properties.component(DataComponentsPM.PROVIDES_WAND_CORE.get(), core).component(DataComponentsPM.PROVIDES_FORM_FACTOR.get(), FormFactor.WAND).rarity(core.getRarity()));
        CORES.add(this);
    }

    public static Collection<WandCoreItem> getAllCores() {
        return Collections.unmodifiableCollection(CORES);
    }
}
