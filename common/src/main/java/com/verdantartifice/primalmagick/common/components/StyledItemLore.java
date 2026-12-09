package com.verdantartifice.primalmagick.common.components;

import com.google.common.collect.Lists;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.chat.ComponentUtils;
import net.minecraft.network.chat.Style;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Util;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;
import java.util.function.Consumer;

/**
 * Data component for an item that should have custom lore text in its tooltip. Like the {@link net.minecraft.world.item.component.ItemLore}
 * component, but with a configurable style.
 *
 * @param lines the tooltip lines to be shown
 * @param style the style in which the tooltip lines should be shown
 * @param styledLines cached lines with style applied; not persisted
 * @author Daedalus4096
 */
public record StyledItemLore(List<Component> lines, Style style, List<Component> styledLines) implements TooltipProvider {
    public static final Codec<StyledItemLore> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ComponentSerialization.CODEC.sizeLimitedListOf(256).fieldOf("lines").forGetter(StyledItemLore::lines),
            Style.Serializer.CODEC.optionalFieldOf("style", Style.EMPTY).forGetter(StyledItemLore::style)
        ).apply(instance, StyledItemLore::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, StyledItemLore> STREAM_CODEC = StreamCodec.composite(
            ComponentSerialization.STREAM_CODEC.apply(ByteBufCodecs.list(256)), StyledItemLore::lines,
            ByteBufCodecs.fromCodecWithRegistries(Style.Serializer.CODEC), StyledItemLore::style,
            StyledItemLore::new);

    public StyledItemLore(List<Component> lines, Style style) {
        this(lines, style, Lists.transform(lines, component -> ComponentUtils.mergeStyles(Objects.requireNonNull(component), style)));
    }

    public StyledItemLore {
        if (lines.size() > 256) {
            throw new IllegalArgumentException("Got " + lines.size() + " lines, but maximum is 256");
        }
    }

    public StyledItemLore withLineAdded(Component component) {
        return new StyledItemLore(Util.copyAndAdd(this.lines, component), this.style);
    }

    public StyledItemLore withStyle(Style style) {
        return new StyledItemLore(this.lines, style);
    }

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer, @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        this.styledLines.forEach(consumer);
    }
}
