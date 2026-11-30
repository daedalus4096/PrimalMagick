package com.verdantartifice.primalmagick.test.enchantments;

import com.verdantartifice.primalmagick.common.wands.CompositionType;
import com.verdantartifice.primalmagick.common.wands.IStaff;
import com.verdantartifice.primalmagick.common.wands.ModularWandDataComponent;
import com.verdantartifice.primalmagick.common.wands.WandCap;
import com.verdantartifice.primalmagick.common.wands.WandCore;
import com.verdantartifice.primalmagick.common.wands.WandGem;
import com.verdantartifice.primalmagick.test.AbstractBaseTest;
import net.minecraft.core.registries.Registries;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;

import java.util.stream.StreamSupport;

public class CasterEnchantingTests extends AbstractBaseTest {
    public static void caster_can_be_enchanted(GameTestHelper helper, Item item) {
        // Get a stream of all possible enchantments for the enchanting table
        var possibleEnchants = helper.getLevel().registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getTagOrEmpty(EnchantmentTags.IN_ENCHANTING_TABLE);
        var possibleEnchantsStream = StreamSupport.stream(possibleEnchants.spliterator(), false);

        // Create an item stack for this test's caster item
        ItemStack casterStack = new ItemStack(item);
        CompositionType type = item instanceof IStaff ? CompositionType.STAFF : CompositionType.WAND;
        ModularWandDataComponent.Composition composition = new ModularWandDataComponent.Composition(WandCore.PRIMAL, WandCap.HEXIUM, WandGem.WIZARD);
        ModularWandDataComponent wandDataComponent = new ModularWandDataComponent(type, composition, ModularWandDataComponent.Glamour.EMPTY);
        wandDataComponent.apply(casterStack);

        // Confirm that enchantments are possible for the given caster item
        var enchList = EnchantmentHelper.selectEnchantment(helper.getLevel().getRandom(), casterStack, 30, possibleEnchantsStream);
        assertFalse(helper, enchList.isEmpty(), "No enchantments found for caster stack");

        helper.succeed();
    }
}
