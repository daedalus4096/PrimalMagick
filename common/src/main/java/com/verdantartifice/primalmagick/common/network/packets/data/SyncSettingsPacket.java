package com.verdantartifice.primalmagick.common.network.packets.data;

import com.verdantartifice.primalmagick.client.util.ClientUtils;
import com.verdantartifice.primalmagick.common.capabilities.PlayerSettings;
import com.verdantartifice.primalmagick.common.network.packets.IMessageToClient;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import com.verdantartifice.primalmagick.platform.Services;
import commonnetwork.networking.data.PacketContext;
import commonnetwork.networking.data.Side;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Player;

/**
 * Packet to sync settings capability data from the server to the client.
 *
 * @author Daedalus4096
 */
public class SyncSettingsPacket implements IMessageToClient {
    public static final Identifier CHANNEL = ResourceUtils.loc("sync_settings");
    public static final StreamCodec<RegistryFriendlyByteBuf, SyncSettingsPacket> STREAM_CODEC = StreamCodec.composite(
            PlayerSettings.STREAM_CODEC, p -> p.packetSettings,
            SyncSettingsPacket::new);

    protected final PlayerSettings packetSettings;

    public SyncSettingsPacket(PlayerSettings settings) {
        this.packetSettings = settings;
    }

    public static CustomPacketPayload.Type<CustomPacketPayload> type() {
        return new CustomPacketPayload.Type<>(CHANNEL);
    }

    public static void onMessage(PacketContext<SyncSettingsPacket> ctx) {
        Player player = Side.CLIENT.equals(ctx.side()) ? ClientUtils.getCurrentPlayer() : null;
        if (player != null) {
            Services.CAPABILITIES.settings(player).ifPresent(settings -> {
                if (settings instanceof PlayerSettings playerSettings) {
                    playerSettings.copyFrom(ctx.message().packetSettings);
                }
            });
        }
    }
}
