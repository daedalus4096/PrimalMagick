package com.verdantartifice.primalmagick.common.menus.slots;

import com.verdantartifice.primalmagick.common.advancements.criterion.CriteriaTriggersPM;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.research.ResearchManager;
import com.verdantartifice.primalmagick.common.research.keys.RuneEnchantmentKey;
import com.verdantartifice.primalmagick.common.runes.Rune;
import com.verdantartifice.primalmagick.common.runes.RuneManager;
import com.verdantartifice.primalmagick.common.stats.StatsManager;
import com.verdantartifice.primalmagick.common.stats.StatsPM;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Custom GUI slot for runescribing results.
 * 
 * @author Daedalus4096
 */
public class RunescribingResultSlot extends Slot {
    protected final Player player;
    protected final Container inputInventory;

    public RunescribingResultSlot(Player player, Container inputInv, Container outputInv, int index, int xPosition, int yPosition) {
        super(outputInv, index, xPosition, yPosition);
        this.player = player;
        this.inputInventory = inputInv;
    }

    @Override
    public boolean mayPlace(@NotNull ItemStack stack) {
        return false;
    }
    
    @Override
    protected void checkTakeAchievements(@NotNull ItemStack stack) {
        super.checkTakeAchievements(stack);
        
        Level level = this.player.level();
        if (!level.isClientSide()) {
            List<Rune> runes = RuneManager.getRunes(stack);

            // Only credit the rune enchantments the runes actually applied. Recompute them with the incompatibility filter
            // the menu uses, then keep only those that ended up on the result at the runes' level and that the base item
            // in the altar didn't already have at that level. The merge into the base item's enchantments can block a
            // rune enchantment or leave an existing one unchanged.
            ItemEnchantments original = this.inputInventory.getItem(0).getEnchantments();
            ItemEnchantments result = stack.getEnchantments();
            Set<Holder<Enchantment>> enchants = RuneManager.getRuneEnchantments(level.registryAccess(), runes, stack, this.player, true).entrySet().stream()
                    .filter(entry -> result.getLevel(entry.getKey()) >= entry.getValue() && original.getLevel(entry.getKey()) < entry.getValue())
                    .map(Map.Entry::getKey)
                    .collect(Collectors.toSet());

            if (this.player instanceof ServerPlayer serverPlayer) {
                // Increment the player's runescribing craft stat
                StatsManager.incrementValue(serverPlayer, StatsPM.ITEMS_RUNESCRIBED, stack.getCount());
                
                // Award appropriate expertise and advancements for each enchant
                enchants.forEach(enchant -> CriteriaTriggersPM.RUNESCRIBING.get().trigger(serverPlayer, enchant));
                
                // Assemble a frequency map of runes that go into the found enchants to determine which runes were used more than once
                Map<Rune, Integer> outputFrequencyMap = enchants.stream()
                        .filter(ench -> RuneManager.hasRuneDefinition(level.registryAccess(), ench))
                        .flatMap(ench -> RuneManager.getRuneDefinition(level.registryAccess(), ench).get().getRunes().stream())
                        .collect(Collectors.groupingBy(Function.identity(), Collectors.summingInt(element -> 1)));
                Map<Rune, Integer> inputFrequencyMap = runes.stream()
                        .collect(Collectors.groupingBy(Function.identity(), Collectors.summingInt(element -> 1)));
                inputFrequencyMap.keySet().stream()
                        .map(rune -> Map.entry(rune, Math.max(0, 1 + outputFrequencyMap.getOrDefault(rune, 0) - inputFrequencyMap.get(rune))))
                        .forEach(entry -> CriteriaTriggersPM.RUNE_USE_COUNT.get().trigger(serverPlayer, entry.getKey(), entry.getValue()));
            }

            // Grant the player rune enchantment research for each rune enchantment imbued
            if (!enchants.isEmpty() && !ResearchManager.isResearchComplete(this.player, ResearchEntries.UNLOCK_RUNE_ENCHANTMENTS)) {
                ResearchManager.completeResearch(this.player, ResearchEntries.UNLOCK_RUNE_ENCHANTMENTS);
            }
            enchants.forEach(enchant -> ResearchManager.completeResearch(this.player, new RuneEnchantmentKey(enchant)));
        }
    }
    
    @Override
    public void onTake(@NotNull Player thePlayer, @NotNull ItemStack stack) {
        // Handle crafting side effects
        this.checkTakeAchievements(stack);
        
        // Consume inputs
        for (int index = 0; index < this.inputInventory.getContainerSize(); index++) {
            ItemStack materialStack = this.inputInventory.getItem(index);
            if (!materialStack.isEmpty()) {
                this.inputInventory.removeItem(index, 1);
            }
        }
    }

    @Override
    protected void onQuickCraft(@NotNull ItemStack stack, int amount) {
        // Handle crafting side effects
        this.checkTakeAchievements(stack);
    }
}
