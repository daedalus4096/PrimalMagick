package com.verdantartifice.primalmagick.platform.registries;

import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.platform.services.registries.ILootItemFunctionRegistryService;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class LootItemFunctionRegistryServiceNeoforge extends AbstractRegistryServiceNeoforge<MapCodec<? extends LootItemFunction>> implements ILootItemFunctionRegistryService {
    private static final DeferredRegister<MapCodec<? extends LootItemFunction>> TYPES = DeferredRegister.create(Registries.LOOT_FUNCTION_TYPE, Constants.MOD_ID);

    @Override
    protected Supplier<DeferredRegister<MapCodec<? extends LootItemFunction>>> getDeferredRegisterSupplier() {
        return () -> TYPES;
    }

    @Override
    protected Registry<MapCodec<? extends LootItemFunction>> getRegistry() {
        return BuiltInRegistries.LOOT_FUNCTION_TYPE;
    }
}
