package com.verdantartifice.primalmagick.common.menus;

import com.verdantartifice.primalmagick.common.entities.spell_pylons.ISpellPylon;
import net.minecraft.world.entity.player.Inventory;
import org.jetbrains.annotations.NotNull;

public class SpellPylonHeavenlyMenu extends AbstractSpellPylonMenu {
    public SpellPylonHeavenlyMenu(int windowId, @NotNull Inventory inventory) {
        super(MenuTypesPM.SPELL_PYLON_HEAVENLY.get(), windowId, inventory);
    }

    public SpellPylonHeavenlyMenu(int windowId, @NotNull Inventory inventory, @NotNull ISpellPylon pylonEntity) {
        super(MenuTypesPM.SPELL_PYLON_HEAVENLY.get(), windowId, inventory, pylonEntity);
    }
}
