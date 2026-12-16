package com.verdantartifice.primalmagick.common.network.packets.data;

import com.verdantartifice.primalmagick.common.network.packets.IMessageToServer;
import com.verdantartifice.primalmagick.common.research.bookmarks.BookmarkList;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import com.verdantartifice.primalmagick.platform.Services;
import commonnetwork.networking.data.PacketContext;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;

/**
 * Packet to sync the player's saved grimoire bookmarks from the client to the server.
 *
 * @author Daedalus4096
 */
public class SetBookmarkListPacket implements IMessageToServer {
    public static final Identifier CHANNEL = ResourceUtils.loc("set_bookmark_list");
    public static final StreamCodec<RegistryFriendlyByteBuf, SetBookmarkListPacket> STREAM_CODEC = StreamCodec.ofMember(SetBookmarkListPacket::encode, SetBookmarkListPacket::decode);

    protected final BookmarkList bookmarks;

    public SetBookmarkListPacket(BookmarkList bookmarks) {
        this.bookmarks = bookmarks;
    }

    public static CustomPacketPayload.Type<CustomPacketPayload> type() {
        return new CustomPacketPayload.Type<>(CHANNEL);
    }

    public static void encode(SetBookmarkListPacket message, RegistryFriendlyByteBuf buf) {
        BookmarkList.streamCodec().encode(buf, message.bookmarks);
    }

    public static SetBookmarkListPacket decode(RegistryFriendlyByteBuf buf) {
        return new SetBookmarkListPacket(BookmarkList.streamCodec().decode(buf));
    }

    public static void onMessage(PacketContext<SetBookmarkListPacket> ctx) {
        SetBookmarkListPacket message = ctx.message();
        ServerPlayer player = ctx.sender();
        Services.CAPABILITIES.knowledge(player).ifPresent(knowledge -> {
            knowledge.setBookmarks(message.bookmarks);
        });
    }
}
