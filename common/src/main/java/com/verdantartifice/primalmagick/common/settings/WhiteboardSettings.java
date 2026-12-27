package com.verdantartifice.primalmagick.common.settings;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.entities.misc.WhiteboardEntity;
import com.verdantartifice.primalmagick.common.util.EnumUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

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

    public static final WhiteboardSettings DEFAULT = new WhiteboardSettings(TooltipDisplay.DEFAULT);

    public WhiteboardSettings(@NotNull WhiteboardSettings other) {
        this(other.tooltipDisplay);
    }

    public WhiteboardSettings withTooltipDisplay(@NotNull TooltipDisplay tooltipDisplay) {
        return new WhiteboardSettings(tooltipDisplay);
    }

    public WhiteboardSettings withNextTooltipDisplay() {
        return this.withTooltipDisplay(EnumUtils.cycleEnum(TooltipDisplay.class, this.tooltipDisplay));
    }

    public enum TooltipDisplay implements StringRepresentable {
        /**
         * Show the whiteboard tooltip if the player is looking at the whiteboard and within interaction range
         */
        DEFAULT(0, "default"),
        /**
         * As default, but also require that the player be sneaking to show the whiteboard tooltip.
         */
        REQUIRE_SNEAKING(1, "require_sneaking"),
        /**
         * Never show the whiteboard tooltip to the player.
         */
        NEVER(2, "never"),
        /**
         * Always show the whiteboard tooltip to the player.
         */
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

        public boolean shouldDisplay(@Nullable Player player, @Nullable HitResult hitResult, @NotNull WhiteboardEntity entity) {
            return switch (this) {
                case ALWAYS -> true;
                case NEVER -> false;
                case DEFAULT -> isStudyingBoard(hitResult, entity);
                case REQUIRE_SNEAKING -> player != null && player.isShiftKeyDown() && isStudyingBoard(hitResult, entity);
            };
        }

        private static boolean isStudyingBoard(@Nullable HitResult hitResult, @NotNull WhiteboardEntity entity) {
            return hitResult instanceof EntityHitResult ehr && ehr.getEntity() == entity;
        }

        @NotNull
        public Component getActivationMessage() {
            String key = String.join(".", "event", Constants.MOD_ID, "settings", "whiteboard", "tooltip_display", this.getSerializedName());
            return Component.translatable(key);
        }
    }
}
