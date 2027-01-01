package com.verdantartifice.primalmagick.common.entities.spell_pylons;

import com.mojang.logging.LogUtils;
import com.verdantartifice.primalmagick.common.menus.SpellPylonHeavenlyMenu;
import net.minecraft.network.chat.Component;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;

import java.util.OptionalInt;

public interface ISpellPylon {
    default void openConfigurationScreen(Player player, Component title) {
        // FIXME Separate out menus by pylon type
        OptionalInt containerId = player.openMenu(new SimpleMenuProvider((id, inventory, p) -> new SpellPylonHeavenlyMenu(id, inventory, this), title));
        containerId.ifPresentOrElse(
                id -> LogUtils.getLogger().warn("Opening spell pylon config menu with ID {}", id),
                () -> LogUtils.getLogger().error("Failed to open spell pylon menu!"));
    }
}
