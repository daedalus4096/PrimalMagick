package com.verdantartifice.primalmagick.common.items.wands;

import com.verdantartifice.primalmagick.common.wands.IStaff;
import net.minecraft.world.item.Item;

/**
 * Item definition for a modular staff.  Modular staves are made up of cores, caps, and gems, and their
 * properties are determined by those components.  Staves also serve as basic melee weapons.
 * 
 * @author Daedalus4096
 */
public abstract class ModularStaffItem extends ModularWandItem implements IStaff {
    public ModularStaffItem(Item.Properties properties) {
        super(properties);
    }
}
