package com.verdantartifice.primalmagick.common.entities.spell_pylons;

import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

public class ForbiddenSpellPylonEntity extends AbstractSpellPylonEntity {
    public ForbiddenSpellPylonEntity(EntityType<? extends ForbiddenSpellPylonEntity> type, Level level) {
        super(type, level);
    }

    @Override
    @NotNull
    public HumanoidArm getMainArm() {
        return HumanoidArm.RIGHT;
    }
}
