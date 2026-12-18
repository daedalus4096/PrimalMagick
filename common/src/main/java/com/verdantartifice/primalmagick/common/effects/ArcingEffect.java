package com.verdantartifice.primalmagick.common.effects;

import com.mojang.logging.LogUtils;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

/**
 * Definition of a mob effect type which damages the afflicted's nearby teammates with lightning, but not the afflicted
 * themselves.
 *
 * @author Daedalus4096
 */
public class ArcingEffect extends MobEffect {
    public static final int DAMAGE_INTERVAL = 40;
    private static final Logger LOGGER = LogUtils.getLogger();

    public ArcingEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void applyInstantenousEffect(@NotNull ServerLevel level, @Nullable Entity source, @Nullable Entity owner, @NotNull LivingEntity mob, int amplification, double scale) {
        // TODO Do an instant pulse with the indirect damage type upon application to generate correct anger in the targets
        LOGGER.warn("Applying instant Arcing pulse to {}", mob);
        super.applyInstantenousEffect(level, source, owner, mob, amplification, scale);
    }

    @Override
    public boolean applyEffectTick(@NotNull ServerLevel level, @NotNull LivingEntity mob, int amplification) {
        // TODO Subsequent pulses should use unattributed damage, since the original source of the effect is not available at this point
        LOGGER.warn("Ticking periodic Arcing pulse to {}", mob);
        return super.applyEffectTick(level, mob, amplification);
    }

    @Override
    public boolean shouldApplyEffectTickThisTick(int tickCount, int amplification) {
        if (tickCount <= 0) {
            // Skip the first periodic tick in favor of the manually-triggered instant effect, to establish anger
            return false;
        }
        int interval = DAMAGE_INTERVAL >> amplification;
        return interval > 0 ? tickCount % interval == 0 : true;
    }
}
