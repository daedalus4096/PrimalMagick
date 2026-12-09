package com.verdantartifice.primalmagick.platform.services.registries;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.storage.loot.functions.LootItemFunction;

public interface ILootItemFunctionRegistryService extends IRegistryService<MapCodec<? extends LootItemFunction>> {
}
