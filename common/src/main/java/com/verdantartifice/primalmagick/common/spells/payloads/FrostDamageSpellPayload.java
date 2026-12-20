package com.verdantartifice.primalmagick.common.spells.payloads;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.research.keys.ResearchEntryKey;
import com.verdantartifice.primalmagick.common.research.requirements.AbstractRequirement;
import com.verdantartifice.primalmagick.common.research.requirements.ResearchRequirement;
import com.verdantartifice.primalmagick.common.sounds.SoundsPM;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.common.spells.SpellPropertiesPM;
import com.verdantartifice.primalmagick.common.spells.SpellProperty;
import com.verdantartifice.primalmagick.common.spells.SpellPropertyConfiguration;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.List;

/**
 * Definition of a frost damage spell.  Does standard damage to the target and applies a slowness
 * potion effect.  The strength of the slowness effect scales with the payload's power property and
 * its length scales with the duration property.
 * 
 * @author Daedalus4096
 */
public class FrostDamageSpellPayload extends AbstractDamageSpellPayload<FrostDamageSpellPayload> {
    public static final FrostDamageSpellPayload INSTANCE = new FrostDamageSpellPayload();
    
    public static final MapCodec<FrostDamageSpellPayload> CODEC = MapCodec.unit(FrostDamageSpellPayload.INSTANCE);
    public static final StreamCodec<ByteBuf, FrostDamageSpellPayload> STREAM_CODEC = StreamCodec.unit(FrostDamageSpellPayload.INSTANCE);
    
    public static final String TYPE = "frost_damage";
    public static final Identifier SPRITE = ResourceUtils.loc(TYPE).withPrefix("spells/");
    protected static final AbstractRequirement<?> REQUIREMENT = new ResearchRequirement(new ResearchEntryKey(ResearchEntries.SPELL_PAYLOAD_FROST));

    public static AbstractRequirement<?> getRequirement() {
        return REQUIREMENT;
    }
    
    public static FrostDamageSpellPayload getInstance() {
        return INSTANCE;
    }
    
    @Override
    protected List<SpellProperty> getPropertiesInner() {
        return ImmutableList.<SpellProperty>builder().addAll(super.getPropertiesInner()).add(SpellPropertiesPM.DURATION.get()).build();
    }

    @Override
    public SpellPayloadType<FrostDamageSpellPayload> getType() {
        return SpellPayloadsPM.FROST_DAMAGE.get();
    }

    @Override
    @NotNull
    public Source getSource() {
        return Sources.SEA;
    }

    @Override
    @NotNull
    public Identifier getSprite() {
        return SPRITE;
    }

    @Override
    public void playSounds(@NotNull Level world, @NotNull BlockPos origin) {
        world.playSound(null, origin, SoundsPM.SPELL_FROST_DAMAGE.get(), SoundSource.PLAYERS, 1.0F, 1.0F + (float)(world.getRandom().nextGaussian() * 0.05D));
    }

    @Override
    protected String getPayloadType() {
        return TYPE;
    }

    @Override
    protected float getTotalDamage(Entity target, SpellPackage spell, DataComponentGetter sourceComponents, LivingEntity caster, HolderLookup.Provider registries) {
        float retVal = super.getTotalDamage(target, spell, sourceComponents, caster, registries);
        // TODO Make a tag for frost damage sensitivity
        if (target.getType() == EntityType.ENDERMAN) {
            // Endermen are hurt by water
            retVal *= 1.5F;
        }
        return retVal;
    }

    @Override
    protected void applySecondaryEffects(@Nullable HitResult target, @Nullable Vec3 burstPoint, @NotNull SpellPackage spell, @NotNull Level world, @NotNull LivingEntity caster, DataComponentGetter sourceComponents) {
        int duration = this.getDurationSeconds(spell, sourceComponents, caster, world.registryAccess());
        if (target != null && target.getType() == HitResult.Type.ENTITY && duration > 0) {
            EntityHitResult entityTarget = (EntityHitResult)target;
            if (entityTarget.getEntity() instanceof LivingEntity livingTarget) {
                int potency = (int)((1.0F + this.getModdedPropertyValue(SpellPropertiesPM.POWER.get(), spell, sourceComponents, caster, world.registryAccess())) / 3.0F);   // 0, 1, 1, 1, 2
                livingTarget.addEffect(new MobEffectInstance(MobEffects.SLOWNESS, 20 * duration, potency));
            }
        }
    }
    
    @Override
    public int getBaseManaCost(SpellPropertyConfiguration properties) {
        int power = properties.get(SpellPropertiesPM.POWER.get());
        int duration = properties.get(SpellPropertiesPM.DURATION.get());
        return (1 << Math.max(0, power - 1)) + (duration == 0 ? 0 : (1 << Math.max(0, duration - 1)) >> 1);
    }

    protected int getDurationSeconds(SpellPackage spell, DataComponentGetter sourceComponents, LivingEntity caster, HolderLookup.Provider registries) {
        return 2 * this.getModdedPropertyValue(SpellPropertiesPM.DURATION.get(), spell, sourceComponents, caster, registries);
    }

    @Override
    public Component getDetailTooltip(SpellPackage spell, DataComponentGetter sourceComponents, LivingEntity caster, HolderLookup.Provider registries) {
        return Component.translatable("spells.primalmagick.payload." + this.getPayloadType() + ".detail_tooltip", DECIMAL_FORMATTER.format(this.getBaseDamage(spell, sourceComponents, null, registries)),
                DECIMAL_FORMATTER.format(this.getDurationSeconds(spell, sourceComponents, caster, registries)));
    }
}
