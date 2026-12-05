package com.verdantartifice.primalmagick.common.spells.payloads;

import com.verdantartifice.primalmagick.common.damagesource.DamageSourcesPM;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.common.spells.SpellPropertiesPM;
import com.verdantartifice.primalmagick.common.spells.SpellProperty;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.function.Supplier;

/**
 * Base class for a damaging spell.  Deals projectile damage to the target entity, scaling with the
 * payload's power property.  Frequently applies a secondary effect to the target, such as applying
 * a potion effect.  Has no effect on blocks.
 * 
 * @author Daedalus4096
 */
public abstract class AbstractDamageSpellPayload<T extends AbstractDamageSpellPayload<T>> extends AbstractSpellPayload<T> {
    private static final Supplier<List<SpellProperty>> PROPERTIES = () -> List.of(SpellPropertiesPM.POWER.get());

    @Override
    protected List<SpellProperty> getPropertiesInner() {
        return PROPERTIES.get();
    }

    protected float getBaseDamage(SpellPackage spell, @Nullable DataComponentGetter sourceComponents, @Nullable LivingEntity caster, HolderLookup.Provider registries) {
        return 4.0F + (3.0F * this.getModdedPropertyValue(SpellPropertiesPM.POWER.get(), spell, sourceComponents, caster, registries));
    }
    
    /**
     * Compute the total amount of damage to be done by this payload.
     *
     * @param target           the target entity being damaged
     * @param spell            the spell package containing this payload
     * @param sourceComponents the wand or scroll containing the spell package
     * @param caster           the entity casting the spell
     * @return the total amount of damage to be done
     */
    protected float getTotalDamage(Entity target, SpellPackage spell, @Nullable DataComponentGetter sourceComponents, @Nullable LivingEntity caster, HolderLookup.Provider registries) {
        float damage = this.getBaseDamage(spell, sourceComponents, caster, registries);
        if (target instanceof Player) {
            // Spells do half damage against other players
            damage *= 0.5F;
        }
        return damage;
    }
    
    protected DamageSource getDamageSource(LivingEntity source, SpellPackage spell, Entity projectileEntity) {
        Level level = source.level();
        if (projectileEntity != null) {
            // If the spell was a projectile or a mine, then it's indirect now matter how it was deployed
            return DamageSourcesPM.sorcery(level.registryAccess(), this.getSource(), projectileEntity, source);
        } else if (spell.vehicle().getComponent().isIndirect()) {
            // If the spell vehicle is indirect but no projectile was given, then it's still indirect
            return DamageSourcesPM.sorcery(level.registryAccess(), this.getSource(), null, source);
        } else {
            // Otherwise, do direct damage
            return DamageSourcesPM.sorcery(level.registryAccess(), this.getSource(), source);
        }
    }

    @Override
    public void execute(HitResult target, Vec3 burstPoint, @NotNull SpellPackage spell, @NotNull Level world, @NotNull LivingEntity caster, ItemStack spellSource, Entity projectileEntity) {
        if (target != null && target.getType() == HitResult.Type.ENTITY) {
            EntityHitResult entityTarget = (EntityHitResult)target;

            if (world instanceof ServerLevel serverLevel) {
                // Damage the target entity
                entityTarget.getEntity().hurtServer(serverLevel, this.getDamageSource(caster, spell, projectileEntity), this.getTotalDamage(entityTarget.getEntity(), spell, spellSource, caster, world.registryAccess()));

                // Update the caster's last hurt mob
                caster.setLastHurtMob(entityTarget.getEntity());
            }
        }
        
        // Apply any secondary effects from the payload
        this.applySecondaryEffects(target, burstPoint, spell, world, caster, spellSource);
    }
    
    protected void applySecondaryEffects(@Nullable HitResult target, @Nullable Vec3 burstPoint, @NotNull SpellPackage spell, @NotNull Level world, @NotNull LivingEntity caster, @Nullable DataComponentGetter sourceComponents) {
        // Do nothing by default
    }
}
