package com.verdantartifice.primalmagick.common.spells.payloads;

import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.research.keys.ResearchEntryKey;
import com.verdantartifice.primalmagick.common.research.requirements.AbstractRequirement;
import com.verdantartifice.primalmagick.common.research.requirements.ResearchRequirement;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.wolf.WolfSoundVariants;
import org.jetbrains.annotations.NotNull;

/**
 * Definition of a polymorph spell.  Temporarily replaces the target living, non-player, non-boss
 * entity with a neutral wolf.  The length of the replacement scales with the payload's duration
 * property.  NBT data of the original entity is preserved for the swap back.  Has no effect on
 * blocks.
 * 
 * @author Daedalus4096
 * @see com.verdantartifice.primalmagick.common.misc.EntitySwapper
 */
public class PolymorphWolfSpellPayload extends AbstractPolymorphSpellPayload<PolymorphWolfSpellPayload> {
    public static final PolymorphWolfSpellPayload INSTANCE = new PolymorphWolfSpellPayload();
    
    public static final MapCodec<PolymorphWolfSpellPayload> CODEC = MapCodec.unit(PolymorphWolfSpellPayload.INSTANCE);
    public static final StreamCodec<ByteBuf, PolymorphWolfSpellPayload> STREAM_CODEC = StreamCodec.unit(PolymorphWolfSpellPayload.INSTANCE);
    
    public static final String TYPE = "polymorph";
    public static final Identifier SPRITE = ResourceUtils.loc(TYPE).withPrefix("gui/sprites/spells/");
    protected static final AbstractRequirement<?> REQUIREMENT = new ResearchRequirement(new ResearchEntryKey(ResearchEntries.SPELL_PAYLOAD_POLYMORPH));

    public static AbstractRequirement<?> getRequirement() {
        return REQUIREMENT;
    }
    
    public static PolymorphWolfSpellPayload getInstance() {
        return INSTANCE;
    }
    
    @Override
    public SpellPayloadType<PolymorphWolfSpellPayload> getType() {
        return SpellPayloadsPM.POLYMORPH_WOLF.get();
    }

    @Override
    protected String getPayloadType() {
        return TYPE;
    }

    @Override
    protected EntityType<?> getNewEntityType() {
        return EntityType.WOLF;
    }

    @Override
    @NotNull
    public Identifier getSprite() {
        return SPRITE;
    }

    @Override
    protected SoundEvent getCastSoundEvent(HolderLookup.Provider lookupProvider) {
        return lookupProvider.lookupOrThrow(Registries.WOLF_SOUND_VARIANT).getOrThrow(WolfSoundVariants.CLASSIC).value().adultSounds().ambientSound().value();
    }
}
