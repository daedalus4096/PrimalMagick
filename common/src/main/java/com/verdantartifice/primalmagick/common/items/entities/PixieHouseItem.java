package com.verdantartifice.primalmagick.common.items.entities;

import com.verdantartifice.primalmagick.common.entities.EntityTypesPM;
import com.verdantartifice.primalmagick.common.entities.misc.PixieHouseEntity;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.Item;

import java.util.Optional;

public abstract class PixieHouseItem extends AbstractBlockLikeEntityItem<PixieHouseEntity> {
    public PixieHouseItem(Item.Properties pProperties) {
        super(EntityTypesPM.PIXIE_HOUSE.get(), pProperties);
    }

    @Override
    protected Optional<SoundEvent> getPlacementSound() {
        return Optional.of(SoundEvents.ARMOR_STAND_PLACE);
    }
}
