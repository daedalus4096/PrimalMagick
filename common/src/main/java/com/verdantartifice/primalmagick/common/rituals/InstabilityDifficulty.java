package com.verdantartifice.primalmagick.common.rituals;

import io.netty.buffer.ByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.Difficulty;
import net.minecraft.world.level.LevelAccessor;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.function.IntFunction;

public enum InstabilityDifficulty implements StringRepresentable {
    SCALING(0, "scaling", 1F),
    STABLE(1, "stable", 0),
    FORGIVING(2, "forgiving", 0.5F),
    DEFAULT(3, "default", 1F),
    UNFORGIVING(4, "unforgiving", 1.5F);

    public static final StringRepresentable.EnumCodec<InstabilityDifficulty> CODEC = StringRepresentable.fromEnum(InstabilityDifficulty::values);
    private static final IntFunction<InstabilityDifficulty> BY_ID = ByIdMap.continuous(InstabilityDifficulty::getId, values(), ByIdMap.OutOfBoundsStrategy.WRAP);
    public static final StreamCodec<ByteBuf, InstabilityDifficulty> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, InstabilityDifficulty::getId);
    private final int id;
    private final String name;
    private final float modifier;

    InstabilityDifficulty(int id, String name, float modifier) {
        this.id = id;
        this.name = name;
        this.modifier = modifier;
    }

    public float getModifiedDelta(float delta, @Nullable LevelAccessor level) {
        return delta < 0 ? delta * this.getModifier(level) : delta;
    }

    private float getModifier(@Nullable LevelAccessor level) {
        if (this == SCALING && level != null) {
            return getInstabilityForLevelDifficulty(level.getDifficulty()).modifier;
        } else {
            return this.modifier;
        }
    }

    private static InstabilityDifficulty getInstabilityForLevelDifficulty(@NotNull Difficulty difficulty) {
        return switch (difficulty) {
            case PEACEFUL -> STABLE;
            case EASY -> FORGIVING;
            case NORMAL -> DEFAULT;
            case HARD -> UNFORGIVING;
        };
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
