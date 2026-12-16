package com.verdantartifice.primalmagick.common.misc;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.ByIdMap;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;

import java.util.EnumMap;
import java.util.Map;
import java.util.function.IntFunction;

/**
 * Record for a datapack entry defining an entity that can be conjured with the Conjure Animal spell payload. Includes
 * which terrain types are supported for the entity and the relative selection weight for each.
 *
 * @param entityType the type of entity to be conjured
 * @param weights the selection weight for the entity for each supported terrain type
 * @author Daedalus4096
 */
public record ConjurableEntity(@NotNull EntityType<?> entityType, @NotNull Map<Terrain, Double> weights) {
    public static final Codec<ConjurableEntity> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            EntityType.CODEC.fieldOf("entityType").forGetter(ConjurableEntity::entityType),
            Codec.simpleMap(Terrain.CODEC, Codec.DOUBLE, StringRepresentable.keys(Terrain.values())).fieldOf("weights").forGetter(ConjurableEntity::weights)
        ).apply(instance, ConjurableEntity::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, ConjurableEntity> STREAM_CODEC = StreamCodec.composite(
            EntityType.STREAM_CODEC, ConjurableEntity::entityType,
            ByteBufCodecs.map(_ -> new EnumMap<>(Terrain.class), Terrain.STREAM_CODEC, ByteBufCodecs.DOUBLE), ConjurableEntity::weights,
            ConjurableEntity::new);

    public double getWeight(Terrain terrain) {
        return this.weights.getOrDefault(terrain, 0D);
    }

    public boolean isConjurableIn(Terrain terrain) {
        return this.getWeight(terrain) > 0D;
    }

    @NotNull
    public static Builder builder(@NotNull EntityType<?> entityType) {
        return new Builder(entityType);
    }

    public enum Terrain implements StringRepresentable {
        LAND(0, "land"),
        WATER(1, "water"),
        AIR(2, "air");

        private static final IntFunction<Terrain> BY_ID = ByIdMap.continuous(Terrain::getId, values(), ByIdMap.OutOfBoundsStrategy.ZERO);
        public static final Codec<Terrain> CODEC = StringRepresentable.fromValues(Terrain::values);
        public static final StreamCodec<ByteBuf, Terrain> STREAM_CODEC = ByteBufCodecs.idMapper(BY_ID, Terrain::getId);

        private final int id;
        private final String name;

        Terrain(int id, String name) {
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

    public static class Builder {
        private final EntityType<?> entityType;
        private final Map<Terrain, Double> weights = new EnumMap<>(Terrain.class);

        public Builder(@NotNull EntityType<?> entityType) {
            this.entityType = entityType;
        }

        @NotNull
        public Builder weight(@NotNull Terrain terrain, double weight) {
            this.weights.put(terrain, weight);
            return this;
        }

        @NotNull
        public ConjurableEntity build() {
            return new ConjurableEntity(this.entityType, this.weights);
        }
    }
}
