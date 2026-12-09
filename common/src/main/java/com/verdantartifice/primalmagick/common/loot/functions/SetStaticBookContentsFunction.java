package com.verdantartifice.primalmagick.common.loot.functions;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.books.BookDefinition;
import com.verdantartifice.primalmagick.common.books.StaticBookDataComponent;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.functions.LootItemConditionalFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemCondition;
import org.jetbrains.annotations.NotNull;
import org.slf4j.Logger;

import java.util.List;

/**
 * Loot function for partially updating the static book component of an item stack. Used for ancient library loot generation.
 *
 * @author Daedalus4096
 */
public class SetStaticBookContentsFunction extends LootItemConditionalFunction {
    public static final MapCodec<SetStaticBookContentsFunction> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            LootItemCondition.DIRECT_CODEC.listOf().optionalFieldOf("conditions", List.of()).forGetter(f -> f.predicates),
            ResourceKey.codec(RegistryKeysPM.BOOKS).fieldOf("contents").forGetter(f -> f.contentsKey)
    ).apply(instance, SetStaticBookContentsFunction::new));
    private static final Logger LOGGER = LogUtils.getLogger();

    private final ResourceKey<BookDefinition> contentsKey;

    public SetStaticBookContentsFunction(List<LootItemCondition> predicates, ResourceKey<BookDefinition> contentsKey) {
        super(predicates);
        this.contentsKey = contentsKey;
    }

    @Override
    @NotNull
    public MapCodec<SetStaticBookContentsFunction> codec() {
        return MAP_CODEC;
    }

    @Override
    @NotNull
    protected ItemStack run(@NotNull ItemStack itemStack, @NotNull LootContext lootContext) {
        lootContext.getResolver().lookupOrThrow(RegistryKeysPM.BOOKS).get(this.contentsKey).ifPresentOrElse(
                contents -> itemStack.update(DataComponentsPM.STATIC_BOOK.get(), StaticBookDataComponent.empty(lootContext.getResolver()), c -> c.withContents(contents)),
                () -> LOGGER.warn("Cannot find book definition {} with which to set static book component data", this.contentsKey));
        return itemStack;
    }

    @NotNull
    public static LootItemConditionalFunction.Builder<?> setContents(@NotNull ResourceKey<BookDefinition> contentsKey) {
        return simpleBuilder(conditions -> new SetStaticBookContentsFunction(conditions, contentsKey));
    }
}
