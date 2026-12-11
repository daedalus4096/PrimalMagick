package com.verdantartifice.primalmagick.common.entities.pixies;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

import java.util.function.IntFunction;

public enum PixieRank implements StringRepresentable {
    BASIC(0, "basic"),
    GRAND(1, "grand"),
    MAJESTIC(2, "majestic");

    public static final PixieRank DEFAULT = BASIC;
    private static final IntFunction<PixieRank> BY_ID = ByIdMap.continuous(PixieRank::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final Codec<PixieRank> CODEC = StringRepresentable.fromValues(PixieRank::values);
    public static final StreamCodec<ByteBuf, PixieRank> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, PixieRank::getId);

    PixieRank(int id, @NotNull String name) {
        this.id = id;
        this.name = name;
    }

    private final int id;
    private final String name;

    public int getId() {
        return this.id;
    }

    @Override
    @NotNull
    public String getSerializedName() {
        return this.name;
    }

    public static PixieRank byId(int id) {
        return BY_ID.apply(id);
    }
}
