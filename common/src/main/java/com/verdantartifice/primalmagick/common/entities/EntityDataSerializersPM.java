package com.verdantartifice.primalmagick.common.entities;

import com.verdantartifice.primalmagick.common.components.PixieVariantDataComponent;
import com.verdantartifice.primalmagick.common.components.WhiteboardDataComponent;
import com.verdantartifice.primalmagick.common.mana.ManaStorageDataComponent;
import com.verdantartifice.primalmagick.common.registries.IRegistryItem;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.core.UUIDUtil;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.syncher.EntityDataSerializer;

import java.util.Optional;
import java.util.UUID;

public class EntityDataSerializersPM {
    public static void init() {
        // Pass the service initialization through this class so it gets class loaded and fields registered
        Services.ENTITY_DATA_SERIALIZERS_REGISTRY.init();
    }

    public static final IRegistryItem<EntityDataSerializer<?>, EntityDataSerializer<Optional<UUID>>> OPTIONAL_UUID = register("optional_uuid", EntityDataSerializer.forValueType(UUIDUtil.STREAM_CODEC.apply(ByteBufCodecs::optional)));
    public static final IRegistryItem<EntityDataSerializer<?>, EntityDataSerializer<PixieVariantDataComponent>> PIXIE_VARIANT = register("pixie_variant", EntityDataSerializer.forValueType(PixieVariantDataComponent.STREAM_CODEC));
    public static final IRegistryItem<EntityDataSerializer<?>, EntityDataSerializer<WhiteboardDataComponent>> WHITEBOARD_DATA = register("whiteboard_data", EntityDataSerializer.forValueType(WhiteboardDataComponent.streamCodec()));
    public static final IRegistryItem<EntityDataSerializer<?>, EntityDataSerializer<ManaStorageDataComponent>> MANA_STORAGE = register("mana_storage", EntityDataSerializer.forValueType(ManaStorageDataComponent.STREAM_CODEC));
    public static final IRegistryItem<EntityDataSerializer<?>, EntityDataSerializer<Optional<SpellPackage>>> OPTIONAL_SPELL_PACKAGE = register("optional_spell_package", EntityDataSerializer.forValueType(SpellPackage.streamCodec().apply(ByteBufCodecs::optional)));

    private static <T> IRegistryItem<EntityDataSerializer<?>, EntityDataSerializer<T>> register(String id, EntityDataSerializer<T> serializer) {
        return Services.ENTITY_DATA_SERIALIZERS_REGISTRY.register(id, () -> serializer);
    }
}
