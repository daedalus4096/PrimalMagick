package com.verdantartifice.primalmagick.common.capabilities;

import com.verdantartifice.primalmagick.common.settings.WhiteboardSettings;
import com.verdantartifice.primalmagick.common.util.INBTSerializablePM;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Capability interface for storing non-config-file player settings. Attached
 * to player entities.
 *
 * @author Daedalus4096
 */
public interface IPlayerSettings extends INBTSerializablePM<Tag> {
    /**
     * Clears all stored setting data from this player.
     */
    void clear();

    /**
     * Gets the player's settings for the Arcane Whiteboard.
     *
     * @return the player's whiteboard settings
     */
    WhiteboardSettings getWhiteboardSettings();

    /**
     * Replaces the player's whiteboard settings with the given ones.
     *
     * @param whiteboardSettings the new whiteboard settings to apply
     */
    void setWhiteboardSettings(@NotNull WhiteboardSettings whiteboardSettings);

    /**
     * Sync the given player's setting data to their client.
     *
     * @param player the player whose client should receive the data
     */
    void sync(@NotNull ServerPlayer player);
}
