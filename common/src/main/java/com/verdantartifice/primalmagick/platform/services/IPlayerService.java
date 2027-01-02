package com.verdantartifice.primalmagick.platform.services;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;

import java.util.OptionalInt;
import java.util.UUID;

public interface IPlayerService {
    /**
     * Opens a menu backed by a block at the given position.
     *
     * @param player the player opening the menu
     * @param provider the provider of the menu to be shown
     * @param pos the position of the menu owning block
     * @return the container ID of the menu, or empty on failure
     */
    OptionalInt openMenu(ServerPlayer player, MenuProvider provider, BlockPos pos);

    /**
     * Opens a menu backed by an entity with the given ID.
     *
     * @param player the player opening the menu
     * @param provider the provider of the menu to be shown
     * @param entityUuid the unique ID of the menu owning entity
     * @return the container ID of the menu, or empty on failure
     */
    OptionalInt openMenu(ServerPlayer player, MenuProvider provider, UUID entityUuid);
}
