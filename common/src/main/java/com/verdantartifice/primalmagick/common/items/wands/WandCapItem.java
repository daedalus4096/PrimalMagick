package com.verdantartifice.primalmagick.common.items.wands;

import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.wands.WandCap;
import net.minecraft.world.item.Item;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

/**
 * Item definition for a wand cap.  May be used to construct modular wands.
 * 
 * @author Daedalus4096
 */
public class WandCapItem extends Item {
    protected static final List<WandCapItem> CAPS = new ArrayList<>();
    
    public WandCapItem(WandCap cap, Properties properties) {
        super(properties.component(DataComponentsPM.PROVIDES_WAND_CAP.get(), cap).rarity(cap.getRarity()));
        CAPS.add(this);
    }

    public static Collection<WandCapItem> getAllCaps() {
        return Collections.unmodifiableCollection(CAPS);
    }
}
