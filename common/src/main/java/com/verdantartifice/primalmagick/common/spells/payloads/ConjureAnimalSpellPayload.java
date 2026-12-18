package com.verdantartifice.primalmagick.common.spells.payloads;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.common.misc.ConjurableEntities;
import com.verdantartifice.primalmagick.common.misc.ConjurableEntity;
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
import com.verdantartifice.primalmagick.common.util.RayTraceUtils;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import com.verdantartifice.primalmagick.common.util.WeightedRandomBag;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.stream.IntStream;

/**
 * Definition for an animal conjuration spell.  Spawns a random passive animal at the target location.
 * Chooses from separate pools depending on whether the target location is in water or not.  Not
 * compatible with the Burst spell mod.
 * 
 * @author Daedalus4096
 */
public class ConjureAnimalSpellPayload extends AbstractSpellPayload<ConjureAnimalSpellPayload> {
    public static final ConjureAnimalSpellPayload INSTANCE = new ConjureAnimalSpellPayload();
    
    public static final MapCodec<ConjureAnimalSpellPayload> CODEC = MapCodec.unit(ConjureAnimalSpellPayload.INSTANCE);
    public static final StreamCodec<ByteBuf, ConjureAnimalSpellPayload> STREAM_CODEC = StreamCodec.unit(ConjureAnimalSpellPayload.INSTANCE);
    
    public static final String TYPE = "conjure_animal";
    public static final Identifier SPRITE = ResourceUtils.loc(TYPE).withPrefix("gui/sprites/spells/");
    protected static final AbstractRequirement<?> REQUIREMENT = new ResearchRequirement(new ResearchEntryKey(ResearchEntries.SPELL_PAYLOAD_CONJURE_ANIMAL));
    
    public static AbstractRequirement<?> getRequirement() {
        return REQUIREMENT;
    }
    
    public static ConjureAnimalSpellPayload getInstance() {
        return INSTANCE;
    }
    
    @Override
    public SpellPayloadType<ConjureAnimalSpellPayload> getType() {
        return SpellPayloadsPM.CONJURE_ANIMAL.get();
    }

    @Override
    protected List<SpellProperty> getPropertiesInner() {
        return ImmutableList.of(SpellPropertiesPM.QUANTITY.get());
    }

    @Override
    public void execute(HitResult target, Vec3 burstPoint, @NotNull SpellPackage spell, @NotNull Level world, @NotNull LivingEntity caster, ItemStack spellSource, Entity projectileEntity) {
        int count = this.getQuantity(spell, spellSource, caster, world.registryAccess());
        if (burstPoint != null || target == null) {
            // Do nothing if this is a burst spell or the hit result is bad
            return;
        } else if (target.getType() == HitResult.Type.MISS) {
            this.placeRandomAnimals(world, BlockPos.containing(target.getLocation()), true, count);
        } else if (target.getType() == HitResult.Type.BLOCK) {
            this.placeRandomAnimals(world, (BlockHitResult)target, count);
        } else if (target.getType() == HitResult.Type.ENTITY) {
            BlockHitResult blockHitResult = RayTraceUtils.getBlockResultFromEntityResult((EntityHitResult)target);
            if (blockHitResult != null) {
                this.placeRandomAnimals(world, blockHitResult, count);
            }
        }
    }
    
    protected void placeRandomAnimals(Level world, BlockHitResult blockTarget, int count) {
        BlockPos pos = blockTarget.getBlockPos().relative(blockTarget.getDirection());
        this.placeRandomAnimals(world, pos, false, count);
    }

    protected void placeRandomAnimals(Level world, BlockPos targetPos, boolean isMiss, int count) {
        // Get a random entity type for land, water, or air, depending on the fluid state of the target location and whether the hit result was a miss
        FluidState state = world.getFluidState(targetPos);
        ConjurableEntity.Terrain terrain = state.is(FluidTags.WATER) ? ConjurableEntity.Terrain.WATER : (isMiss ? ConjurableEntity.Terrain.AIR : ConjurableEntity.Terrain.LAND);
        WeightedRandomBag<EntityType<?>> bag = ConjurableEntities.getEntitiesForTerrain(world.registryAccess(), terrain);
        EntityType<?> entityType = bag.getRandom(world.getRandom());
        for (int index = 0; index < count; index++) {
            this.placeAnimal(world, targetPos, entityType);
        }
    }

    protected void placeAnimal(Level world, BlockPos targetPos, EntityType<?> entityType) {
        if (entityType != null && world instanceof ServerLevel serverWorld) {
            entityType.spawn(serverWorld, null, null, targetPos, EntitySpawnReason.MOB_SUMMONED, false, false);
        }
    }

    @Override
    @NotNull
    public Source getSource() {
        return Sources.BLOOD;
    }

    @Override
    @NotNull
    public Identifier getSprite() {
        return SPRITE;
    }

    @Override
    public int getBaseManaCost(SpellPropertyConfiguration properties) {
        int quantity = properties.get(SpellPropertiesPM.QUANTITY.get());
        return Mth.floor(100 * IntStream.range(0, quantity).mapToDouble(i -> Math.pow(0.9D, i)).sum());
    }

    @Override
    public void playSounds(@NotNull Level world, @NotNull BlockPos origin) {
        world.playSound(null, origin, SoundsPM.EGG_CRACK.get(), SoundSource.PLAYERS, 1.0F, 1.0F + (float)(world.getRandom().nextGaussian() * 0.05D));
    }

    @Override
    protected String getPayloadType() {
        return TYPE;
    }

    protected int getQuantity(SpellPackage spell, DataComponentGetter sourceComponents, LivingEntity caster, HolderLookup.Provider registries) {
        return this.getModdedPropertyValue(SpellPropertiesPM.QUANTITY.get(), spell, sourceComponents, caster, registries);
    }

    @Override
    public Component getDetailTooltip(SpellPackage spell, DataComponentGetter sourceComponents, LivingEntity caster, HolderLookup.Provider registries) {
        return Component.translatable("spells.primalmagick.payload." + this.getPayloadType() + ".detail_tooltip", this.getQuantity(spell, sourceComponents, caster, registries));
    }
}
