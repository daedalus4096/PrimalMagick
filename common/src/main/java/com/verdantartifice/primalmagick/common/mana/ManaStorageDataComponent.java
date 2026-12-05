package com.verdantartifice.primalmagick.common.mana;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.capabilities.ManaStorage;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.SourceList;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.wands.ModularWandDataComponent;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.function.Consumer;

/**
 * Data component for items that can carry a charge of mana, such as wands or warded armor.
 *
 * @param manaCapacity the maximum amount of centimana that can be stored for each source
 * @param maxReceive the maximum amount of centimana that can be received by the item each tick
 * @param maxExtract the maximum amount of centimana that can be extracted from the item each tick
 * @param manaStored the current amount of centimana stored for each source
 * @param allowed which sources the component allows to be stored
 * @author Daedalus4096
 */
public record ManaStorageDataComponent(SourceList manaCapacity, int maxReceive, int maxExtract, SourceList manaStored, Set<Source> allowed, TooltipStyle style) implements TooltipProvider {
    public static final Codec<ManaStorageDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            SourceList.CODEC.fieldOf("manaCapacity").forGetter(ManaStorageDataComponent::manaCapacity),
            Codec.INT.fieldOf("maxReceive").forGetter(ManaStorageDataComponent::maxReceive),
            Codec.INT.fieldOf("maxExtract").forGetter(ManaStorageDataComponent::maxExtract),
            SourceList.CODEC.fieldOf("manaStored").forGetter(ManaStorageDataComponent::manaStored),
            Source.CODEC.listOf().fieldOf("allowed").<Set<Source>>xmap(HashSet::new, ArrayList::new).forGetter(ManaStorageDataComponent::allowed),
            TooltipStyle.CODEC.optionalFieldOf("style", TooltipStyle.BASIC).forGetter(ManaStorageDataComponent::style)
    ).apply(instance, ManaStorageDataComponent::new));

    public static final StreamCodec<ByteBuf, ManaStorageDataComponent> STREAM_CODEC = StreamCodec.composite(
            SourceList.STREAM_CODEC, ManaStorageDataComponent::manaCapacity,
            ByteBufCodecs.VAR_INT, ManaStorageDataComponent::maxReceive,
            ByteBufCodecs.VAR_INT, ManaStorageDataComponent::maxExtract,
            SourceList.STREAM_CODEC, ManaStorageDataComponent::manaStored,
            Source.STREAM_CODEC.apply(ByteBufCodecs.collection(HashSet::new)), ManaStorageDataComponent::allowed,
            TooltipStyle.STREAM_CODEC, ManaStorageDataComponent::style,
            ManaStorageDataComponent::new);

    public static final ManaStorageDataComponent EMPTY = new ManaStorageDataComponent(0, 0, 0, SourceList.EMPTY, List.of(), TooltipStyle.BASIC);
    public static final int INFINITE = -1;

    public ManaStorageDataComponent {
        manaCapacity = manaCapacity.copy();
        manaStored = manaStored.copy();
        allowed = new HashSet<>(allowed);
    }

    public ManaStorageDataComponent(SourceList capacity, int maxReceive, int maxExtract, SourceList mana, Collection<Source> allowed, TooltipStyle style) {
        this(capacity, maxReceive, maxExtract, mana, new HashSet<>(allowed), style);
    }

    public ManaStorageDataComponent(int capacity, int maxReceive, int maxExtract, SourceList mana, Collection<Source> allowed, TooltipStyle style) {
        this(SourceList.EMPTY.setAll(capacity), maxReceive, maxExtract, mana, new HashSet<>(allowed), style);
    }

    /**
     * Creates and returns a new mana storage data component with the given capacity in centimana for attachment to a wand.
     *
     * @param capacity the max amount of centimana for the component
     * @return a new mana storage component for use in a wand
     */
    @NotNull
    public static ManaStorageDataComponent emptyWand(int capacity) {
        return new ManaStorageDataComponent(capacity, Integer.MAX_VALUE, Integer.MAX_VALUE, SourceList.EMPTY, Sources.getAllSorted(), TooltipStyle.WAND);
    }

    /**
     * Creates and returns a new mana storage data component with characteristics derived from the given wand composition
     * @param wand the wand composition from which to draw attributes
     * @return a new mana storage component for use in a wand
     */
    @NotNull
    public static ManaStorageDataComponent emptyWand(@NotNull ModularWandDataComponent wand) {
        return new ManaStorageDataComponent(wand.composition().gem().getCapacity(), Integer.MAX_VALUE, Integer.MAX_VALUE, SourceList.EMPTY, Sources.getAllSorted(), TooltipStyle.WAND);
    }

    /**
     * Creates and returns a new mana storage data component with the given capacity for the given source, for attachment
     * to a mana orb.
     *
     * @param source the allowed source for the component
     * @param capacity the max amount of centimana for the component
     * @return a new mana storage component for use in a mana orb
     */
    @NotNull
    public static ManaStorageDataComponent emptyManaOrb(@NotNull Source source, int capacity) {
        return new ManaStorageDataComponent(SourceList.EMPTY.set(source, capacity), Integer.MAX_VALUE, Integer.MAX_VALUE, SourceList.EMPTY, List.of(source), TooltipStyle.BASIC);
    }

    @NotNull
    public ManaStorage asCapability() {
        return new ManaStorage(this.manaCapacity, this.maxReceive, this.maxExtract, this.manaStored, this.allowed, this.style);
    }

    public int manaStored(@NotNull Source source) {
        return this.manaCapacity.getAmount(source) == INFINITE ? Integer.MAX_VALUE : this.manaStored.getAmount(source);
    }

    public int manaCapacity(@NotNull Source source) {
        return this.allowed.contains(source) ? this.manaCapacity.getAmount(source) : 0;
    }

    @NotNull
    public ManaStorageDataComponent receive(@NotNull Source source, int maxAmount) {
        if (!this.canReceive(source) || this.manaCapacity(source) == INFINITE) {
            return this;
        } else {
            int manaReceived = Math.min(this.manaCapacity(source) - this.manaStored(source), Math.min(this.maxReceive, maxAmount));
            return this.withStored(source, this.manaStored(source) + manaReceived);
        }
    }

    @NotNull
    public ManaStorageDataComponent extract(@NotNull Source source, int maxAmount) {
        if (!this.canExtract(source) || this.manaCapacity(source) == INFINITE) {
            return this;
        } else {
            int manaExtracted = Math.min(this.manaStored(source), Math.min(this.maxExtract, maxAmount));
            return this.withStored(source, this.manaStored(source) - manaExtracted);
        }
    }

    @NotNull
    public ManaStorageDataComponent withStored(@NotNull Source source, int amount) {
        return new ManaStorageDataComponent(this.manaCapacity, this.maxReceive, this.maxExtract, this.manaStored.set(source, amount), this.allowed, this.style);
    }

    @NotNull
    public ManaStorageDataComponent withStored(@NotNull SourceList amounts) {
        return new ManaStorageDataComponent(this.manaCapacity, this.maxReceive, this.maxExtract, amounts.copy(), this.allowed, this.style);
    }

    @NotNull
    public ManaStorageDataComponent withCapacity(@NotNull Source source, int amount) {
        return new ManaStorageDataComponent(this.manaCapacity.set(source, amount), this.maxReceive, this.maxExtract, this.manaStored, this.allowed, this.style);
    }

    @NotNull
    public ManaStorageDataComponent withCapacity(@NotNull SourceList amounts) {
        return new ManaStorageDataComponent(amounts.copy(), this.maxReceive, this.maxExtract, this.manaStored, this.allowed, this.style);
    }

    @NotNull
    public ManaStorageDataComponent withMaxReceive(int max) {
        return new ManaStorageDataComponent(this.manaCapacity, max, this.maxExtract, this.manaStored, this.allowed, this.style);
    }

    @NotNull
    public ManaStorageDataComponent withMaxExtract(int max) {
        return new ManaStorageDataComponent(this.manaCapacity, this.maxReceive, max, this.manaStored, this.allowed, this.style);
    }

    @NotNull
    public ManaStorageDataComponent withAllowed(@NotNull Source allowed) {
        Set<Source> newAllowed = new HashSet<>(this.allowed);
        newAllowed.add(allowed);
        return new ManaStorageDataComponent(this.manaCapacity, this.maxReceive, this.maxExtract, this.manaStored, newAllowed, this.style);
    }

    @NotNull
    public ManaStorageDataComponent withAllowed(@NotNull Collection<Source> allowed) {
        return new ManaStorageDataComponent(this.manaCapacity, this.maxReceive, this.maxExtract, this.manaStored, allowed, this.style);
    }

    @NotNull
    public ManaStorageDataComponent withDisallowed(@NotNull Source disallowed) {
        Set<Source> newAllowed = new HashSet<>(this.allowed);
        newAllowed.remove(disallowed);
        return new ManaStorageDataComponent(this.manaCapacity, this.maxReceive, this.maxExtract, this.manaStored, newAllowed, this.style);
    }

    @NotNull
    public ManaStorageDataComponent withStyle(@NotNull TooltipStyle style) {
        return new ManaStorageDataComponent(this.manaCapacity, this.maxReceive, this.maxExtract, this.manaStored, this.allowed, style);
    }

    public boolean canReceive(@NotNull Source source) {
        return this.allowed.contains(source) && this.maxReceive > 0 && this.manaStored.getAmount(source) < this.manaCapacity.getAmount(source);
    }

    public boolean canExtract(@NotNull Source source) {
        return this.allowed.contains(source) && this.maxExtract > 0 && this.manaStored.getAmount(source) > 0;
    }

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer,
                             @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        List<Component> lines = switch (this.style) {
            case BASIC -> this.getBasicTooltipLines(tooltipContext, tooltipFlag, dataComponentGetter);
            case WAND -> this.getWandTooltipLines(tooltipContext, tooltipFlag, dataComponentGetter);
        };
        lines.forEach(consumer);
    }

    private List<Component> getBasicTooltipLines(@NotNull Item.TooltipContext tooltipContext, @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        // TODO Stub
        return List.of();
    }

    private List<Component> getWandTooltipLines(@NotNull Item.TooltipContext tooltipContext, @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        // TODO Stub
        return List.of();
    }
}
