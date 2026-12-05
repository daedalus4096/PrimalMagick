package com.verdantartifice.primalmagick.common.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.client.util.ClientUtils;
import com.verdantartifice.primalmagick.platform.Services;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

/**
 * Data component that prompts players in tooltips to hold Shift for more information.
 *
 * @author Daedalus4096
 */
public record MoreInfoDataComponent() implements TooltipProvider {
    public static final MoreInfoDataComponent INSTANCE = new MoreInfoDataComponent();

    public static final Codec<MoreInfoDataComponent> CODEC = MapCodec.unitCodec(INSTANCE);
    public static final StreamCodec<ByteBuf, MoreInfoDataComponent> STREAM_CODEC = StreamCodec.unit(INSTANCE);

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer,
                             @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        boolean showDetails = Services.PLATFORM.isClientDist() && ClientUtils.hasShiftDown();
        if (!showDetails) {
            // Add more info tooltip
            consumer.accept(Component.translatable("tooltip.primalmagick.more_info").withStyle(ChatFormatting.ITALIC, ChatFormatting.GRAY));
        }
    }
}
