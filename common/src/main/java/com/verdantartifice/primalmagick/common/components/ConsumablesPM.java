package com.verdantartifice.primalmagick.common.components;

import com.verdantartifice.primalmagick.common.sounds.SoundsPM;
import net.minecraft.world.item.component.Consumable;

public class ConsumablesPM {
    public static final Consumable DEFAULT_TOME = Consumable.builder().consumeSeconds(1.6F).sound(SoundsPM.PAGE.getHolder()).soundAfterConsume(SoundsPM.WRITING.getHolder()).hasConsumeParticles(false).build();
}
