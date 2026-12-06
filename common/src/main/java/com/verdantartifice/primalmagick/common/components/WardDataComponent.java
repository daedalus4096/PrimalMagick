package com.verdantartifice.primalmagick.common.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.items.armor.WardingModuleItem;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public record WardDataComponent(int level) implements TooltipProvider {
    public static final Codec<WardDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("level").forGetter(WardDataComponent::level)
        ).apply(instance, WardDataComponent::new));
    public static final StreamCodec<ByteBuf, WardDataComponent> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, WardDataComponent::level,
            WardDataComponent::new);

    public WardDataComponent {
        if (level <= 0) {
            throw new IllegalArgumentException("Warding level must be positive");
        }
    }

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer,
                             @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        Component levelComponent = Component.translatable("enchantment.level." + this.level);
        consumer.accept(Component.translatable("tooltip.primalmagick.warded").append(CommonComponents.SPACE).append(levelComponent).withStyle(ChatFormatting.DARK_AQUA));
    }
}
