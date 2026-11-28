package com.verdantartifice.primalmagick.common.wands;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

import java.util.function.IntFunction;

/**
 * Identifies how a modular wand's composition translates into a final product.
 */
public enum CompositionType implements StringRepresentable {
    WAND(0, "wand"),
    STAFF(1, "staff");

    private static final IntFunction<CompositionType> BY_ID = ByIdMap.continuous(CompositionType::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
    public static final Codec<CompositionType> CODEC = StringRepresentable.fromValues(CompositionType::values);
    public static final StreamCodec<ByteBuf, CompositionType> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, CompositionType::getId);

    private final int id;
    private final String name;

    CompositionType(int id, String name) {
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
