package com.verdantartifice.primalmagick.common.components;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.client.util.ClientUtils;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.spells.SpellManager;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.common.wands.FormFactor;
import com.verdantartifice.primalmagick.common.wands.ModularWandDataComponent;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipProvider;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.function.Consumer;
import java.util.stream.Collectors;

/**
 * Data component for items that can be inscribed with castable spells, such as modular wands or spelltomes.
 *
 * @param baseCapacity the number of spells that can be inscribed, regardless of spell payload source
 * @param bonusCapacitySource if present, contains the source which this container may hold a single bonus spell of
 * @param spells the list of inscribed spells
 * @param activeIndex the list index of the currently selected spell in this container, if any
 * @author Daedalus4096
 */
public record SpellContainerDataComponent(int baseCapacity, @NotNull Optional<Source> bonusCapacitySource, @NotNull List<SpellPackage> spells, int activeIndex) implements TooltipProvider {
    public static Codec<SpellContainerDataComponent> codec() {
        return RecordCodecBuilder.create(instance -> instance.group(
                Codec.INT.fieldOf("baseCapacity").forGetter(SpellContainerDataComponent::baseCapacity),
                Source.CODEC.optionalFieldOf("bonusCapacitySource").forGetter(SpellContainerDataComponent::bonusCapacitySource),
                SpellPackage.codec().listOf().fieldOf("spells").forGetter(SpellContainerDataComponent::spells),
                Codec.INT.fieldOf("activeIndex").forGetter(SpellContainerDataComponent::activeIndex)
            ).apply(instance, SpellContainerDataComponent::new));
    }

    public static StreamCodec<RegistryFriendlyByteBuf, SpellContainerDataComponent> streamCodec() {
        return StreamCodec.composite(
                ByteBufCodecs.VAR_INT, SpellContainerDataComponent::baseCapacity,
                Source.STREAM_CODEC.apply(ByteBufCodecs::optional), SpellContainerDataComponent::bonusCapacitySource,
                SpellPackage.streamCodec().apply(ByteBufCodecs.list()), SpellContainerDataComponent::spells,
                ByteBufCodecs.VAR_INT, SpellContainerDataComponent::activeIndex,
                SpellContainerDataComponent::new);
    }

    public static final int NO_SPELL_SELECTED = -1;
    public static final int OTHER_HAND_SELECTED = -2;

    public static final SpellContainerDataComponent EMPTY = new SpellContainerDataComponent(0, Optional.empty(), List.of(), NO_SPELL_SELECTED);

    public SpellContainerDataComponent {
        Preconditions.checkArgument(baseCapacity >= 0);
        spells = ImmutableList.copyOf(spells);
        activeIndex = Mth.clamp(activeIndex, OTHER_HAND_SELECTED, spells.size() - 1);
    }

    public SpellContainerDataComponent(int baseCapacity, @NotNull List<SpellPackage> spells, int activeIndex) {
        this(baseCapacity, Optional.empty(), spells, activeIndex);
    }

    public SpellContainerDataComponent(int baseCapacity, @NotNull Source bonusCapacitySource, @NotNull List<SpellPackage> spells, int activeIndex) {
        this(baseCapacity, Optional.of(bonusCapacitySource), spells, activeIndex);
    }

    @NotNull
    public static SpellContainerDataComponent emptyContainer(int capacity) {
        return new SpellContainerDataComponent(capacity, Optional.empty(), List.of(), NO_SPELL_SELECTED);
    }

    @NotNull
    public static SpellContainerDataComponent emptyContainer(int capacity, @NotNull Source bonusSource) {
        return new SpellContainerDataComponent(capacity, Optional.of(bonusSource), List.of(), NO_SPELL_SELECTED);
    }

    @NotNull
    public static SpellContainerDataComponent emptyContainer(@NotNull ModularWandDataComponent wandComponent) {
        return new SpellContainerDataComponent(
                wandComponent.composition().core().getSpellSlots() * (wandComponent.formFactor() == FormFactor.STAFF ? 2 : 1),
                Optional.ofNullable(wandComponent.composition().core().getBonusSlot()),
                List.of(),
                NO_SPELL_SELECTED);
    }

    @NotNull
    public SpellContainerDataComponent withBaseCapacity(int baseCapacity) {
        return new SpellContainerDataComponent(baseCapacity, this.bonusCapacitySource, this.spells, this.activeIndex);
    }

    @NotNull
    public SpellContainerDataComponent withBonusCapacity(@NotNull Source bonusCapacitySource) {
        return new SpellContainerDataComponent(this.baseCapacity, Optional.of(bonusCapacitySource), this.spells, this.activeIndex);
    }

    @NotNull
    public SpellContainerDataComponent withNoBonusCapacity() {
        return new SpellContainerDataComponent(this.baseCapacity, Optional.empty(), this.spells, this.activeIndex);
    }

    @NotNull
    public SpellContainerDataComponent withSpells(@NotNull List<SpellPackage> spells) {
        return new SpellContainerDataComponent(this.baseCapacity, this.bonusCapacitySource, spells, this.activeIndex);
    }

    @NotNull
    public SpellContainerDataComponent withActiveIndex(int activeIndex) {
        return new SpellContainerDataComponent(this.baseCapacity, this.bonusCapacitySource, this.spells, activeIndex);
    }

    @NotNull
    public Component capacityText() {
        return this.bonusCapacitySource.map(
                source -> Component.translatable("tooltip.primalmagick.spells.capacity_with_bonus", this.baseCapacity, Component.translatable(source.getNameTranslationKey()))
        ).orElseGet(
                () -> Component.translatable("tooltip.primalmagick.spells.capacity", this.baseCapacity)
        );
    }

    @NotNull
    public Optional<SpellPackage> activeSpell() {
        if (this.activeIndex >= 0 && this.activeIndex < this.spells.size()) {
            return Optional.of(this.spells.get(this.activeIndex));
        } else {
            return Optional.empty();
        }
    }

    public boolean canAddSpell(@Nullable SpellPackage spell) {
        if (spell == null || spell.payload() == null) {
            return false;
        }

        // Determine the payload sources of all spells to be included in the given container
        List<Source> spellSources = this.spells.stream()
                .filter(p -> (p != null && p.payload() != null))
                .map(p -> p.payload().getComponent().getSource())
                .collect(Collectors.toCollection(ArrayList::new));
        spellSources.add(spell.payload().getComponent().getSource());

        if (spellSources.size() < this.baseCapacity + 1) {
            // If the spells fit in the base slots without the bonus, then it's fine
            return true;
        } else if (spellSources.size() > this.baseCapacity + 1) {
            // If the bonus slot wouldn't be enough to make them fit, then reject
            return false;
        } else {
            // If using exactly the slot count plus bonus slot, only allow if one of the spells is of the same source as the bonus
            return this.bonusCapacitySource.isPresent() && spellSources.contains(this.bonusCapacitySource.get());
        }
    }

    @NotNull
    public SpellContainerDataComponent addSpell(@Nullable SpellPackage spell) {
        if (this.canAddSpell(spell)) {
            int newIndex = this.spells.size();
            return this.withSpells(ImmutableList.<SpellPackage>builder().addAll(this.spells).add(spell).build()).withActiveIndex(newIndex);
        } else {
            return this;
        }
    }

    @Override
    public void addToTooltip(@NotNull Item.TooltipContext tooltipContext, @NotNull Consumer<Component> consumer,
                             @NotNull TooltipFlag tooltipFlag, @NotNull DataComponentGetter dataComponentGetter) {
        Player player = Services.PLATFORM.isClientDist() ? ClientUtils.getCurrentPlayer() : null;
        boolean showDetails = Services.PLATFORM.isClientDist() && ClientUtils.hasShiftDown();
        if (showDetails) {
            // Add inscribed spell listing
            consumer.accept(Component.translatable("tooltip.primalmagick.spells.wand_header", this.capacityText()));
            if (this.spells.isEmpty()) {
                consumer.accept(Component.translatable("tooltip.primalmagick.spells.none"));
            } else {
                for (int index = 0; index < this.spells.size(); index++) {
                    SpellPackage spell = this.spells.get(index);
                    if (index == this.activeIndex) {
                        consumer.accept(Component.translatable("tooltip.primalmagick.spells.name_selected", spell.getDisplayName()));
                        spell.getDetailTooltip(dataComponentGetter, tooltipContext.registries(), player, true).forEach(consumer);
                    } else {
                        consumer.accept(Component.translatable("tooltip.primalmagick.spells.name_unselected", spell.getDisplayName()));
                    }
                }
            }
        } else {
            // Add active spell
            Component activeSpellName = this.activeSpell()
                    .map(SpellPackage::getDisplayName)
                    .orElse(Component.translatable("tooltip.primalmagick.none"));
            consumer.accept(Component.translatable("tooltip.primalmagick.spells.short_wand_header", activeSpellName));

            // FIXME Only show under correct circumstances
            // Add more info tooltip
            consumer.accept(Component.translatable("tooltip.primalmagick.more_info").withStyle(ChatFormatting.ITALIC, ChatFormatting.GRAY));
        }
    }
}
