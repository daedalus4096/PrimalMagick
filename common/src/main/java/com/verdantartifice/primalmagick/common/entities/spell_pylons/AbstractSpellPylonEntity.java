package com.verdantartifice.primalmagick.common.entities.spell_pylons;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.level.Level;

public abstract class AbstractSpellPylonEntity extends LivingEntity {
    protected AbstractSpellPylonEntity(EntityType<? extends AbstractSpellPylonEntity> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder getAttributeModifiers() {
        return createLivingAttributes().add(Attributes.MAX_HEALTH, 10.0D).add(Attributes.STEP_HEIGHT, 0.0D).add(Attributes.FOLLOW_RANGE, 16.0D);
    }
}
