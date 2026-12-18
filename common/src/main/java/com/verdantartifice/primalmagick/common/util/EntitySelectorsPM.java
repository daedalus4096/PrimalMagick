package com.verdantartifice.primalmagick.common.util;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;

import java.util.function.Predicate;

/**
 * Defines entity selector predicates for use in the mod.
 * 
 * @author Daedalus4096
 */
public final class EntitySelectorsPM {
    public static Predicate<Entity> validHellishChainTarget(Player attacker) {
        return EntitySelector.NO_SPECTATORS.and(EntitySelector.ENTITY_STILL_ALIVE).and((entity) -> {
            return !entity.isAlliedTo(attacker);
        });
    }

    public static Predicate<Entity> validArcingTarget(LivingEntity afflicted) {
        return EntitySelector.NO_SPECTATORS.and(EntitySelector.ENTITY_STILL_ALIVE).and(entity -> {
            // Only target players if they're allied to the entity afflicted with Arcing
            return !(entity instanceof Player) || entity.isAlliedTo(afflicted);
        });
    }
}
