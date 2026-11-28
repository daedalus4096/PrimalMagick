package com.verdantartifice.primalmagick.common.wands;

import com.google.common.base.Preconditions;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.items.wands.IHasWandComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Rarity;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;

/**
 * Data component identifying an item as a modularly constructed wand.
 *
 * @param type the type of wand identified by this item (e.g. whether the item is a staff)
 * @param composition the components making up the wand
 * @param glamour the appearance-altering glamours applied to the wand
 */
public record ModularWandDataComponent(@NotNull CompositionType type, @NotNull Composition composition, @NotNull Glamour glamour) {
    public static final ModularWandDataComponent BASIC = new ModularWandDataComponent(CompositionType.WAND, Composition.BASIC, Glamour.EMPTY);

    public static final Codec<ModularWandDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            CompositionType.CODEC.fieldOf("type").forGetter(ModularWandDataComponent::type),
            Composition.CODEC.fieldOf("composition").forGetter(ModularWandDataComponent::composition),
            Glamour.CODEC.fieldOf("glamour").forGetter(ModularWandDataComponent::glamour)
        ).apply(instance, ModularWandDataComponent::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, ModularWandDataComponent> STREAM_CODEC = StreamCodec.composite(
            CompositionType.STREAM_CODEC, ModularWandDataComponent::type,
            Composition.STREAM_CODEC, ModularWandDataComponent::composition,
            Glamour.STREAM_CODEC, ModularWandDataComponent::glamour,
            ModularWandDataComponent::new);

    @NotNull
    public Appearance appearance() {
        return switch (this.type) {
            case WAND -> new Appearance(
                    glamour.core.orElse(composition.core).getWandModelResourceLocationNamespace(),
                    glamour.cap.orElse(composition.cap).getWandModelResourceLocationNamespace(),
                    glamour.gem.orElse(composition.gem).getModelResourceLocationNamespace());
            case STAFF -> new Appearance(
                    glamour.core.orElse(composition.core).getStaffModelResourceLocationNamespace(),
                    glamour.cap.orElse(composition.cap).getStaffModelResourceLocationNamespace(),
                    glamour.gem.orElse(composition.gem).getModelResourceLocationNamespace());
        };
    }

    @NotNull
    public ModularWandDataComponent with(@NotNull CompositionType type) {
        return new ModularWandDataComponent(Preconditions.checkNotNull(type), this.composition, this.glamour);
    }

    @NotNull
    public ModularWandDataComponent with(@NotNull Composition composition) {
        return new ModularWandDataComponent(this.type, Preconditions.checkNotNull(composition), this.glamour);
    }

    @NotNull
    public ModularWandDataComponent with(@NotNull Glamour glamour) {
        return new ModularWandDataComponent(this.type, this.composition, Preconditions.checkNotNull(glamour));
    }

    /**
     * The component composition of a modular wand, or the pieces from which it's made.
     *
     * @param core the core type of the wand
     * @param cap the cap type of the wand
     * @param gem the gem type of the wand
     */
    public record Composition(WandCore core, WandCap cap, WandGem gem) {
        public static final Composition BASIC = new Composition(WandCore.HEARTWOOD, WandCap.IRON, WandGem.APPRENTICE);

        public static final Codec<Composition> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                WandCore.CODEC.fieldOf("core").forGetter(Composition::core),
                WandCap.CODEC.fieldOf("cap").forGetter(Composition::cap),
                WandGem.CODEC.fieldOf("gem").forGetter(Composition::gem)
            ).apply(instance, Composition::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, Composition> STREAM_CODEC = StreamCodec.composite(
                WandCore.STREAM_CODEC, Composition::core,
                WandCap.STREAM_CODEC, Composition::cap,
                WandGem.STREAM_CODEC, Composition::gem,
                Composition::new);

        @NotNull
        public Rarity rarity() {
            return IHasWandComponents.calculateRarity(this.core, this.cap, this.gem);
        }

        public int enchantability() {
            return this.core.getEnchantability() + this.cap.getEnchantability() + this.gem.getEnchantability();
        }

        @NotNull
        public Composition with(@NotNull WandCore core) {
            return new Composition(Preconditions.checkNotNull(core), this.cap, this.gem);
        }

        @NotNull
        public Composition with(@NotNull WandCap cap) {
            return new Composition(this.core, Preconditions.checkNotNull(cap), this.gem);
        }

        @NotNull
        public Composition with(@NotNull WandGem gem) {
            return new Composition(this.core, this.cap, Preconditions.checkNotNull(gem));
        }
    }

    /**
     * The appearance-altering glamour applied to the wand.
     *
     * @param core the overriding core to be shown in the wand's appearance, if any
     * @param cap the overriding cap to be shown in the wand's appearance, if any
     * @param gem the overriding gem to be shown in the wand's appearance, if any
     */
    public record Glamour(@NotNull Optional<WandCore> core, @NotNull Optional<WandCap> cap, @NotNull Optional<WandGem> gem) {
        public static final Glamour EMPTY = new Glamour(Optional.empty(), Optional.empty(), Optional.empty());

        public static final Codec<Glamour> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                WandCore.CODEC.optionalFieldOf("core").forGetter(Glamour::core),
                WandCap.CODEC.optionalFieldOf("cap").forGetter(Glamour::cap),
                WandGem.CODEC.optionalFieldOf("gem").forGetter(Glamour::gem)
            ).apply(instance, Glamour::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, Glamour> STREAM_CODEC = StreamCodec.composite(
                WandCore.STREAM_CODEC.apply(ByteBufCodecs::optional), Glamour::core,
                WandCap.STREAM_CODEC.apply(ByteBufCodecs::optional), Glamour::cap,
                WandGem.STREAM_CODEC.apply(ByteBufCodecs::optional), Glamour::gem,
                Glamour::new);

        public boolean isEmpty() {
            return this.core.isEmpty() && this.cap.isEmpty() && this.gem.isEmpty();
        }

        @NotNull
        public Glamour withCore(@NotNull Optional<WandCore> core) {
            return new Glamour(Preconditions.checkNotNull(core), this.cap, this.gem);
        }

        @NotNull
        public Glamour withCap(@NotNull Optional<WandCap> cap) {
            return new Glamour(this.core, Preconditions.checkNotNull(cap), this.gem);
        }

        @NotNull
        public Glamour withGem(@NotNull Optional<WandGem> gem) {
            return new Glamour(this.core, this.cap, Preconditions.checkNotNull(gem));
        }
    }
}
