package com.verdantartifice.primalmagick.common.entities.spell_pylons;

import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.menus.SpellPylonHeavenlyMenu;
import com.verdantartifice.primalmagick.common.wands.WandCap;
import com.verdantartifice.primalmagick.common.wands.WandGem;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

/**
 * Entity definition for an enchanted spell pylon, the lowest tier of pylon.
 *
 * @see AbstractSpellPylonEntity
 * @author Daedalus4096
 */
public class EnchantedSpellPylonEntity extends AbstractSpellPylonEntity {
    public EnchantedSpellPylonEntity(EntityType<? extends EnchantedSpellPylonEntity> type, Level level) {
        super(type, level);
    }

    @Override
    protected ItemStackTemplate getDropItemInner() {
        return new ItemStackTemplate(ItemsPM.ENCHANTED_SPELL_PYLON.get());
    }

    @Override
    protected int getMaxManaCapacityValue() {
        return WandGem.ADEPT.getCapacity();
    }

    @Override
    protected int getMaxManaTransferRate() {
        return WandCap.PRIMALITE.getSiphonAmount();
    }

    @Override
    public AbstractContainerMenu createMenu(final int containerId, @NotNull final Inventory inventory) {
        // TODO Use tier-appropriate menu
        return new SpellPylonHeavenlyMenu(containerId, inventory, this);
    }
}
