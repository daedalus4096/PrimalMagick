package com.verdantartifice.primalmagick.common.research.bookmarks;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.misc.IconDefinition;
import com.verdantartifice.primalmagick.common.research.topics.AbstractResearchTopic;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.NotNull;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/**
 * Collection of bookmarks to be saved on the player data and used in the Grimoire GUI.
 *
 * @author Daedalus4096
 */
public class BookmarkList implements Iterable<Bookmark> {
    public static final BookmarkList EMPTY = new BookmarkList(List.of(), 0, 0);
    protected static final int MAX_CAPACITY = 8;

    protected final LinkedList<Bookmark> values;
    protected int nextColorIndex;
    protected int nextYOffset;

    public BookmarkList(@NotNull RandomSource random) {
        this(List.of(), makeNewColorIndex(random), makeNewYOffset(random));
    }

    public BookmarkList(@NotNull BookmarkList other) {
        this(other.values, other.nextColorIndex, other.nextYOffset);
    }

    protected BookmarkList(@NotNull List<Bookmark> values, int nextColorIndex, int nextYOffset) {
        this.values = new LinkedList<>(values);
        this.nextColorIndex = nextColorIndex;
        this.nextYOffset = nextYOffset;
    }

    public static Codec<BookmarkList> codec() {
        return RecordCodecBuilder.create(instance -> instance.group(
                Bookmark.codec().sizeLimitedListOf(MAX_CAPACITY).fieldOf("values").forGetter(l -> l.values),
                Codec.INT.fieldOf("nextColorIndex").forGetter(l -> l.nextColorIndex),
                Codec.INT.fieldOf("nextYOffset").forGetter(l -> l.nextYOffset)
            ).apply(instance, BookmarkList::new));
    }

    public static StreamCodec<RegistryFriendlyByteBuf, BookmarkList> streamCodec() {
        return StreamCodec.composite(
                Bookmark.streamCodec().apply(ByteBufCodecs.list(MAX_CAPACITY)), l -> l.values,
                ByteBufCodecs.VAR_INT, l -> l.nextColorIndex,
                ByteBufCodecs.VAR_INT, l -> l.nextYOffset,
                BookmarkList::new);
    }

    protected static int makeNewColorIndex(@NotNull RandomSource random) {
        return random.nextInt(0, DyeColor.VALUES.size());
    }

    protected static int makeNewYOffset(@NotNull RandomSource random) {
        return random.nextIntBetweenInclusive(-2, 1);
    }

    public int getNextColorIndex() {
        return this.nextColorIndex;
    }

    public int getNextYOffset() {
        return this.nextYOffset;
    }

    public boolean isEmpty() {
        return this.values.isEmpty();
    }

    public boolean isFull() {
        return this.values.size() >= MAX_CAPACITY;
    }

    public void clear() {
        this.values.clear();
    }

    public boolean add(@NotNull AbstractResearchTopic<?> target, @NotNull IconDefinition icon, @NotNull Component tooltip, @NotNull RandomSource random) {
        return this.add(new Bookmark(target, icon, tooltip), random);
    }

    public boolean add(@NotNull Bookmark value, @NotNull RandomSource random) {
        if (this.isFull()) {
            return false;
        } else {
            boolean retVal = this.values.add(value.withColorIndex(this.nextColorIndex).withYOffset(this.nextYOffset));
            if (retVal) {
                this.nextColorIndex = makeNewColorIndex(random);
                this.nextYOffset = makeNewYOffset(random);
            }
            return retVal;
        }
    }

    public boolean remove(@NotNull Bookmark value) {
        return this.values.remove(value);
    }

    public boolean cycleColor(@NotNull Bookmark value) {
        int index = this.values.indexOf(value);
        if (index != -1) {
            this.values.set(index, value.withNextColorIndex());
            return true;
        } else {
            return false;
        }
    }

    public void cycleNextColor() {
        this.nextColorIndex = Bookmark.nextColorIndex(this.nextColorIndex);
    }

    public void copyFrom(@NotNull BookmarkList other) {
        this.values.clear();
        this.values.addAll(other.values);
        this.nextColorIndex = other.nextColorIndex;
        this.nextYOffset = other.nextYOffset;
    }

    @Override
    public @NotNull Iterator<Bookmark> iterator() {
        return this.values.iterator();
    }
}
