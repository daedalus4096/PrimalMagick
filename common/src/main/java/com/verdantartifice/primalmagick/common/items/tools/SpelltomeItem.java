package com.verdantartifice.primalmagick.common.items.tools;

import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.components.MoreInfoDataComponent;
import com.verdantartifice.primalmagick.common.components.SpellContainerDataComponent;
import com.verdantartifice.primalmagick.common.misc.DeviceTier;
import com.verdantartifice.primalmagick.common.misc.ITieredDevice;
import com.verdantartifice.primalmagick.common.sounds.SoundsPM;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.equipment.Equippable;

public abstract class SpelltomeItem extends Item implements ITieredDevice {
    private final DeviceTier tier;

    public SpelltomeItem(DeviceTier tier, Item.Properties pProperties) {
        super(pProperties
                .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.OFFHAND).setDamageOnHurt(false).setEquipSound(SoundsPM.PAGE.getHolder()).build())
                .component(DataComponentsPM.SPELL_CONTAINER.get(), SpellContainerDataComponent.emptyContainer(getSpellCapacity(tier)))
                .component(DataComponentsPM.MORE_INFO.get(), MoreInfoDataComponent.INSTANCE));
        this.tier = tier;
    }

    @Override
    public DeviceTier getDeviceTier() {
        return this.tier;
    }

    protected static int getSpellCapacity(DeviceTier tier) {
        return tier == null ? 0 : switch (tier) {
            case BASIC -> 1;
            case ENCHANTED -> 2;
            case FORBIDDEN -> 3;
            case HEAVENLY, CREATIVE -> 4;
        };
    }
}
