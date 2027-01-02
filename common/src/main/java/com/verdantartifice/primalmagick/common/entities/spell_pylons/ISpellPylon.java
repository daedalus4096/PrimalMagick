package com.verdantartifice.primalmagick.common.entities.spell_pylons;

import com.mojang.logging.LogUtils;
import com.verdantartifice.primalmagick.common.menus.SpellPylonHeavenlyMenu;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.level.entity.UniquelyIdentifyable;
import org.jetbrains.annotations.NotNull;

import java.util.OptionalInt;

public interface ISpellPylon extends UniquelyIdentifyable, Container {
    AbstractContainerMenu createMenu(final int containerId, final @NotNull Inventory inventory);

    default void openConfigurationScreen(ServerPlayer player, Component title) {
        Services.PLAYER.openMenu(player, new SimpleMenuProvider((id, inventory, p) -> this.createMenu(id, inventory), title), this.getUUID());
    }
}
