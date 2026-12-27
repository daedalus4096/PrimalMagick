package com.verdantartifice.primalmagick.common.capabilities;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.network.packets.data.SyncSettingsPacket;
import com.verdantartifice.primalmagick.common.settings.WhiteboardSettings;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.server.level.ServerPlayer;
import org.jetbrains.annotations.NotNull;

/**
 * Default implementation of the player settings capability.
 *
 * @author Daedalus4096
 */
public class PlayerSettings extends AbstractCapability<PlayerSettings> implements IPlayerSettings {
    public static final Codec<PlayerSettings> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            WhiteboardSettings.CODEC.fieldOf("whiteboardSettings").forGetter(s -> s.whiteboardSettings),
            Codec.LONG.optionalFieldOf("syncTimestamp", 0L).forGetter(AbstractCapability::getSyncTimestamp)
        ).apply(instance, PlayerSettings::new));

    public static final StreamCodec<ByteBuf, PlayerSettings> STREAM_CODEC = StreamCodec.composite(
            WhiteboardSettings.STREAM_CODEC, s -> s.whiteboardSettings,
            ByteBufCodecs.VAR_LONG, AbstractCapability::getSyncTimestamp,
            PlayerSettings::new);

    private WhiteboardSettings whiteboardSettings;

    public PlayerSettings() {
        this(WhiteboardSettings.DEFAULT, 0L);
    }

    protected PlayerSettings(@NotNull WhiteboardSettings whiteboardSettings, long syncTimestamp) {
        super(syncTimestamp);
        this.whiteboardSettings = whiteboardSettings;
    }

    @Override
    public Codec<PlayerSettings> codec() {
        return CODEC;
    }

    @Override
    protected String serializationKey() {
        return "settings";
    }

    @Override
    protected void copyFromInner(@NotNull PlayerSettings other) {
        this.whiteboardSettings = new WhiteboardSettings(other.whiteboardSettings);
    }

    @Override
    public void clear() {
        this.whiteboardSettings = WhiteboardSettings.DEFAULT;
    }

    @Override
    public WhiteboardSettings getWhiteboardSettings() {
        return this.whiteboardSettings;
    }

    @Override
    public void setWhiteboardSettings(@NotNull WhiteboardSettings whiteboardSettings) {
        this.whiteboardSettings = new WhiteboardSettings(whiteboardSettings);
    }

    @Override
    public void sync(@NotNull ServerPlayer player) {
        this.sync(player, SyncSettingsPacket::new);
    }
}
