package com.verdantartifice.primalmagick.common.research.topics;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.books.BookLanguage;
import com.verdantartifice.primalmagick.common.misc.IconDefinition;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.Optional;

/**
 * Research topic that points to a linguistics entry in the Grimoire.
 * 
 * @author Daedalus4096
 */
public class LanguageResearchTopic extends AbstractResearchTopic<LanguageResearchTopic> {
    public static final MapCodec<LanguageResearchTopic> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ResourceKey.codec(RegistryKeysPM.BOOK_LANGUAGES).fieldOf("language").forGetter(LanguageResearchTopic::getLanguage),
            Codec.INT.fieldOf("page").forGetter(LanguageResearchTopic::getPage),
            IconDefinition.CODEC.optionalFieldOf("icon").forGetter(LanguageResearchTopic::getIconDefinition)
        ).apply(instance, LanguageResearchTopic::new));
    
    public static final StreamCodec<ByteBuf, LanguageResearchTopic> STREAM_CODEC = StreamCodec.composite(
            ResourceKey.streamCodec(RegistryKeysPM.BOOK_LANGUAGES), LanguageResearchTopic::getLanguage,
            ByteBufCodecs.VAR_INT, LanguageResearchTopic::getPage,
            IconDefinition.STREAM_CODEC.apply(ByteBufCodecs::optional), LanguageResearchTopic::getIconDefinition,
            LanguageResearchTopic::new);
    
    protected final ResourceKey<BookLanguage> language;
    
    public LanguageResearchTopic(ResourceKey<BookLanguage> language, int page, @NotNull RegistryAccess registries) {
        super(page, registries.lookupOrThrow(RegistryKeysPM.BOOK_LANGUAGES).get(language).flatMap(h -> Optional.of(IconDefinition.of(h.value().getGlyphSprite().withPrefix("textures/gui/sprites/").withSuffix(".png")))));
        this.language = language;
    }

    protected LanguageResearchTopic(ResourceKey<BookLanguage> language, int page, Optional<IconDefinition> iconDefinitionOpt) {
        super(page, iconDefinitionOpt);
        this.language = language;
    }
    
    public ResourceKey<BookLanguage> getLanguage() {
        return this.language;
    }

    @Override
    public ResearchTopicType<LanguageResearchTopic> getType() {
        return ResearchTopicTypesPM.LANGUAGE.get();
    }

    @Override
    public LanguageResearchTopic withPage(int newPage) {
        return new LanguageResearchTopic(this.language, newPage, this.iconDefinitionOpt);
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof LanguageResearchTopic that)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(language, that.language);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), language);
    }
}
