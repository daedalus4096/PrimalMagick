package com.verdantartifice.primalmagick.common.runes;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Consumer;

public record InscribedRunesDataComponent(List<Rune> runes) implements TooltipProvider {
    public static final Codec<InscribedRunesDataComponent> CODEC = Rune.CODEC.listOf().xmap(InscribedRunesDataComponent::new, InscribedRunesDataComponent::runes);
    public static final StreamCodec<ByteBuf, InscribedRunesDataComponent> STREAM_CODEC = Rune.STREAM_CODEC.apply(ByteBufCodecs.list()).map(InscribedRunesDataComponent::new, InscribedRunesDataComponent::runes);

    public InscribedRunesDataComponent {
        if (runes.isEmpty()) {
            throw new IllegalArgumentException("Inscribed runes list may not be empty");
        }
    }

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer,
                             @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        consumer.accept(Component.translatable("tooltip.primalmagick.runescribed").withStyle(ChatFormatting.DARK_AQUA));
    }
}
