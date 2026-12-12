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
    public static final ResourceKey<ConjurableEntity> CHICKEN = create(EntityType.CHICKEN);
    public static final ResourceKey<ConjurableEntity> COW = create(EntityType.COW);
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
        register(context, CHICKEN, ConjurableEntity.builder(EntityType.CHICKEN).weight(Terrain.LAND, 10).weight(Terrain.AIR, 2));
        register(context, COW, ConjurableEntity.builder(EntityType.COW).weight(Terrain.LAND, 10));
        register(context, TURTLE, ConjurableEntity.builder(EntityType.TURTLE).weight(Terrain.LAND, 5).weight(Terrain.WATER, 5));
    }
}
