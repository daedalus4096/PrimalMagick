package com.verdantartifice.primalmagick.common.capabilities;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.mana.ManaStorageDataComponent;
import com.verdantartifice.primalmagick.common.mana.TooltipStyle;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.SourceList;
import com.verdantartifice.primalmagick.common.sources.Sources;
import io.netty.buffer.ByteBuf;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Mth;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Default implementation of the mana storage capability.
 * 
 * @author Daedalus4096
 */
public class ManaStorage implements IManaStorage<ManaStorage> {
    public static final Codec<ManaStorage> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            Codec.withAlternative(SourceList.CODEC, Codec.INT, SourceList.EMPTY::setAll).fieldOf("capacity").forGetter(cap -> cap.capacity),    // Upgrade from fixed capacity to per-source
            Codec.INT.fieldOf("maxReceive").forGetter(cap -> cap.maxReceive),
            Codec.INT.fieldOf("maxExtract").forGetter(cap -> cap.maxExtract),
            SourceList.CODEC.fieldOf("mana").forGetter(cap -> cap.mana),
            Source.CODEC.listOf().fieldOf("allowedSources").<Set<Source>>xmap(HashSet::new, ArrayList::new).forGetter(cap -> cap.allowedSources),
            TooltipStyle.CODEC.optionalFieldOf("style", TooltipStyle.BASIC).forGetter(cap -> cap.style)
        ).apply(instance, ManaStorage::new));
    
    public static final StreamCodec<ByteBuf, ManaStorage> STREAM_CODEC = StreamCodec.composite(
            SourceList.STREAM_CODEC, cap -> cap.capacity,
            ByteBufCodecs.VAR_INT, cap -> cap.maxReceive,
            ByteBufCodecs.VAR_INT, cap -> cap.maxExtract,
            SourceList.STREAM_CODEC, cap -> cap.mana,
            Source.STREAM_CODEC.apply(ByteBufCodecs.collection(HashSet::new)), cap -> cap.allowedSources,
            TooltipStyle.STREAM_CODEC, cap -> cap.style,
            ManaStorage::new);
    
    public static final ManaStorage EMPTY = new ManaStorage();
    public static final int INFINITE = -1;
    
    protected SourceList capacity;
    protected int maxReceive;
    protected int maxExtract;
    protected SourceList mana;
    protected Set<Source> allowedSources;
    protected TooltipStyle style;

    public ManaStorage() {
        this(SourceList.EMPTY, 0, 0, SourceList.EMPTY, ImmutableList.of(), TooltipStyle.BASIC);
    }
    
    public ManaStorage(int capacity, TooltipStyle style, Source... allowedSources) {
        this(capacity, capacity, capacity, SourceList.EMPTY, style, allowedSources);
    }
    
    public ManaStorage(int capacity, int maxTransfer, TooltipStyle style, Source... allowedSources) {
        this(capacity, maxTransfer, maxTransfer, SourceList.EMPTY, style, allowedSources);
    }
    
    public ManaStorage(int capacity, int maxReceive, int maxExtract, TooltipStyle style, Source... allowedSources) {
        this(capacity, maxReceive, maxExtract, SourceList.EMPTY, style, allowedSources);
    }
    
    public ManaStorage(int capacity, int maxReceive, int maxExtract, SourceList mana, TooltipStyle style, Source... allowedSources) {
        this(capacity, maxReceive, maxExtract, mana, Arrays.asList(allowedSources), style);
    }

    public ManaStorage(int capacity, int maxReceive, int maxExtract, SourceList mana, Collection<Source> allowedSources, TooltipStyle style) {
        this(SourceList.EMPTY.setAll(capacity), maxReceive, maxExtract, mana, allowedSources, style);
    }

    public ManaStorage(SourceList capacity, int maxReceive, int maxExtract, SourceList mana, Collection<Source> allowedSources, TooltipStyle style) {
        this.capacity = capacity.copy();
        this.maxReceive = maxReceive;
        this.maxExtract = maxExtract;
        this.allowedSources = new HashSet<>(allowedSources);
        this.mana = SourceList.EMPTY;
        this.setMana(mana);
        this.style = style;
    }

    @Override
    public Codec<ManaStorage> codec() {
        return CODEC;
    }

    @Override
    public StreamCodec<? super RegistryFriendlyByteBuf, ManaStorage> streamCodec() {
        return STREAM_CODEC;
    }
    
    public void copyManaInto(ManaStorage other) {
        // Only copy current mana levels to avoid blowing away unchanging values such as capacity
        other.setMana(this.mana);
    }

    @Override
    public void copyFromDataComponent(@NotNull ManaStorageDataComponent other) {
        // Copy everything when deserializing
        this.capacity = other.manaCapacity().copy();
        this.maxReceive = other.maxReceive();
        this.maxExtract = other.maxExtract();
        this.allowedSources = new HashSet<>(other.allowed());
        this.mana = other.manaStored().copy();
        this.style = other.style();
    }

    public void copyFrom(@NotNull ManaStorage other) {
        // Copy everything when deserializing
        this.copyFromDataComponent(other.asDataComponent());
    }

    public ManaStorage copy() {
        return new ManaStorage(this.capacity, this.maxReceive, this.maxExtract, this.mana, new HashSet<>(this.allowedSources), this.style);
    }

    public ManaStorage copyWith(Source source, int amount) {
        ManaStorage retVal = this.copy();
        retVal.setMana(source, amount);
        return retVal;
    }

    public void setMana(SourceList mana) {
        this.mana = SourceList.EMPTY;
        for (Source source : mana.getSources()) {
            this.setMana(source, mana.getAmount(source));
        }
    }
    
    public void setMana(Source source, int amount) {
        if (this.canStore(source) && this.capacity.getAmount(source) != INFINITE) {
            this.mana = this.mana.set(source, Mth.clamp(amount, 0, this.capacity.getAmount(source)));
        }
    }

    @Override
    public int receiveMana(Source source, int maxReceive, boolean simulate) {
        if (!this.canReceive(source) || this.capacity.getAmount(source) == INFINITE) {
            return 0;
        }
        int manaReceived = Math.min(this.capacity.getAmount(source) - this.mana.getAmount(source), Math.min(this.maxReceive, maxReceive));
        if (!simulate) {
            this.mana = this.mana.add(source, manaReceived);
            this.onManaChanged();
        }
        return manaReceived;
    }

    @Override
    public int extractMana(Source source, int maxExtract, boolean simulate) {
        if (!this.canExtract(source)) {
            return 0;
        }
        if (this.capacity.getAmount(source) == INFINITE) {
            return maxExtract;
        }
        int manaExtracted = Math.min(this.mana.getAmount(source), Math.min(this.maxExtract, maxExtract));
        if (!simulate) {
            this.mana = this.mana.reduce(source, manaExtracted);
            this.onManaChanged();
        }
        return manaExtracted;
    }

    @Override
    public void setAllowedSources(Collection<Source> sources) {
        this.allowedSources = new HashSet<>(sources);
        SourceList.Builder builder = SourceList.builder();
        Sources.stream().filter(this::canStore).forEach(s -> builder.with(s, this.mana.getAmount(s)));
        this.mana = builder.build();
    }

    @Override
    public SourceList getAllManaStored() {
        SourceList.Builder builder = SourceList.builder();
        Sources.getAll().forEach(s -> {
            if (this.capacity.getAmount(s) == INFINITE) {
                builder.with(s, Integer.MAX_VALUE);
            } else {
                builder.with(s, this.mana.getAmount(s));
            }
        });
        return builder.build();
    }

    @Override
    public int getManaStored(Source source) {
        return this.capacity.getAmount(source) == INFINITE ? Integer.MAX_VALUE : this.mana.getAmount(source);
    }

    @Override
    public int getMaxManaStored(Source source) {
        return this.canStore(source) ? this.capacity.getAmount(source) : 0;
    }

    @Override
    public boolean canStore(Source source) {
        return this.allowedSources.contains(source);
    }

    @Override
    public boolean canExtract(Source source) {
        return this.canStore(source) && this.maxExtract > 0 && this.getManaStored(source) > 0;
    }

    @Override
    public boolean canReceive(Source source) {
        return this.canStore(source) && this.maxReceive > 0 && this.getManaStored(source) < this.getMaxManaStored(source);
    }
    
    protected void onManaChanged() {
        // Do nothing by default
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(allowedSources, capacity, mana, maxExtract, maxReceive);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        ManaStorage other = (ManaStorage) obj;
        return Objects.equals(allowedSources, other.allowedSources) && capacity == other.capacity
                && Objects.equals(mana, other.mana) && maxExtract == other.maxExtract && maxReceive == other.maxReceive;
    }

    @Override
    public ManaStorageDataComponent asDataComponent() {
        return new ManaStorageDataComponent(this.capacity, this.maxReceive, this.maxExtract, this.mana, this.allowedSources, this.style);
    }

    @Override
    public void serialize(ValueOutput output) {
        output.store(Constants.MOD_ID + ":mana_storage", this.codec(), this);
    }

    @Override
    public void deserialize(ValueInput input) {
        input.read(Constants.MOD_ID + ":mana_storage", this.codec()).ifPresent(this::copyFrom);
    }
}
