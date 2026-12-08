package com.verdantartifice.primalmagick.common.items.books;

import com.mojang.datafixers.util.Either;
import com.verdantartifice.primalmagick.client.util.ClientUtils;
import com.verdantartifice.primalmagick.common.books.BookDefinition;
import com.verdantartifice.primalmagick.common.books.BookHelper;
import com.verdantartifice.primalmagick.common.books.BookLanguage;
import com.verdantartifice.primalmagick.common.books.BookLanguagesPM;
import com.verdantartifice.primalmagick.common.books.BookType;
import com.verdantartifice.primalmagick.common.books.BookView;
import com.verdantartifice.primalmagick.common.books.BooksPM;
import com.verdantartifice.primalmagick.common.books.LinguisticsManager;
import com.verdantartifice.primalmagick.common.books.StaticBookDataComponent;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.network.PacketHandler;
import com.verdantartifice.primalmagick.common.network.packets.misc.OpenStaticBookScreenPacket;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.StringUtil;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

import java.text.DecimalFormat;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.function.Supplier;

/**
 * Item definition for a readable book populated by static, localized text rather than carrying
 * it all around in NBT for every copy.
 * 
 * @author Daedalus4096
 */
public class StaticBookItem extends Item {
    protected static final Logger LOGGER = LogManager.getLogger();
    
    public static final String TAG_BOOK_ID = "BookId";
    public static final String TAG_BOOK_LANGUAGE_ID = "BookLanguageId";
    public static final String TAG_AUTHOR_OVERRIDE = "AuthorOverride";
    public static final String TAG_COMPREHENSION = "Comprehension";
    public static final String TAG_GENERATION = "Generation";
    public static final int MAX_GENERATION = 2;
    
    protected static final DecimalFormat COMPREHENSION_FORMATTER = new DecimalFormat("###.#");
    protected static final Map<BookType, StaticBookItem> TYPE_MAP = new HashMap<>();
    
    protected final BookType bookType;

    public StaticBookItem(BookType type, Item.Properties properties) {
        super(properties);
        this.bookType = type;
        TYPE_MAP.put(type, this);
    }
    
    protected static MutableComponent getStaticAttribute(ResourceKey<BookDefinition> bookId, String attrName) {
        return Component.translatable(String.join(".", "written_book", bookId.identifier().getNamespace(), bookId.identifier().getPath().replace('/', '.'), attrName));
    }
    
    protected static Component getNameFromBookId(ResourceKey<BookDefinition> bookId) {
        return getStaticAttribute(bookId, "title");
    }
    
    public static MutableComponent getAuthorFromBookId(ResourceKey<BookDefinition> bookId) {
        return getStaticAttribute(bookId, "author");
    }
    
    public static Optional<Holder<BookDefinition>> getBookDefinition(ItemStack stack) {
        return Optional.ofNullable(stack.get(DataComponentsPM.BOOK_DEFINITION.get()));
    }
    
    public static Optional<ResourceKey<BookDefinition>> getBookId(ItemStack stack) {
        return getBookDefinition(stack).flatMap(defHolder -> defHolder.unwrapKey());
    }
    
    public static Optional<Holder<BookLanguage>> getBookLanguage(ItemStack stack) {
        return Optional.ofNullable(stack.get(DataComponentsPM.BOOK_LANGUAGE.get()));
    }
    
    public static Optional<ResourceKey<BookLanguage>> getBookLanguageId(ItemStack stack) {
        return getBookLanguage(stack).flatMap(langHolder -> langHolder.unwrapKey());
    }
    
    public static Component getAuthor(ItemStack stack) {
        if (stack.has(DataComponentsPM.AUTHOR_OVERRIDE.get())) {
            // Use the author override if there's one set
            return Component.literal(stack.get(DataComponentsPM.AUTHOR_OVERRIDE.get()));
        } else {
            // Otherwise, fetch the author from lang data
            return getBookId(stack).map(StaticBookItem::getAuthorFromBookId).orElse(Component.translatable("tooltip.primalmagick.written_book.author.unknown"));
        }
    }
    
    @Override
    @NotNull
    public Component getName(ItemStack pStack) {
        StaticBookDataComponent component = pStack.get(DataComponentsPM.STATIC_BOOK.get());
        return component != null ? BookHelper.getTitleText(component.view()) : super.getName(pStack);
    }

    @Override
    @NotNull
    public InteractionResult use(@NotNull Level pLevel, @NotNull Player pPlayer, @NotNull InteractionHand pUsedHand) {
        ItemStack stack = pPlayer.getItemInHand(pUsedHand);
        if (!pLevel.isClientSide() && pPlayer instanceof ServerPlayer serverPlayer) {
            StaticBookDataComponent component = stack.get(DataComponentsPM.STATIC_BOOK.get());
            if (component != null) {
                LinguisticsManager.markRead(pPlayer, component.contents(), component.language());
                PacketHandler.sendToPlayer(new OpenStaticBookScreenPacket(stack, this.bookType), serverPlayer);
                return InteractionResult.CONSUME.heldItemTransformedTo(stack);
            }
        }
        return InteractionResult.TRY_WITH_EMPTY_HAND;
    }
}
