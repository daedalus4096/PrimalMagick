package com.verdantartifice.primalmagick.common.items.wands;

import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.enchantments.EnchantmentHelperPM;
import com.verdantartifice.primalmagick.common.enchantments.EnchantmentsPM;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.common.wands.CompositionType;
import com.verdantartifice.primalmagick.common.wands.IManaContainer;
import com.verdantartifice.primalmagick.common.wands.IStaff;
import com.verdantartifice.primalmagick.common.wands.ManaManager;
import com.verdantartifice.primalmagick.common.wands.ModularWandDataComponent;
import com.verdantartifice.primalmagick.common.wands.WandCap;
import com.verdantartifice.primalmagick.common.wands.WandCore;
import com.verdantartifice.primalmagick.common.wands.WandGem;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;
import java.util.stream.Collectors;

/**
 * Item definition for a modular wand.  Modular wands are made up of cores, caps, and gems, and their
 * properties are determined by those components.
 * 
 * @author Daedalus4096
 */
public abstract class ModularWandItem extends AbstractWandItem {
    protected static final int BASE_CORE_REGEN_PER_TICK = 5;

    public ModularWandItem(Properties properties) {
        super(properties);
    }

    @Override
    public int getMaxMana(ItemStack stack, @Nullable Source source) {
        // The maximum amount of mana a wand can hold is determined by its gem
        if (stack == null || !stack.has(DataComponentsPM.MODULAR_WAND.get())) {
            return MundaneWandItem.MAX_MANA;
        }
        WandGem gem = stack.getOrDefault(DataComponentsPM.MODULAR_WAND.get(), ModularWandDataComponent.BASIC).composition().gem();
        if (gem.getCapacity() == IManaContainer.INFINITE_MANA) {
            return IManaContainer.INFINITE_MANA;
        } else {
            return gem.getCapacity();
        }
    }
    
    @Override
    public int getBaseCostModifier(ItemStack stack) {
        // The base mana cost modifier of a wand is determined by its cap
        if (stack == null || !stack.has(DataComponentsPM.MODULAR_WAND.get())) {
            return 0;
        } else {
            return stack.getOrDefault(DataComponentsPM.MODULAR_WAND.get(), ModularWandDataComponent.BASIC).composition().cap().getBaseCostModifier();
        }
    }
    
    @Override
    public int getSiphonAmount(ItemStack stack) {
        // The siphon amount of a wand is determined by its cap
        if (stack == null || !stack.has(DataComponentsPM.MODULAR_WAND.get())) {
            return WandCap.IRON.getSiphonAmount();
        } else {
            return stack.getOrDefault(DataComponentsPM.MODULAR_WAND.get(), ModularWandDataComponent.BASIC).composition().cap().getSiphonAmount();
        }
    }

    @Override
    public boolean isGlamoured(@NotNull ItemStack stack) {
        return stack.has(DataComponentsPM.MODULAR_WAND.get()) &&
                !stack.getOrDefault(DataComponentsPM.MODULAR_WAND.get(), ModularWandDataComponent.BASIC).glamour().isEmpty();
    }

    @Override
    @NotNull
    public Component getName(@NotNull ItemStack stack) {
        // A modular wand's display name is determined by its components (e.g. "Apprentice's Iron-Shod Heartwood Wand")
        if (stack.has(DataComponentsPM.MODULAR_WAND.get())) {
            return stack.getOrDefault(DataComponentsPM.MODULAR_WAND.get(), ModularWandDataComponent.BASIC).name();
        } else {
            return Component.translatable("item.primalmagick.modular_wand.invalid");
        }
    }
    
    public static void registerCreativeTabItems(CreativeModeTab.ItemDisplayParameters params, CreativeModeTab.Output output, Supplier<? extends ItemLike> itemSupplier) {
        Item item = itemSupplier.get().asItem();
        if (item instanceof ModularWandItem wandItem) {
            CompositionType type = item instanceof IStaff ? CompositionType.STAFF : CompositionType.WAND;
            output.accept(ModularWandDataComponent.BASIC.with(type).apply(new ItemStack(wandItem)));
            output.accept(ModularWandDataComponent.BASIC.with(type).with(ModularWandDataComponent.Composition.BASIC.with(WandGem.CREATIVE)).apply(new ItemStack(wandItem)));
        }
    }

    protected int getCoreRegenPerTick(ItemStack wandStack, LivingEntity wielderEntity) {
        return BASE_CORE_REGEN_PER_TICK + EnchantmentHelperPM.getEquippedEnchantmentLevel(wielderEntity, EnchantmentsPM.PONDERING);
    }
    
    @Override
    public void inventoryTick(@NotNull ItemStack stack, @NotNull ServerLevel worldIn, @NotNull Entity entityIn, EquipmentSlot slot) {
        super.inventoryTick(stack, worldIn, entityIn, slot);
        
        // Smoothly regenerate one mana per second for core-aligned sources
        if (stack.has(DataComponentsPM.MODULAR_WAND.get()) && entityIn instanceof Player player) {
            WandCore core = stack.getOrDefault(DataComponentsPM.MODULAR_WAND.get(), ModularWandDataComponent.BASIC).composition().core();
            int regenAmount = this.getCoreRegenPerTick(stack, player);
            for (Source alignedSource : core.getAlignedSources()) {
                int maxMana = ManaManager.getMaxMana(player, alignedSource);
                int curMana = ManaManager.getMana(player, alignedSource);
                double targetMax = (0.1D * maxMana);
                if (maxMana != IManaContainer.INFINITE_MANA && curMana < targetMax) {
                    ManaManager.addMana(player, stack, alignedSource, regenAmount, (int)targetMax);
                }
            }
        }
    }
    
    protected int getCoreSpellSlotCount(@Nullable WandCore core) {
        return (core == null) ? 0 : core.getSpellSlots();
    }

    @Override
    public Component getSpellCapacityText(ItemStack stack) {
        if (stack == null || !stack.has(DataComponentsPM.MODULAR_WAND.get())) {
            return Component.translatable("tooltip.primalmagick.spells.capacity", 0);
        } else {
            WandCore core = stack.getOrDefault(DataComponentsPM.MODULAR_WAND.get(), ModularWandDataComponent.BASIC).composition().core();
            int baseSlots = this.getCoreSpellSlotCount(core);
            Source bonusSlot = core.getBonusSlot();
            if (bonusSlot == null) {
                return Component.translatable("tooltip.primalmagick.spells.capacity", baseSlots);
            } else {
                Component bonusText = Component.translatable(bonusSlot.getNameTranslationKey());
                return Component.translatable("tooltip.primalmagick.spells.capacity_with_bonus", baseSlots, bonusText);
            }
        }
    }

    @Override
    public boolean canAddSpell(ItemStack stack, SpellPackage spell) {
        if (stack == null || spell == null || spell.payload() == null) {
            return false;
        }
        
        // The number of spells which can be inscribed onto a wand is determined by its core
        if (!stack.has(DataComponentsPM.MODULAR_WAND.get())) {
            return false;
        }

        // Determine the payload sources of all spells to be included in the given wand
        List<Source> spellSources = this.getSpells(stack).stream()
                .filter(p -> (p != null && p.payload() != null))
                .map(p -> p.payload().getComponent().getSource())
                .collect(Collectors.toCollection(ArrayList::new));
        spellSources.add(spell.payload().getComponent().getSource());

        WandCore core = stack.getOrDefault(DataComponentsPM.MODULAR_WAND.get(), ModularWandDataComponent.BASIC).composition().core();
        int coreSlots = this.getCoreSpellSlotCount(core);
        if (spellSources.size() < coreSlots + 1) {
            // If the spells fit in the base slots without the bonus, then it's fine
            return true;
        } else if (spellSources.size() > coreSlots + 1) {
            // If the bonus slot wouldn't be enough to make them fit, then reject
            return false;
        } else {
            // If using exactly the slot count plus bonus slot, only allow if one of the spells is of the same source as the bonus
            return core.getBonusSlot() != null && spellSources.contains(core.getBonusSlot());
        }
    }

}
