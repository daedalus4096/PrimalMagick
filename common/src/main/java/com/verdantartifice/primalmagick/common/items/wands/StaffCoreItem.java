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
 * Item definition for a staff core.  May be used to construct modular staves.
 * 
 * @author Daedalus4096
 */
public class StaffCoreItem extends Item {
    protected static final List<StaffCoreItem> CORES = new ArrayList<>();
    
    public StaffCoreItem(WandCore core, Properties properties) {
        super(properties.component(DataComponentsPM.PROVIDES_WAND_CORE.get(), core).component(DataComponentsPM.PROVIDES_FORM_FACTOR.get(), FormFactor.STAFF).rarity(core.getRarity()));
        CORES.add(this);
    }

    public static Collection<StaffCoreItem> getAllCores() {
        return Collections.unmodifiableCollection(CORES);
    }
}
