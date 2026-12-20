package com.verdantartifice.primalmagick.common.spells.payloads;

import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.common.effects.EffectsPM;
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
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.function.Supplier;

/**
 * Definition of a soul drain spell.  This payload afflicts the target with a potion effect which
 * causes soul gems to spawn on its death.  The length of the effect scales with the duration
 * property of the payload.  Has no effect on blocks.
 * 
 * @author Daedalus4096
 */
public class DrainSoulSpellPayload extends AbstractSpellPayload<DrainSoulSpellPayload> {
    public static final DrainSoulSpellPayload INSTANCE = new DrainSoulSpellPayload();
    
    public static final MapCodec<DrainSoulSpellPayload> CODEC = MapCodec.unit(DrainSoulSpellPayload.INSTANCE);
    public static final StreamCodec<ByteBuf, DrainSoulSpellPayload> STREAM_CODEC = StreamCodec.unit(DrainSoulSpellPayload.INSTANCE);
    
    public static final String TYPE = "drain_soul";
    public static final Identifier SPRITE = ResourceUtils.loc(TYPE).withPrefix("spells/");
    protected static final AbstractRequirement<?> REQUIREMENT = new ResearchRequirement(new ResearchEntryKey(ResearchEntries.SPELL_PAYLOAD_DRAIN_SOUL));
    protected static final Supplier<List<SpellProperty>> PROPERTIES = () -> List.of(SpellPropertiesPM.NON_ZERO_DURATION.get());

    public static AbstractRequirement<?> getRequirement() {
        return REQUIREMENT;
    }
    
    public static DrainSoulSpellPayload getInstance() {
        return INSTANCE;
    }
    
    @Override
    public SpellPayloadType<DrainSoulSpellPayload> getType() {
        return SpellPayloadsPM.DRAIN_SOUL.get();
    }

    @Override
    protected List<SpellProperty> getPropertiesInner() {
        return PROPERTIES.get();
    }

    @Override
    public void execute(HitResult target, Vec3 burstPoint, @NotNull SpellPackage spell, @NotNull Level world, @NotNull LivingEntity caster, ItemStack spellSource, Entity projectileEntity) {
        if (target != null && target.getType() == HitResult.Type.ENTITY) {
            EntityHitResult entityTarget = (EntityHitResult)target;
            if (entityTarget.getEntity() instanceof LivingEntity entity) {
                // Grant the potion effect
                int ticks = 20 * this.getDurationSeconds(spell, spellSource, caster, world.registryAccess());
                entity.addEffect(new MobEffectInstance(EffectsPM.DRAIN_SOUL.getHolder(), ticks));
            }
        }
    }

    @Override
    @NotNull
    public Source getSource() {
        return Sources.INFERNAL;
    }

    @Override
    @NotNull
    public Identifier getSprite() {
        return SPRITE;
    }

    @Override
    public int getBaseManaCost(SpellPropertyConfiguration properties) {
        return 5 * properties.get(SpellPropertiesPM.NON_ZERO_DURATION.get());
    }

    @Override
    public void playSounds(@NotNull Level world, @NotNull BlockPos origin) {
        world.playSound(null, origin, SoundsPM.SPELL_DRAIN_SOUL.get(), SoundSource.PLAYERS, 1.0F, 1.0F + (float)(world.getRandom().nextGaussian() * 0.05D));
    }

    @Override
    protected String getPayloadType() {
        return TYPE;
    }
    
    protected int getDurationSeconds(SpellPackage spell, DataComponentGetter sourceComponents, LivingEntity caster, HolderLookup.Provider registries) {
        return 3 * this.getModdedPropertyValue(SpellPropertiesPM.NON_ZERO_DURATION.get(), spell, sourceComponents, caster, registries);
    }

    @Override
    public Component getDetailTooltip(SpellPackage spell, DataComponentGetter sourceComponents, LivingEntity caster, HolderLookup.Provider registries) {
        return Component.translatable("spells.primalmagick.payload." + this.getPayloadType() + ".detail_tooltip", DECIMAL_FORMATTER.format(this.getDurationSeconds(spell, sourceComponents, caster, registries)));
    }
}
