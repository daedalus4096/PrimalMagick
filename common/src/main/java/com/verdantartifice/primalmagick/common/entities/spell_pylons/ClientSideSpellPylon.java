package com.verdantartifice.primalmagick.common.entities.spell_pylons;

import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

public class ClientSideSpellPylon implements ISpellPylon {
    private final Player source;

    public ClientSideSpellPylon(@NotNull Player source) {
        this.source = source;
    }
}
