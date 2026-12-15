package com.verdantartifice.primalmagick.common.research.bookmarks;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.misc.IconDefinition;
import com.verdantartifice.primalmagick.common.research.topics.AbstractResearchTopic;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.DyeColor;
import org.jetbrains.annotations.NotNull;

/**
 * Record indicating a saved location in the Grimoire to be shown in the GUI with the given styling.
 *
 * @param target the target topic location of the bookmark in the Grimoire
 * @param icon the icon to show on the bookmark's display
 * @param tooltip the base text to show in the bookmark's display tooltip
 * @param colorIndex a {@link DyeColor} value index used to tint the bookmark's display
 * @param yOffset a random Y offset with which to position the bookmark's display marker
 * @author Daedalus4096
 */
public record Bookmark(@NotNull AbstractResearchTopic<?> target, @NotNull IconDefinition icon, @NotNull Component tooltip, int colorIndex, int yOffset) {
    public Bookmark {
        if (colorIndex < 0 || colorIndex >= DyeColor.VALUES.size()) {
            throw new IllegalArgumentException("Bookmark color index out of allowed range");
        }
    }

    public Bookmark(@NotNull AbstractResearchTopic<?> target, @NotNull IconDefinition icon, @NotNull Component tooltip) {
        this(target, icon, tooltip, 0, 0);
    }

    public static Codec<Bookmark> codec() {
        return RecordCodecBuilder.create(instance -> instance.group(
                AbstractResearchTopic.dispatchCodec().fieldOf("target").forGetter(Bookmark::target),
                IconDefinition.CODEC.fieldOf("icon").forGetter(Bookmark::icon),
                ComponentSerialization.CODEC.fieldOf("tooltip").forGetter(Bookmark::tooltip),
                Codec.INT.fieldOf("colorIndex").forGetter(Bookmark::colorIndex),
                Codec.INT.fieldOf("yOffset").forGetter(Bookmark::yOffset)
        ).apply(instance, Bookmark::new));
    }

    public static StreamCodec<RegistryFriendlyByteBuf, Bookmark> streamCodec() {
        return StreamCodec.composite(
                AbstractResearchTopic.dispatchStreamCodec(), Bookmark::target,
                IconDefinition.STREAM_CODEC, Bookmark::icon,
                ComponentSerialization.STREAM_CODEC, Bookmark::tooltip,
                ByteBufCodecs.VAR_INT, Bookmark::colorIndex,
                ByteBufCodecs.VAR_INT, Bookmark::yOffset,
                Bookmark::new);
    }

    public static int nextColorIndex(int currentIndex) {
        currentIndex++;
        if (currentIndex >= DyeColor.VALUES.size()) {
            return 0;
        } else {
            return currentIndex;
        }
    }

    public Bookmark withNextColorIndex() {
        return this.withColorIndex(nextColorIndex(this.colorIndex));
    }

    public Bookmark withColorIndex(int index) {
        return new Bookmark(this.target, this.icon, this.tooltip, index, this.yOffset);
    }

    public Bookmark withYOffset(int offset) {
        return new Bookmark(this.target, this.icon, this.tooltip, this.colorIndex, offset);
    }
}
