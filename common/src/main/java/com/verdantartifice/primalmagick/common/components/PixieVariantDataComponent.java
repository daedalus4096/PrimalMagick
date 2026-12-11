package com.verdantartifice.primalmagick.common.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.entities.pixies.PixieRank;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.Sources;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import org.jetbrains.annotations.NotNull;

/**
 * Data component that describes a variant of pixie, in either item or entity form.
 *
 * @param rank the rank of pixie
 * @param source the source attunement of pixie
 * @param drained whether the pixie has been drained or not
 * @author Daedalus4096
 */
public record PixieVariantDataComponent(@NotNull PixieRank rank, @NotNull Source source, boolean drained) {
    public static final Codec<PixieVariantDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            PixieRank.CODEC.fieldOf("rank").forGetter(PixieVariantDataComponent::rank),
            Source.CODEC.fieldOf("source").forGetter(PixieVariantDataComponent::source),
            Codec.BOOL.optionalFieldOf("drained", false).forGetter(PixieVariantDataComponent::drained)
        ).apply(instance, PixieVariantDataComponent::new));
    public static final StreamCodec<ByteBuf, PixieVariantDataComponent> STREAM_CODEC = StreamCodec.composite(
            PixieRank.STREAM_CODEC, PixieVariantDataComponent::rank,
            Source.STREAM_CODEC, PixieVariantDataComponent::source,
            ByteBufCodecs.BOOL, PixieVariantDataComponent::drained,
            PixieVariantDataComponent::new);

    public static final PixieVariantDataComponent DEFAULT = new PixieVariantDataComponent(PixieRank.BASIC, Sources.EARTH);

    public PixieVariantDataComponent(@NotNull PixieRank rank, @NotNull Source source) {
        this(rank, source, false);
    }

    public PixieVariantDataComponent withDrained(boolean drained) {
        return new PixieVariantDataComponent(this.rank, this.source, drained);
    }
}
