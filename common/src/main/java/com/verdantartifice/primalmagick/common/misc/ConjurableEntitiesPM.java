package com.verdantartifice.primalmagick.common.misc;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.NotNull;

public class ConjurableEntitiesPM {
    public static ResourceKey<ConjurableEntity> create(@NotNull String namespace, @NotNull String name) {
        return ResourceKey.create(RegistryKeysPM.CONJURABLE_ENTITIES, Identifier.fromNamespaceAndPath(namespace, name));
    }

    public static ResourceKey<ConjurableEntity> create(@NotNull String name) {
        return create(Constants.MOD_ID, name);
    }

    private static void register(@NotNull BootstrapContext<ConjurableEntity> ctx, @NotNull ResourceKey<ConjurableEntity> key, @NotNull ConjurableEntity.Builder builder) {
        ctx.register(key, builder.build());
    }

    public static void bootstrap(@NotNull BootstrapContext<ConjurableEntity> context) {

    }
}
