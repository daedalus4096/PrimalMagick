package com.verdantartifice.primalmagick.common.misc;

import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.util.WeightedRandomBag;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import org.jetbrains.annotations.NotNull;

import java.util.function.Function;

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
    public static final ResourceKey<ConjurableEntity> BEE = create(EntityType.BEE);
    public static final ResourceKey<ConjurableEntity> CAMEL = create(EntityType.CAMEL);
    public static final ResourceKey<ConjurableEntity> CAT = create(EntityType.CAT);
    public static final ResourceKey<ConjurableEntity> CHICKEN = create(EntityType.CHICKEN);
    public static final ResourceKey<ConjurableEntity> COD = create(EntityType.COD);
    public static final ResourceKey<ConjurableEntity> COW = create(EntityType.COW);
    public static final ResourceKey<ConjurableEntity> DOLPHIN = create(EntityType.DOLPHIN);
    public static final ResourceKey<ConjurableEntity> DONKEY = create(EntityType.DONKEY);
    public static final ResourceKey<ConjurableEntity> FOX = create(EntityType.FOX);
    public static final ResourceKey<ConjurableEntity> FROG = create(EntityType.FROG);
    public static final ResourceKey<ConjurableEntity> GLOW_SQUID = create(EntityType.GLOW_SQUID);
    public static final ResourceKey<ConjurableEntity> GOAT = create(EntityType.GOAT);
    public static final ResourceKey<ConjurableEntity> HORSE = create(EntityType.HORSE);
    public static final ResourceKey<ConjurableEntity> LLAMA = create(EntityType.LLAMA);
    public static final ResourceKey<ConjurableEntity> MOOSHROOM = create(EntityType.MOOSHROOM);
    public static final ResourceKey<ConjurableEntity> NAUTILUS = create(EntityType.NAUTILUS);
    public static final ResourceKey<ConjurableEntity> OCELOT = create(EntityType.OCELOT);
    public static final ResourceKey<ConjurableEntity> PANDA = create(EntityType.PANDA);
    public static final ResourceKey<ConjurableEntity> PARROT = create(EntityType.PARROT);
    public static final ResourceKey<ConjurableEntity> PIG = create(EntityType.PIG);
    public static final ResourceKey<ConjurableEntity> POLAR_BEAR = create(EntityType.POLAR_BEAR);
    public static final ResourceKey<ConjurableEntity> PUFFERFISH = create(EntityType.PUFFERFISH);
    public static final ResourceKey<ConjurableEntity> RABBIT = create(EntityType.RABBIT);
    public static final ResourceKey<ConjurableEntity> SALMON = create(EntityType.SALMON);
    public static final ResourceKey<ConjurableEntity> SHEEP = create(EntityType.SHEEP);
    public static final ResourceKey<ConjurableEntity> SQUID = create(EntityType.SQUID);
    public static final ResourceKey<ConjurableEntity> TROPICAL_FISH = create(EntityType.TROPICAL_FISH);
    public static final ResourceKey<ConjurableEntity> TURTLE = create(EntityType.TURTLE);
    public static final ResourceKey<ConjurableEntity> WOLF = create(EntityType.WOLF);

    @SuppressWarnings("deprecation")
    public static ResourceKey<ConjurableEntity> create(@NotNull EntityType<?> entityType) {
        return create(entityType.builtInRegistryHolder().key().identifier());
    }

    public static ResourceKey<ConjurableEntity> create(@NotNull Identifier id) {
        return ResourceKey.create(RegistryKeysPM.CONJURABLE_ENTITIES, id);
    }

    private static void register(@NotNull BootstrapContext<ConjurableEntity> ctx, @NotNull ResourceKey<ConjurableEntity> key, Function<EntityType<?>, ConjurableEntity.Builder> supplier) {
        ResourceKey<EntityType<?>> typeKey = ResourceKey.create(Registries.ENTITY_TYPE, key.identifier());
        Holder.Reference<EntityType<?>> typeHolder = ctx.lookup(Registries.ENTITY_TYPE).getOrThrow(typeKey);
        register(ctx, key, supplier.apply(typeHolder.value()));
    }

    private static void register(@NotNull BootstrapContext<ConjurableEntity> ctx, @NotNull ResourceKey<ConjurableEntity> key, @NotNull ConjurableEntity.Builder builder) {
        ctx.register(key, builder.build());
    }

    public static void bootstrap(@NotNull BootstrapContext<ConjurableEntity> context) {
        register(context, ARMADILLO, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 2));
        register(context, AXOLOTL, type -> ConjurableEntity.builder(type).weight(Terrain.WATER, 2));
        register(context, BAT, type -> ConjurableEntity.builder(type).weight(Terrain.AIR, 10));
        register(context, BEE, type -> ConjurableEntity.builder(type).weight(Terrain.AIR, 5));
        register(context, CAMEL, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 2));
        register(context, CAT, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 5));
        register(context, CHICKEN, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 10).weight(Terrain.AIR, 2));
        register(context, COD, type -> ConjurableEntity.builder(type).weight(Terrain.WATER, 10));
        register(context, COW, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 10));
        register(context, DOLPHIN, type -> ConjurableEntity.builder(type).weight(Terrain.WATER, 5));
        register(context, DONKEY, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 2));
        register(context, FROG, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 2).weight(Terrain.WATER, 5));
        register(context, FOX, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 5));
        register(context, GLOW_SQUID, type -> ConjurableEntity.builder(type).weight(Terrain.WATER, 2));
        register(context, GOAT, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 5));
        register(context, HORSE, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 2));
        register(context, LLAMA, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 2));
        register(context, MOOSHROOM, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 1));
        register(context, NAUTILUS, type -> ConjurableEntity.builder(type).weight(Terrain.WATER, 2));
        register(context, OCELOT, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 5));
        register(context, PANDA, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 1));
        register(context, PARROT, type -> ConjurableEntity.builder(type).weight(Terrain.AIR, 10));
        register(context, PIG, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 10));
        register(context, POLAR_BEAR, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 1));
        register(context, PUFFERFISH, type -> ConjurableEntity.builder(type).weight(Terrain.WATER, 10));
        register(context, RABBIT, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 5));
        register(context, SALMON, type -> ConjurableEntity.builder(type).weight(Terrain.WATER, 10));
        register(context, SHEEP, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 10));
        register(context, SQUID, type -> ConjurableEntity.builder(type).weight(Terrain.WATER, 5));
        register(context, TROPICAL_FISH, type -> ConjurableEntity.builder(type).weight(Terrain.WATER, 10));
        register(context, TURTLE, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 2).weight(Terrain.WATER, 5));
        register(context, WOLF, type -> ConjurableEntity.builder(type).weight(Terrain.LAND, 2));
    }

    @NotNull
    public static WeightedRandomBag<EntityType<?>> getEntitiesForTerrain(@NotNull HolderLookup.Provider registries, @NotNull ConjurableEntity.Terrain terrain) {
        WeightedRandomBag<EntityType<?>> retVal = new WeightedRandomBag<>();
        registries.lookupOrThrow(RegistryKeysPM.CONJURABLE_ENTITIES)
                .filterElements(c -> c.isConjurableIn(terrain))
                .listElements()
                .map(Holder.Reference::value)
                .forEach(c -> retVal.add(c.entityType(), c.getWeight(terrain)));
        return retVal;
    }
}
