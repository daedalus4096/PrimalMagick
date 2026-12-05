package com.verdantartifice.primalmagick.common.mana;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

import java.util.function.IntFunction;

public enum TooltipStyle implements StringRepresentable {
    BASIC(0, "basic"),
    WAND(1, "wand"),
    MANA_ORB(2, "mana_orb");

    private static final IntFunction<TooltipStyle> BY_ID = ByIdMap.continuous(TooltipStyle::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final Codec<TooltipStyle> CODEC = StringRepresentable.fromValues(TooltipStyle::values);
    public static final StreamCodec<ByteBuf, TooltipStyle> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, TooltipStyle::getId);

    private final int id;
    private final String name;

    TooltipStyle(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return this.id;
    }

    @Override
    @NotNull
    public String getSerializedName() {
        return this.name;
    }
}
