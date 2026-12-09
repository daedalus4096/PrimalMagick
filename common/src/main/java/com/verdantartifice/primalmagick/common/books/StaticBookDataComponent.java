package com.verdantartifice.primalmagick.common.books;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.client.util.ClientUtils;
import com.verdantartifice.primalmagick.common.items.books.StaticBookItem;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.ChatFormatting;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringUtil;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.jetbrains.annotations.NotNull;

import java.text.DecimalFormat;
import java.util.Optional;
import java.util.function.Consumer;

/**
 * Data component for a readable book populated by static, localized text rather than carrying
 * it all around in NBT for every copy.
 *
 * @author Daedalus4096
 */
public record StaticBookDataComponent(@NotNull Holder<BookDefinition> contents, @NotNull Holder<BookLanguage> language, int generation,
                                      @NotNull Optional<String> authorOverride, @NotNull Optional<Integer> translatedComprehension) implements TooltipProvider {
    public static final int MIN_GENERATION = 0;
    public static final int MAX_GENERATION = 2;
    private static final DecimalFormat COMPREHENSION_FORMATTER = new DecimalFormat("###.#");

    public static final Codec<StaticBookDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BookDefinition.HOLDER_CODEC.fieldOf("contents").forGetter(StaticBookDataComponent::contents),
            BookLanguage.HOLDER_CODEC.fieldOf("language").forGetter(StaticBookDataComponent::language),
            Codec.INT.optionalFieldOf("generation", MIN_GENERATION).forGetter(StaticBookDataComponent::generation),
            Codec.STRING.optionalFieldOf("authorOverride").forGetter(StaticBookDataComponent::authorOverride),
            Codec.INT.optionalFieldOf("translatedComprehension").forGetter(StaticBookDataComponent::translatedComprehension)
        ).apply(instance, StaticBookDataComponent::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, StaticBookDataComponent> STREAM_CODEC = StreamCodec.composite(
            BookDefinition.STREAM_CODEC, StaticBookDataComponent::contents,
            BookLanguage.STREAM_CODEC, StaticBookDataComponent::language,
            ByteBufCodecs.VAR_INT, StaticBookDataComponent::generation,
            ByteBufCodecs.optional(ByteBufCodecs.STRING_UTF8), StaticBookDataComponent::authorOverride,
            ByteBufCodecs.optional(ByteBufCodecs.VAR_INT), StaticBookDataComponent::translatedComprehension,
            StaticBookDataComponent::new);

    public StaticBookDataComponent {
        if (generation < MIN_GENERATION || generation > MAX_GENERATION) {
            throw new IllegalArgumentException("Static book generation out of allowed range");
        }
        authorOverride.ifPresent(ao -> {
            if (StringUtil.isNullOrEmpty(ao)) {
                throw new IllegalArgumentException("Static book author override must be non-empty if present");
            }
        });
        translatedComprehension.ifPresent(comp -> {
            if (comp < 0) {
                throw new IllegalArgumentException("Static book translated comprehension must be non-negative if present");
            }
        });
    }

    public StaticBookDataComponent(@NotNull Holder<BookDefinition> contents, @NotNull Holder<BookLanguage> language) {
        this(contents, language, MIN_GENERATION, Optional.empty(), Optional.empty());
    }

    public static StaticBookDataComponent empty(HolderGetter.Provider registries) {
        Holder<BookDefinition> defaultContents = registries.lookupOrThrow(RegistryKeysPM.BOOKS).getOrThrow(BooksPM.TEST_BOOK);
        Holder<BookLanguage> defaultLanguage = registries.lookupOrThrow(RegistryKeysPM.BOOK_LANGUAGES).getOrThrow(BookLanguagesPM.DEFAULT);
        return new StaticBookDataComponent(defaultContents, defaultLanguage);
    }

    public Component authorText() {
        return this.authorOverride.map(Component::literal)
                .orElseGet(() -> this.contents.unwrapKey()
                        .map(StaticBookItem::getAuthorFromBookId)
                        .orElse(Component.translatable("tooltip.primalmagick.written_book.author.unknown")));
    }

    public BookView view() {
        Player player = Services.PLATFORM.isClientDist() ? ClientUtils.getCurrentPlayer() : null;
        int playerComprehension = player != null ? LinguisticsManager.getComprehension(player, this.language) : 0;
        int comprehension = Math.max(playerComprehension, this.translatedComprehension.orElse(0));
        return new BookView(Either.left(this.contents), this.language, comprehension);
    }

    /**
     * Creates a copy of this component with its generation value incremented by one, if it can still be copied.
     *
     * @return a new generation of component, or the original if copying is not possible
     */
    public StaticBookDataComponent copyBook() {
        if (this.generation >= MAX_GENERATION) {
            return this;
        } else {
            return this.withGeneration(this.generation + 1);
        }
    }

    public StaticBookDataComponent transcribe(int playerComprehension) {
        if (this.generation >= MAX_GENERATION) {
            return this;
        } else {
            StaticBookDataComponent retVal = this.withGeneration(this.generation + 1);
            int maxComprehension = Math.max(playerComprehension, this.translatedComprehension.orElse(0));
            if (maxComprehension > 0) {
                retVal = retVal.withTranslatedComprehension(maxComprehension);
            }
            return retVal;
        }
    }

    public StaticBookDataComponent withContents(@NotNull Holder<BookDefinition> contents) {
        return new StaticBookDataComponent(contents, this.language, this.generation, this.authorOverride, this.translatedComprehension);
    }

    public StaticBookDataComponent withLanguage(@NotNull Holder<BookLanguage> language) {
        return new StaticBookDataComponent(this.contents, language, this.generation, this.authorOverride, this.translatedComprehension);
    }

    public StaticBookDataComponent withGeneration(int generation) {
        return new StaticBookDataComponent(this.contents, this.language, generation, this.authorOverride, this.translatedComprehension);
    }

    public StaticBookDataComponent withAuthorOverride(@NotNull String override) {
        return new StaticBookDataComponent(this.contents, this.language, this.generation, Optional.of(override), this.translatedComprehension);
    }

    public StaticBookDataComponent withTranslatedComprehension(int comprehension) {
        return new StaticBookDataComponent(this.contents, this.language, this.generation, this.authorOverride, Optional.of(comprehension));
    }

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer,
                             @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        if (Services.PLATFORM.isClientDist()) {
            Component authorText = BookHelper.getAuthorText(this.view(), this.authorText());
            consumer.accept(Component.translatable("book.byAuthor", authorText).withStyle(ChatFormatting.GRAY));
        }
        consumer.accept(Component.translatable("tooltip.primalmagick.written_language.header", this.language.value().getName()).withStyle(ChatFormatting.GRAY));
        consumer.accept(Component.translatable("book.generation." + this.generation).withStyle(ChatFormatting.GRAY));
        if (Services.PLATFORM.isClientDist() && this.language.value().isComplex()) {
            Player player = ClientUtils.getCurrentPlayer();
            double percentage = BookHelper.getBookComprehension(this.view());
            consumer.accept(Component.translatable("tooltip.primalmagick.written_language.comprehension", COMPREHENSION_FORMATTER.format(100 * percentage)).withStyle(ChatFormatting.GRAY));
            if (this.translatedComprehension.isPresent()) {
                if (this.translatedComprehension.get() >= this.language.value().complexity()) {
                    consumer.accept(Component.translatable("tooltip.primalmagick.written_language.translated.full").withStyle(ChatFormatting.DARK_AQUA));
                } else if (this.translatedComprehension.get() > 0) {
                    consumer.accept(Component.translatable("tooltip.primalmagick.written_language.translated.partial").withStyle(ChatFormatting.DARK_AQUA));
                }
            }

            int timesStudied = LinguisticsManager.getTimesStudied(player, this.contents, this.language);
            if (timesStudied > 0) {
                consumer.accept(Component.translatable("tooltip.primalmagick.written_language.times_studied", timesStudied).withStyle(ChatFormatting.DARK_AQUA));
            }
        }
    }
}
