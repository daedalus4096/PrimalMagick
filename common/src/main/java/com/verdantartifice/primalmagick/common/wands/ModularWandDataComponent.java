package com.verdantartifice.primalmagick.common.wands;

import com.google.common.base.Preconditions;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.mana.ManaStorageDataComponent;
import com.verdantartifice.primalmagick.common.components.SpellContainerDataComponent;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import net.minecraft.world.item.enchantment.Enchantable;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * Data component identifying an item as a modularly constructed wand.
 *
 * @param formFactor the form factor of wand identified by this item (e.g. whether the item is a staff)
 * @param composition the components making up the wand
 * @param glamour the appearance-altering glamours applied to the wand
 */
public record ModularWandDataComponent(@NotNull FormFactor formFactor, @NotNull Composition composition, @NotNull Glamour glamour) implements TooltipProvider {
    public static final ModularWandDataComponent BASIC = new ModularWandDataComponent(FormFactor.WAND, Composition.BASIC, Glamour.EMPTY);

    public static final Codec<ModularWandDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            FormFactor.CODEC.fieldOf("formFactor").forGetter(ModularWandDataComponent::formFactor),
            Composition.CODEC.fieldOf("composition").forGetter(ModularWandDataComponent::composition),
            Glamour.CODEC.fieldOf("glamour").forGetter(ModularWandDataComponent::glamour)
        ).apply(instance, ModularWandDataComponent::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, ModularWandDataComponent> STREAM_CODEC = StreamCodec.composite(
            FormFactor.STREAM_CODEC, ModularWandDataComponent::formFactor,
            Composition.STREAM_CODEC, ModularWandDataComponent::composition,
            Glamour.STREAM_CODEC, ModularWandDataComponent::glamour,
            ModularWandDataComponent::new);

    public ItemStack apply(@NotNull ItemStack stack) {
        stack.set(DataComponentsPM.MODULAR_WAND.get(), this);
        stack.set(DataComponents.RARITY, this.composition.rarity());
        stack.set(DataComponents.ENCHANTABLE, new Enchantable(this.composition.enchantability()));
        if (!stack.has(DataComponentsPM.MANA_STORAGE.get())) {
            // Only set mana storage if the stack doesn't already have one; this might just be a glamour update
            stack.set(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.emptyWand(this));
        }
        if (!stack.has(DataComponentsPM.SPELL_CONTAINER.get())) {
            // Only set a spell container if the stack doesn't already have one; this might just be a glamour update
            stack.set(DataComponentsPM.SPELL_CONTAINER.get(), SpellContainerDataComponent.emptyContainer(this));
        }
        if (this.formFactor == FormFactor.STAFF) {
            // Apply tool and weapon components if the resulting item is a staff
            stack.set(DataComponents.ATTRIBUTE_MODIFIERS, IStaff.createAttributes(5, -2.4));
            stack.set(DataComponents.TOOL, IStaff.createToolProperties());
        }
        return stack;
    }

    public ItemStackTemplate createTemplate(@NotNull Item item) {
        DataComponentPatch.Builder builder = DataComponentPatch.builder()
                .set(DataComponentsPM.MODULAR_WAND.get(), this)
                .set(DataComponents.RARITY, this.composition.rarity())
                .set(DataComponents.ENCHANTABLE, new Enchantable(this.composition.enchantability()))
                .set(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.emptyWand(this))
                .set(DataComponentsPM.SPELL_CONTAINER.get(), SpellContainerDataComponent.emptyContainer(this));
        if (this.formFactor == FormFactor.STAFF) {
            builder.set(DataComponents.ATTRIBUTE_MODIFIERS, IStaff.createAttributes(5, -2.4));
            builder.set(DataComponents.TOOL, IStaff.createToolProperties());
        }
        return new ItemStackTemplate(item, builder.build());
    }

    @NotNull
    public Appearance appearance() {
        return switch (this.formFactor) {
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
    public Component name() {
        String template = switch (this.formFactor) {
            case WAND -> "item.primalmagick.modular_wand";
            case STAFF -> "item.primalmagick.modular_staff";
        };
        return Component.translatable(
                template,
                Component.translatable(this.composition.gem.getNameTranslationKey()),
                Component.translatable(this.composition.cap.getNameTranslationKey()),
                Component.translatable(this.composition.core.getNameTranslationKey()));
    }

    @NotNull
    public ModularWandDataComponent with(@NotNull FormFactor formFactor) {
        return new ModularWandDataComponent(Preconditions.checkNotNull(formFactor), this.composition, this.glamour);
    }

    @NotNull
    public ModularWandDataComponent with(@NotNull Composition composition) {
        return new ModularWandDataComponent(this.formFactor, Preconditions.checkNotNull(composition), this.glamour);
    }

    @NotNull
    public ModularWandDataComponent with(@NotNull Glamour glamour) {
        return new ModularWandDataComponent(this.formFactor, this.composition, Preconditions.checkNotNull(glamour));
    }

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer,
                             @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        if (!this.glamour.isEmpty()) {
            consumer.accept(Component.translatable("tooltip.primalmagick.glamoured").withStyle(ChatFormatting.DARK_AQUA));
        }
    }

    /**
     * The component composition of a modular wand, or the pieces from which it's made.
     *
     * @param core the core type of the wand
     * @param cap the cap type of the wand
     * @param gem the gem type of the wand
     */
    public record Composition(@NotNull WandCore core, @NotNull WandCap cap, @NotNull WandGem gem) {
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
            // A modular wand's unenchanted rarity is the highest of those of its components
            Rarity retVal = Rarity.COMMON;
            if (core.getRarity().compareTo(retVal) > 0) {
                retVal = core.getRarity();
            }
            if (cap.getRarity().compareTo(retVal) > 0) {
                retVal = cap.getRarity();
            }
            if (gem.getRarity().compareTo(retVal) > 0) {
                retVal = gem.getRarity();
            }
            return retVal;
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
