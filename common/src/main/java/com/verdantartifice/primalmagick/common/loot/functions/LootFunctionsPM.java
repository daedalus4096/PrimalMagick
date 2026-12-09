package com.verdantartifice.primalmagick.common.loot.functions;

import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.common.registries.IRegistryItem;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;

public class LootFunctionsPM {
    public static void init() {
        // Pass the service initialization through this class so it gets class loaded and fields registered
        Services.LOOT_ITEM_FUNCTION_REGISTRY.init();
    }

    public static final IRegistryItem<MapCodec<? extends LootItemFunction>, MapCodec<SetStaticBookContentsFunction>> SET_STATIC_BOOK_CONTENTS = register("set_static_book_contents", SetStaticBookContentsFunction.MAP_CODEC);
    public static final IRegistryItem<MapCodec<? extends LootItemFunction>, MapCodec<SetStaticBookLanguageFunction>> SET_STATIC_BOOK_LANGUAGE = register("set_static_book_language", SetStaticBookLanguageFunction.MAP_CODEC);

    private static <T extends LootItemFunction> IRegistryItem<MapCodec<? extends LootItemFunction>, MapCodec<T>> register(String name, MapCodec<T> codec) {
        return Services.LOOT_ITEM_FUNCTION_REGISTRY.register(name, () -> codec);
    }
}
