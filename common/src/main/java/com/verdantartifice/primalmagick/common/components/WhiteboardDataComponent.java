package com.verdantartifice.primalmagick.common.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.research.ResearchEntry;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Consumer;

/**
 * Data component for an Arcane Whiteboard. Tracks the research entries currently written on it.
 *
 * @param entries the research entries currently written on the whiteboard
 * @author Daedalus4096
 */
public record WhiteboardDataComponent(List<Holder<ResearchEntry>> entries) implements TooltipProvider {
    public static final WhiteboardDataComponent EMPTY = new WhiteboardDataComponent(List.of());

    public static Codec<WhiteboardDataComponent> codec() {
        return RecordCodecBuilder.create(instance -> instance.group(
                ResearchEntry.holderCodec().listOf().fieldOf("entries").forGetter(WhiteboardDataComponent::entries)
            ).apply(instance, WhiteboardDataComponent::new));
    }

    public static StreamCodec<RegistryFriendlyByteBuf, WhiteboardDataComponent> streamCodec() {
        return StreamCodec.composite(
                ResearchEntry.holderStreamCodec().apply(ByteBufCodecs.list()), WhiteboardDataComponent::entries,
                WhiteboardDataComponent::new);
    }

    public WhiteboardDataComponent withNewEntry(Holder<ResearchEntry> entry) {
        return new WhiteboardDataComponent(Util.copyAndAdd(this.entries, entry));
    }

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer,
                             @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        if (this.entries.isEmpty()) {
            consumer.accept(Component.translatable("tooltip.primalmagick.whiteboard.entry_count.empty"));
        } else if (this.entries.size() == 1) {
            consumer.accept(Component.translatable("tooltip.primalmagick.whiteboard.entry_count.single"));
        } else {
            consumer.accept(Component.translatable("tooltip.primalmagick.whiteboard.entry_count.multiple", this.entries.size()));
        }
        consumer.accept(Component.translatable("painting.dimensions", 3, 2));
    }
}
