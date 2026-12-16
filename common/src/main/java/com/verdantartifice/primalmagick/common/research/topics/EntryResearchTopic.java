package com.verdantartifice.primalmagick.common.research.topics;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.misc.IconDefinition;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.research.ResearchEntry;
import com.verdantartifice.primalmagick.common.research.keys.ResearchEntryKey;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;

import java.util.Objects;
import java.util.Optional;

/**
 * Research topic that points to a mod research entry in the Grimoire.
 * 
 * @author Daedalus4096
 */
public class EntryResearchTopic extends AbstractResearchTopic<EntryResearchTopic> {
    public static final MapCodec<EntryResearchTopic> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ResearchEntryKey.CODEC.fieldOf("entry").forGetter(EntryResearchTopic::getEntry),
            Codec.INT.fieldOf("page").forGetter(EntryResearchTopic::getPage),
            IconDefinition.CODEC.optionalFieldOf("icon").forGetter(EntryResearchTopic::getIconDefinition)
        ).apply(instance, EntryResearchTopic::new));
    
    public static final StreamCodec<ByteBuf, EntryResearchTopic> STREAM_CODEC = StreamCodec.composite(
            ResearchEntryKey.STREAM_CODEC, EntryResearchTopic::getEntry,
            ByteBufCodecs.VAR_INT, EntryResearchTopic::getPage,
            IconDefinition.STREAM_CODEC.apply(ByteBufCodecs::optional), EntryResearchTopic::getIconDefinition,
            EntryResearchTopic::new);
    
    protected final ResearchEntryKey entry;
    
    public EntryResearchTopic(ResourceKey<ResearchEntry> entryRawKey, int page, @NotNull HolderGetter<ResearchEntry> entryGetter) {
        this(new ResearchEntryKey(entryRawKey), page, entryGetter.get(entryRawKey).flatMap(h -> h.value().iconOpt()));
    }

    public EntryResearchTopic(ResearchEntryKey entryKey, int page, @NotNull RegistryAccess registries) {
        super(page, Optional.of(entryKey.getIcon(registries)));
        this.entry = entryKey;
    }

    public EntryResearchTopic(ResearchEntryKey entryKey, int page, Optional<IconDefinition> iconDefinitionOpt) {
        super(page, iconDefinitionOpt);
        this.entry = entryKey;
    }
    
    public ResearchEntryKey getEntry() {
        return this.entry;
    }

    @Override
    public ResearchTopicType<EntryResearchTopic> getType() {
        return ResearchTopicTypesPM.RESEARCH_ENTRY.get();
    }

    @Override
    public EntryResearchTopic withPage(int newPage) {
        return new EntryResearchTopic(this.entry, newPage, this.iconDefinitionOpt);
    }

    @Override
    public boolean isUnread(Player player) {
        ResearchEntry e = ResearchEntries.getEntry(player.registryAccess(), this.entry);
        return e != null && e.isUnread(player);
    }

    @Override
    public Optional<Component> getUnreadTooltip(Player player) {
        return this.isUnread(player) ? Optional.of(Component.translatable("tooltip.primalmagick.unread_count.entry.single")) : Optional.empty();
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof EntryResearchTopic that)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(entry, that.entry);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), entry);
    }
}
