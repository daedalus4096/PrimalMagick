package com.verdantartifice.primalmagick.common.settings;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.util.EnumUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import org.jetbrains.annotations.NotNull;

import java.util.function.IntFunction;

/**
 * A collection of whiteboard-related settings meant to be tracked per-player.
 *
 * @param tooltipDisplay the current whiteboard tooltip display mode for the player
 */
public record WhiteboardSettings(@NotNull TooltipDisplay tooltipDisplay) {
    public static final Codec<WhiteboardSettings> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            TooltipDisplay.CODEC.fieldOf("tooltipDisplay").forGetter(WhiteboardSettings::tooltipDisplay)
        ).apply(instance, WhiteboardSettings::new));

    public static final StreamCodec<ByteBuf, WhiteboardSettings> STREAM_CODEC = StreamCodec.composite(
            TooltipDisplay.STREAM_CODEC, WhiteboardSettings::tooltipDisplay,
            WhiteboardSettings::new);

    public WhiteboardSettings withTooltipDisplay(@NotNull TooltipDisplay tooltipDisplay) {
        return new WhiteboardSettings(tooltipDisplay);
    }

    public WhiteboardSettings withNextTooltipDisplay() {
        return this.withTooltipDisplay(EnumUtils.cycleEnum(TooltipDisplay.class, this.tooltipDisplay));
    }

    public enum TooltipDisplay implements StringRepresentable {
        DEFAULT(0, "default"),
        REQUIRE_SNEAKING(1, "require_sneaking"),
        NEVER(2, "never"),
        ALWAYS(3, "always");

        private static final IntFunction<TooltipDisplay> BY_ID = ByIdMap.continuous(TooltipDisplay::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
        public static final Codec<TooltipDisplay> CODEC = StringRepresentable.fromValues(TooltipDisplay::values);
        public static final StreamCodec<ByteBuf, TooltipDisplay> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, TooltipDisplay::getId);

        TooltipDisplay(int id, String name) {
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
    }
}
