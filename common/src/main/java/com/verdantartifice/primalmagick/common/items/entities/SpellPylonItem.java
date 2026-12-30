package com.verdantartifice.primalmagick.common.items.entities;

import com.verdantartifice.primalmagick.common.entities.spell_pylons.AbstractSpellPylonEntity;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;

import java.util.Optional;

public class SpellPylonItem<T extends AbstractSpellPylonEntity> extends AbstractBlockLikeEntityItem<T> {
    public SpellPylonItem(EntityType<T> entityType, Item.Properties properties) {
        super(entityType, properties);
    }

    @Override
    protected Optional<SoundEvent> getPlacementSound() {
        return Optional.of(SoundEvents.AMETHYST_BLOCK_PLACE);
    }
}
