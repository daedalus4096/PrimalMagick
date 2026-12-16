package com.verdantartifice.primalmagick.common.research.topics;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.misc.IconDefinition;
import com.verdantartifice.primalmagick.common.research.ResearchDiscipline;
import com.verdantartifice.primalmagick.common.research.ResearchDisciplines;
import com.verdantartifice.primalmagick.common.research.keys.ResearchDisciplineKey;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Objects;
import java.util.Optional;

/**
 * Research topic that points to a mod research discipline in the Grimoire.
 * 
 * @author Daedalus4096
 */
public class DisciplineResearchTopic extends AbstractResearchTopic<DisciplineResearchTopic> {
    public static final MapCodec<DisciplineResearchTopic> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            ResearchDisciplineKey.CODEC.fieldOf("data").forGetter(DisciplineResearchTopic::getDiscipline),
            Codec.INT.fieldOf("page").forGetter(DisciplineResearchTopic::getPage),
            IconDefinition.CODEC.optionalFieldOf("icon").forGetter(DisciplineResearchTopic::getIconDefinition)
        ).apply(instance, DisciplineResearchTopic::new));
    
    public static final StreamCodec<ByteBuf, DisciplineResearchTopic> STREAM_CODEC = StreamCodec.composite(
            ResearchDisciplineKey.STREAM_CODEC, DisciplineResearchTopic::getDiscipline,
            ByteBufCodecs.VAR_INT, DisciplineResearchTopic::getPage,
            IconDefinition.STREAM_CODEC.apply(ByteBufCodecs::optional), DisciplineResearchTopic::getIconDefinition,
            DisciplineResearchTopic::new);
    
    protected final ResearchDisciplineKey discipline;

    public DisciplineResearchTopic(ResearchDisciplineKey disciplineKey, int page, @NotNull RegistryAccess registries) {
        this(disciplineKey, page, Optional.of(disciplineKey.getIcon(registries)));
    }

    protected DisciplineResearchTopic(ResearchDisciplineKey disciplineKey, int page, Optional<IconDefinition> iconDefinitionOpt) {
        super(page, iconDefinitionOpt);
        this.discipline = disciplineKey;
    }
    
    public ResearchDisciplineKey getDiscipline() {
        return this.discipline;
    }

    @Override
    public ResearchTopicType<DisciplineResearchTopic> getType() {
        return ResearchTopicTypesPM.DISCIPLINE.get();
    }

    @Override
    public DisciplineResearchTopic withPage(int newPage) {
        return new DisciplineResearchTopic(this.discipline, newPage, this.iconDefinitionOpt);
    }

    @Override
    public boolean isUnread(Player player) {
        ResearchDiscipline d = ResearchDisciplines.getDiscipline(player.registryAccess(), this.discipline);
        return d != null && d.isUnread(player);
    }

    @Override
    public Optional<Component> getUnreadTooltip(Player player) {
        ResearchDiscipline d = ResearchDisciplines.getDiscipline(player.registryAccess(), this.discipline);
        int count = d == null ? 0 : d.getUnreadEntryCount(player);
        if (count == 1) {
            return Optional.of(Component.translatable("tooltip.primalmagick.unread_count.entry.single"));
        } else if (count > 0) {
            return Optional.of(Component.translatable("tooltip.primalmagick.unread_count.entry.multiple", count));
        } else {
            return Optional.empty();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (!(o instanceof DisciplineResearchTopic that)) return false;
        if (!super.equals(o)) return false;
        return Objects.equals(discipline, that.discipline);
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), discipline);
    }
}
