package com.verdantartifice.primalmagick.common.effects;

import com.mojang.logging.LogUtils;
import com.verdantartifice.primalmagick.common.damagesource.DamageSourcesPM;
import com.verdantartifice.primalmagick.common.network.PacketHandler;
import com.verdantartifice.primalmagick.common.network.packets.fx.SpellBoltPacket;
import com.verdantartifice.primalmagick.common.sounds.SoundsPM;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.util.EntitySelectorsPM;
import com.verdantartifice.primalmagick.common.util.EntityUtils;
import net.minecraft.core.RegistryAccess;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.slf4j.Logger;

import java.util.List;

/**
 * Definition of a mob effect type which damages the afflicted's nearby teammates with lightning, but not the afflicted
 * themselves.
 *
 * @author Daedalus4096
 */
public class ArcingEffect extends MobEffect {
    public static final int DAMAGE_INTERVAL = 40;
    public static final double MAX_RANGE = 4.0D;
    private static final Logger LOGGER = LogUtils.getLogger();

    public ArcingEffect(MobEffectCategory category, int color) {
        super(category, color);
    }

    @Override
    public void applyInstantenousEffect(@NotNull ServerLevel level, @Nullable Entity source, @Nullable Entity owner, @NotNull LivingEntity mob, int amplification, double scale) {
        // Do an instant pulse with the indirect damage type upon application to generate correct anger in the targets
        LOGGER.warn("Applying instant Arcing pulse to {}", mob);
        doPulse(level, mob, source, owner);
        super.applyInstantenousEffect(level, source, owner, mob, amplification, scale);
    }

    @Override
    public boolean applyEffectTick(@NotNull ServerLevel level, @NotNull LivingEntity mob, int amplification) {
        // Subsequent pulses should use unattributed damage, since the original source of the effect is not available at this point
        LOGGER.warn("Ticking periodic Arcing pulse to {}", mob);
        doPulse(level, mob, null, null);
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

    private static void doPulse(@NotNull ServerLevel level, @NotNull LivingEntity afflicted, @Nullable Entity source, @Nullable Entity owner) {
        RegistryAccess registries = level.registryAccess();
        DamageSource damageSource = (source != null && owner != null) ? DamageSourcesPM.arcing(registries, source, owner) : DamageSourcesPM.unattributedArcing(registries);
        List<LivingEntity> targets = getValidTargets(level, afflicted);
        if (!targets.isEmpty()) {
            targets.forEach(target -> {
                target.hurtServer(level, damageSource, 1F);
                PacketHandler.sendToAllAround(new SpellBoltPacket(afflicted.getEyePosition(1.0F), target.getEyePosition(1.0F), Sources.SKY.getColor()),
                        level, afflicted.blockPosition(), 64.0D);
            });
            level.playSound(null, afflicted.blockPosition(), SoundsPM.EFFECT_ARCING.get(), SoundSource.PLAYERS, 1.0F, 1.0F + (float)(level.getRandom().nextGaussian() * 0.05D));
        }
    }

    private static List<LivingEntity> getValidTargets(@NotNull ServerLevel level, @NotNull LivingEntity afflicted) {
        return EntityUtils.getEntitiesInRangeSorted(level, afflicted.position(),
                List.of(afflicted), LivingEntity.class, MAX_RANGE, EntitySelectorsPM.validArcingTarget(afflicted));
    }
}
