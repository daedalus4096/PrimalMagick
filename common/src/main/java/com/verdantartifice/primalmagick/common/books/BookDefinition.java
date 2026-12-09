package com.verdantartifice.primalmagick.common.books;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import net.minecraft.core.Holder;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.RegistryFixedCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.util.StringUtil;
import org.jetbrains.annotations.NotNull;

/**
 * Definition for a mod static book.
 * 
 * @author Daedalus4096
 */
public record BookDefinition(@NotNull Identifier bookId, @NotNull String titleKey, @NotNull String authorKey) {
    public static final Codec<BookDefinition> DIRECT_CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Identifier.CODEC.fieldOf("bookId").forGetter(BookDefinition::bookId),
            Codec.STRING.fieldOf("titleKey").forGetter(BookDefinition::titleKey),
            Codec.STRING.fieldOf("authorKey").forGetter(BookDefinition::authorKey)
        ).apply(instance, BookDefinition::new));
    public static final Codec<BookDefinition> NETWORK_CODEC = DIRECT_CODEC; // TODO Modify if some book data is not necessary on the client
    
    public static final Codec<Holder<BookDefinition>> HOLDER_CODEC = RegistryFixedCodec.create(RegistryKeysPM.BOOKS);
    public static final StreamCodec<RegistryFriendlyByteBuf, Holder<BookDefinition>> STREAM_CODEC = ByteBufCodecs.holderRegistry(RegistryKeysPM.BOOKS);

    public BookDefinition {
        if (StringUtil.isNullOrEmpty(titleKey)) {
            throw new IllegalArgumentException("Title key must be specified for book definition");
        }
        if (StringUtil.isNullOrEmpty(authorKey)) {
            throw new IllegalArgumentException("Author key must be specified for book definition");
        }
    }

    public BookDefinition(Identifier bookId) {
        this(bookId, defaultTranslationKey(bookId, "title"), defaultTranslationKey(bookId, "author"));
    }

    private static String defaultTranslationKey(Identifier bookId, String attrName) {
        return String.join(".", "written_book", bookId.getNamespace(), bookId.getPath().replace('/', '.'), attrName);
    }

    public MutableComponent title() {
        return Component.translatable(this.titleKey);
    }

    public MutableComponent author() {
        return Component.translatable(this.authorKey);
    }
}
