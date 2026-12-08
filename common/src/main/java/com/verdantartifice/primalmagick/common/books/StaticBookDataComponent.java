package com.verdantartifice.primalmagick.common.books;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.StringUtil;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.jetbrains.annotations.NotNull;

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

    public static final Codec<StaticBookDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            BookDefinition.HOLDER_CODEC.fieldOf("contents").forGetter(StaticBookDataComponent::contents),
            BookLanguage.HOLDER_CODEC.fieldOf("language").forGetter(StaticBookDataComponent::language),
            Codec.INT.fieldOf("generation").forGetter(StaticBookDataComponent::generation),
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
        // TODO Stub
    }
}
