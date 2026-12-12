package com.verdantartifice.primalmagick.common.misc;

import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;

import static com.verdantartifice.primalmagick.common.misc.ConjurableEntity.Terrain;

/**
 * Datapack registry for the mod's definitions of conjurable entities.
 *
 * @author Daedalus4096
 */
public class ConjurableEntities {
    public static final ResourceKey<ConjurableEntity> ARMADILLO = create(EntityType.ARMADILLO);
    public static final ResourceKey<ConjurableEntity> AXOLOTL = create(EntityType.AXOLOTL);
    public static final ResourceKey<ConjurableEntity> BAT = create(EntityType.BAT);
    public static final ResourceKey<ConjurableEntity> CAT = create(EntityType.CAT);
    public static final ResourceKey<ConjurableEntity> CHICKEN = create(EntityType.CHICKEN);
    public static final ResourceKey<ConjurableEntity> COD = create(EntityType.COD);
    public static final ResourceKey<ConjurableEntity> COW = create(EntityType.COW);
    public static final ResourceKey<ConjurableEntity> DONKEY = create(EntityType.DONKEY);
    public static final ResourceKey<ConjurableEntity> FOX = create(EntityType.FOX);
    public static final ResourceKey<ConjurableEntity> GLOW_SQUID = create(EntityType.GLOW_SQUID);
    public static final ResourceKey<ConjurableEntity> GOAT = create(EntityType.GOAT);
    public static final ResourceKey<ConjurableEntity> HORSE = create(EntityType.HORSE);
    public static final ResourceKey<ConjurableEntity> MOOSHROOM = create(EntityType.MOOSHROOM);
    public static final ResourceKey<ConjurableEntity> OCELOT = create(EntityType.OCELOT);
    public static final ResourceKey<ConjurableEntity> PARROT = create(EntityType.PARROT);
    public static final ResourceKey<ConjurableEntity> PIG = create(EntityType.PIG);
    public static final ResourceKey<ConjurableEntity> PUFFERFISH = create(EntityType.PUFFERFISH);
    public static final ResourceKey<ConjurableEntity> RABBIT = create(EntityType.RABBIT);
    public static final ResourceKey<ConjurableEntity> SALMON = create(EntityType.SALMON);
    public static final ResourceKey<ConjurableEntity> SHEEP = create(EntityType.SHEEP);
    public static final ResourceKey<ConjurableEntity> SQUID = create(EntityType.SQUID);
    public static final ResourceKey<ConjurableEntity> TROPICAL_FISH = create(EntityType.TROPICAL_FISH);
    public static final ResourceKey<ConjurableEntity> TURTLE = create(EntityType.TURTLE);

    @SuppressWarnings("deprecation")
    public static ResourceKey<ConjurableEntity> create(@NotNull EntityType<?> entityType) {
        return create(entityType.builtInRegistryHolder().key().identifier());
    }

    public static ResourceKey<ConjurableEntity> create(@NotNull Identifier id) {
        return ResourceKey.create(RegistryKeysPM.CONJURABLE_ENTITIES, id);
    }

    private static void register(@NotNull BootstrapContext<ConjurableEntity> ctx, @NotNull ResourceKey<ConjurableEntity> key, @NotNull ConjurableEntity.Builder builder) {
        ctx.register(key, builder.build());
    }

    public static void bootstrap(@NotNull BootstrapContext<ConjurableEntity> context) {
        register(context, ARMADILLO, ConjurableEntity.builder(EntityType.ARMADILLO).weight(Terrain.LAND, 2));
        register(context, AXOLOTL, ConjurableEntity.builder(EntityType.AXOLOTL).weight(Terrain.WATER, 2));
        register(context, BAT, ConjurableEntity.builder(EntityType.BAT).weight(Terrain.AIR, 10));
        register(context, CAT, ConjurableEntity.builder(EntityType.CAT).weight(Terrain.LAND, 5));
        register(context, CHICKEN, ConjurableEntity.builder(EntityType.CHICKEN).weight(Terrain.LAND, 10).weight(Terrain.AIR, 2));
        register(context, COD, ConjurableEntity.builder(EntityType.COD).weight(Terrain.WATER, 10));
        register(context, COW, ConjurableEntity.builder(EntityType.COW).weight(Terrain.LAND, 10));
        register(context, DONKEY, ConjurableEntity.builder(EntityType.DONKEY).weight(Terrain.LAND, 2));
        register(context, FOX, ConjurableEntity.builder(EntityType.FOX).weight(Terrain.LAND, 5));
        register(context, GLOW_SQUID, ConjurableEntity.builder(EntityType.GLOW_SQUID).weight(Terrain.WATER, 2));
        register(context, GOAT, ConjurableEntity.builder(EntityType.GOAT).weight(Terrain.LAND, 5));
        register(context, HORSE, ConjurableEntity.builder(EntityType.HORSE).weight(Terrain.LAND, 2));
        register(context, MOOSHROOM, ConjurableEntity.builder(EntityType.MOOSHROOM).weight(Terrain.LAND, 1));
        register(context, OCELOT, ConjurableEntity.builder(EntityType.OCELOT).weight(Terrain.LAND, 5));
        register(context, PARROT, ConjurableEntity.builder(EntityType.PARROT).weight(Terrain.AIR, 10));
        register(context, PIG, ConjurableEntity.builder(EntityType.PIG).weight(Terrain.LAND, 10));
        register(context, PUFFERFISH, ConjurableEntity.builder(EntityType.PUFFERFISH).weight(Terrain.WATER, 10));
        register(context, RABBIT, ConjurableEntity.builder(EntityType.RABBIT).weight(Terrain.LAND, 5));
        register(context, SALMON, ConjurableEntity.builder(EntityType.SALMON).weight(Terrain.WATER, 10));
        register(context, SHEEP, ConjurableEntity.builder(EntityType.SHEEP).weight(Terrain.LAND, 10));
        register(context, SQUID, ConjurableEntity.builder(EntityType.SQUID).weight(Terrain.WATER, 5));
        register(context, TROPICAL_FISH, ConjurableEntity.builder(EntityType.TROPICAL_FISH).weight(Terrain.WATER, 10));
        register(context, TURTLE, ConjurableEntity.builder(EntityType.TURTLE).weight(Terrain.LAND, 5).weight(Terrain.WATER, 5));
    }
}
