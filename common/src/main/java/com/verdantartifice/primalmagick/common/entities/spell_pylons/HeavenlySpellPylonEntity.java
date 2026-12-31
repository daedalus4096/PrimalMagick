package com.verdantartifice.primalmagick.common.entities.spell_pylons;

import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.wands.WandCap;
import com.verdantartifice.primalmagick.common.wands.WandGem;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

/**
 * Entity definition for a heavenly spell pylon, the highest tier of pylon.
 *
 * @see AbstractSpellPylonEntity
 * @author Daedalus4096
 */
public class HeavenlySpellPylonEntity extends AbstractSpellPylonEntity {
    public HeavenlySpellPylonEntity(EntityType<? extends HeavenlySpellPylonEntity> type, Level level) {
        super(type, level);
    }

    @Override
    @NotNull
    public HumanoidArm getMainArm() {
        return HumanoidArm.RIGHT;
    }

    @Override
    protected ItemStackTemplate getDropItemInner() {
        return new ItemStackTemplate(ItemsPM.HEAVENLY_SPELL_PYLON.get());
    }

    @Override
    protected int getMaxManaCapacityValue() {
        return WandGem.ARCHMAGE.getCapacity();
    }

    @Override
    protected int getMaxManaTransferRate() {
        return WandCap.HALLOWSTEEL.getSiphonAmount();
    }
}
