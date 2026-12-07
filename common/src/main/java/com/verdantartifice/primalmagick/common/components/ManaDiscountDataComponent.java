package com.verdantartifice.primalmagick.common.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.armortrim.TrimMaterialsPM;
import com.verdantartifice.primalmagick.common.armortrim.TrimPatternsPM;
import com.verdantartifice.primalmagick.common.sources.Source;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import net.minecraft.world.item.equipment.trim.ArmorTrim;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * Data component describing a piece of gear that gives a discount to mana expenditures from wands.
 *
 * @author Daedalus4096
 */
public record ManaDiscountDataComponent(int baseValue) implements TooltipProvider {
    private static final int TRIM_MULTIPLIER = 2;

    public static final Codec<ManaDiscountDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.INT.fieldOf("level").forGetter(ManaDiscountDataComponent::baseValue)
        ).apply(instance, ManaDiscountDataComponent::new));
    public static final StreamCodec<ByteBuf, ManaDiscountDataComponent> STREAM_CODEC = StreamCodec.composite(
            ByteBufCodecs.VAR_INT, ManaDiscountDataComponent::baseValue,
            ManaDiscountDataComponent::new);

    public ManaDiscountDataComponent {
        if (baseValue <= 0) {
            throw new IllegalArgumentException("Mana discount value must be positive");
        }
    }

    /**
     * Gets the mana discount for the given stack and source, in whole percentage points.
     *
     * @param dataComponentGetter the item stack to be queried
     * @param source the source being queried
     * @return the mana discount for the given stack, in whole percentage points
     */
    public int getDiscount(@NotNull DataComponentGetter dataComponentGetter, @NotNull Source source) {
        int baseDiscount = this.baseValue;
        Optional<Source> sourceOpt = this.getAttunedSource(dataComponentGetter);
        if (sourceOpt.isPresent()) {
            if (sourceOpt.get().equals(source)) {
                // If the robe has runic armor trim of the given source, return the bonus-multiplied discount
                return TRIM_MULTIPLIER * baseDiscount;
            } else {
                // If the robe has runic armor trim of a different source, then no discount is provided for the given source
                return 0;
            }
        } else {
            // If the robe has no trim or a different trim, return the base discount
            return baseDiscount;
        }
    }

    private int getBestDiscount(@NotNull DataComponentGetter dataComponentGetter) {
        int baseDiscount = this.baseValue;
        ArmorTrim trim = dataComponentGetter.get(DataComponents.TRIM);
        if (trim != null && trim.pattern().is(TrimPatternsPM.RUNIC)) {
            // If the item has runic armor trim, return the bonus-multiplied discount for its attuned source
            return TRIM_MULTIPLIER * baseDiscount;
        } else {
            // If the item has no trim or a different trim, return the base discount
            return baseDiscount;
        }
    }

    private Optional<Source> getAttunedSource(@NotNull DataComponentGetter dataComponentGetter) {
        ArmorTrim trim = dataComponentGetter.get(DataComponents.TRIM);
        if (trim != null && trim.pattern().is(TrimPatternsPM.RUNIC)) {
            return trim.material().unwrapKey().map(TrimMaterialsPM::getSource);
        }
        return Optional.empty();
    }

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer,
                             @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        int discount = this.getBestDiscount(dataComponentGetter);
        Optional<Source> attunedSource = this.getAttunedSource(dataComponentGetter);
        attunedSource.ifPresentOrElse(
                source -> consumer.accept(Component.translatable("tooltip.primalmagick.mana_discount_attuned", discount, source.getNameText(ChatFormatting.DARK_AQUA)).withStyle(ChatFormatting.DARK_AQUA)),
                () -> consumer.accept(Component.translatable("tooltip.primalmagick.mana_discount", discount).withStyle(ChatFormatting.DARK_AQUA)));
    }
}
