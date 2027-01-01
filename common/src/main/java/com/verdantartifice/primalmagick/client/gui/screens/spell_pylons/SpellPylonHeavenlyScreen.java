package com.verdantartifice.primalmagick.client.gui.screens.spell_pylons;

import com.verdantartifice.primalmagick.common.menus.SpellPylonHeavenlyMenu;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

public class SpellPylonHeavenlyScreen extends AbstractSpellPylonScreen<SpellPylonHeavenlyMenu> {
    protected static final Identifier TEXTURE = ResourceUtils.loc("textures/gui/spell_pylon.png");

    public SpellPylonHeavenlyScreen(SpellPylonHeavenlyMenu menu, Inventory playerInventory, Component title) {
        super(menu, playerInventory, title, 176, 235);
    }

    @Override
    protected Identifier getBackgroundTexture() {
        return TEXTURE;
    }
}
