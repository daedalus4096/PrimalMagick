package com.verdantartifice.primalmagick.common.network.packets.data;

import com.verdantartifice.primalmagick.common.network.packets.IMessageToServer;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import commonnetwork.networking.data.PacketContext;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

public class RequestFullMenuStatePacket implements IMessageToServer {
    public static final Identifier CHANNEL = ResourceUtils.loc("request_full_menu_state");
    public static final StreamCodec<RegistryFriendlyByteBuf, RequestFullMenuStatePacket> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, p -> p.windowId,
            RequestFullMenuStatePacket::new);

    protected final int windowId;

    public RequestFullMenuStatePacket(int windowId) {
        this.windowId = windowId;
    }

    public static CustomPacketPayload.Type<CustomPacketPayload> type() {
        return new CustomPacketPayload.Type<>(CHANNEL);
    }

    public static void onMessage(PacketContext<RequestFullMenuStatePacket> ctx) {
        RequestFullMenuStatePacket message = ctx.message();
        ServerPlayer player = ctx.sender();
        if (player.containerMenu.containerId == message.windowId) {
            // Force a full re-broadcast of the menu state upon receipt of this packet
            player.containerMenu.broadcastFullState();
        }
    }
}
