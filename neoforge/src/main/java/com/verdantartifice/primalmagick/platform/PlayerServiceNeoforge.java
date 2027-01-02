package com.verdantartifice.primalmagick.platform;

import com.verdantartifice.primalmagick.platform.services.IPlayerService;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;

import java.util.OptionalInt;
import java.util.UUID;

public class PlayerServiceNeoforge implements IPlayerService {
    @Override
    public OptionalInt openMenu(ServerPlayer player, MenuProvider provider, BlockPos pos) {
        return player.openMenu(provider, buf -> buf.writeBlockPos(pos));
    }

    @Override
    public OptionalInt openMenu(ServerPlayer player, MenuProvider provider, UUID entityUuid) {
        return player.openMenu(provider, buf -> buf.writeUUID(entityUuid));
    }
}
