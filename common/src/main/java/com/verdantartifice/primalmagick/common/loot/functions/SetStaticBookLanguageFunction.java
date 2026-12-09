package com.verdantartifice.primalmagick.common.loot.functions;

import com.mojang.logging.LogUtils;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.books.BookLanguage;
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
public class SetStaticBookLanguageFunction extends LootItemConditionalFunction {
    public static final MapCodec<SetStaticBookLanguageFunction> MAP_CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            LootItemCondition.DIRECT_CODEC.listOf().optionalFieldOf("conditions", List.of()).forGetter(f -> f.predicates),
            ResourceKey.codec(RegistryKeysPM.BOOK_LANGUAGES).fieldOf("language").forGetter(f -> f.languageKey)
    ).apply(instance, SetStaticBookLanguageFunction::new));
    private static final Logger LOGGER = LogUtils.getLogger();

    private final ResourceKey<BookLanguage> languageKey;

    public SetStaticBookLanguageFunction(List<LootItemCondition> predicates, ResourceKey<BookLanguage> languageKey) {
        super(predicates);
        this.languageKey = languageKey;
    }

    @Override
    @NotNull
    public MapCodec<SetStaticBookLanguageFunction> codec() {
        return MAP_CODEC;
    }

    @Override
    @NotNull
    protected ItemStack run(@NotNull ItemStack itemStack, @NotNull LootContext lootContext) {
        lootContext.getResolver().lookupOrThrow(RegistryKeysPM.BOOK_LANGUAGES).get(this.languageKey).ifPresentOrElse(
                language -> itemStack.update(DataComponentsPM.STATIC_BOOK.get(), StaticBookDataComponent.empty(lootContext.getResolver()), c -> c.withLanguage(language)),
                () -> LOGGER.warn("Cannot find book language {} with which to set static book component data", this.languageKey));
        return itemStack;
    }

    @NotNull
    public static LootItemConditionalFunction.Builder<?> setLanguage(@NotNull ResourceKey<BookLanguage> languageKey) {
        return simpleBuilder(conditions -> new SetStaticBookLanguageFunction(conditions, languageKey));
    }
}
