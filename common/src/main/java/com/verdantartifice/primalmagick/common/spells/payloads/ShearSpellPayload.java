package com.verdantartifice.primalmagick.common.spells.payloads;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.common.enchantments.EnchantmentHelperPM;
import com.verdantartifice.primalmagick.common.enchantments.EnchantmentsPM;
import com.verdantartifice.primalmagick.common.misc.BlockBreaker;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.research.keys.ResearchEntryKey;
import com.verdantartifice.primalmagick.common.research.requirements.AbstractRequirement;
import com.verdantartifice.primalmagick.common.research.requirements.ResearchRequirement;
import com.verdantartifice.primalmagick.common.sounds.SoundsPM;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.common.spells.SpellProperty;
import com.verdantartifice.primalmagick.common.spells.SpellPropertyConfiguration;
import com.verdantartifice.primalmagick.common.tags.BlockExtensionTags;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import com.verdantartifice.primalmagick.platform.Services;
import io.netty.buffer.ByteBuf;
import net.minecraft.core.BlockPos;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BeehiveBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.block.TripWireBlock;
import net.minecraft.world.level.block.entity.BeehiveBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Definition for a shearing spell.  Acts as if the player used shears on the target, either
 * right- or left-click behavior.  Has no effect when cast by non-players.
 * 
 * @author Daedalus4096
 */
public class ShearSpellPayload extends AbstractSpellPayload<ShearSpellPayload> {
    public static final ShearSpellPayload INSTANCE = new ShearSpellPayload();
    
    public static final MapCodec<ShearSpellPayload> CODEC = MapCodec.unit(ShearSpellPayload.INSTANCE);
    public static final StreamCodec<ByteBuf, ShearSpellPayload> STREAM_CODEC = StreamCodec.unit(ShearSpellPayload.INSTANCE);
    
    public static final String TYPE = "shear";
    public static final Identifier SPRITE = ResourceUtils.loc(TYPE).withPrefix("spells/");
    protected static final AbstractRequirement<?> REQUIREMENT = new ResearchRequirement(new ResearchEntryKey(ResearchEntries.SPELL_PAYLOAD_SHEAR));

    public static AbstractRequirement<?> getRequirement() {
        return REQUIREMENT;
    }
    
    public static ShearSpellPayload getInstance() {
        return INSTANCE;
    }
    
    @Override
    public SpellPayloadType<ShearSpellPayload> getType() {
        return SpellPayloadsPM.SHEAR.get();
    }

    @Override
    protected List<SpellProperty> getPropertiesInner() {
        return ImmutableList.of();
    }

    @Override
    public void execute(HitResult target, Vec3 burstPoint, @NotNull SpellPackage spell, @NotNull Level world, @NotNull LivingEntity caster, ItemStack spellSource, Entity projectileEntity) {
        ItemStack fakeShears = new ItemStack(Items.SHEARS);
        RandomSource rand = world.getRandom();
        int treasureLevel = EnchantmentHelperPM.getEnchantmentLevel(spellSource, EnchantmentsPM.TREASURE, world.registryAccess());
        if (caster instanceof Player player && world instanceof ServerLevel serverLevel) {
            if (target.getType() == HitResult.Type.ENTITY) {
                EntityHitResult entityHitResult = (EntityHitResult)target;
                Entity entity = entityHitResult.getEntity();
                if (Services.SHEARABLE.isShearable(entity, player, fakeShears, world, entity.blockPosition())) {
                    List<ItemStack> drops = Services.SHEARABLE.onSheared(entity, player, ItemStack.EMPTY, world, entity.blockPosition(), treasureLevel);
                    drops.forEach(d -> {
                        ItemEntity ent = entity.spawnAtLocation(serverLevel, d, 1F);
                        if (ent != null) {
                            ent.setDeltaMovement(ent.getDeltaMovement().add((rand.nextFloat() - rand.nextFloat()) * 0.1F, rand.nextFloat() * 0.05F, (rand.nextFloat() - rand.nextFloat()) * 0.1F));
                        }
                    });
                }
            } else if (target.getType() == HitResult.Type.BLOCK) {
                BlockHitResult blockTarget = (BlockHitResult)target;
                BlockPos pos = blockTarget.getBlockPos();
                BlockState state = world.getBlockState(pos);
                UseOnContext fakeContext = new UseOnContext(world, player, InteractionHand.MAIN_HAND, fakeShears, blockTarget);

                BlockState modifiedState = Services.BLOCK_STATES.getShearsModifiedState(state, fakeContext, true);
                if (modifiedState != null) {
                    // If the block state responds to a right-click from shears, then do that
                    world.setBlock(pos, modifiedState, Block.UPDATE_ALL_IMMEDIATE);
                    world.gameEvent(GameEvent.BLOCK_CHANGE, pos, GameEvent.Context.of(player, modifiedState));
                    return;
                }

                if (state.getBlock() instanceof TripWireBlock tripwire) {
                    // Handle special tripwire case
                    FluidState fluid = world.getFluidState(pos);
                    world.setBlock(pos, state.setValue(TripWireBlock.DISARMED, Boolean.TRUE), Block.UPDATE_INVISIBLE);
                    world.gameEvent(player, GameEvent.SHEAR, pos);
                    if (world.setBlock(pos, fluid.createLegacyBlock(), world.isClientSide() ? Block.UPDATE_ALL_IMMEDIATE : Block.UPDATE_ALL)) {
                        tripwire.destroy(world, pos, state);
                    }
                }

                if (state.getBlock() instanceof BeehiveBlock beehive && state.getValue(BeehiveBlock.HONEY_LEVEL) >= BeehiveBlock.MAX_HONEY_LEVELS) {
                    // Handle special beehive case
                    world.playSound(player, player.getX(), player.getY(), player.getZ(), SoundEvents.BEEHIVE_SHEAR, SoundSource.BLOCKS, 1.0F, 1.0F);
                    BeehiveBlock.dropHoneycomb(serverLevel, spellSource, state, null, null, pos);
                    world.gameEvent(player, GameEvent.SHEAR, pos);
                    if (!CampfireBlock.isSmokeyPos(world, pos)) {
                        if (beehive.hiveContainsBees(world, pos)) {
                            beehive.angerNearbyBees(world, pos);
                        }
                        beehive.releaseBeesAndResetHoneyLevel(world, state, pos, player, BeehiveBlockEntity.BeeReleaseStatus.EMERGENCY);
                    } else {
                        beehive.resetHoneyLevel(world, state, pos);
                    }
                }
                
                // Re-fetch block state in case it was changed by this function
                if (world.getBlockState(pos).is(BlockExtensionTags.MINEABLE_WITH_SHEARS)) {
                    // If no applicable right-click action is found, but the block is mineable with shears, then break it quickly
                    BlockBreaker breaker = new BlockBreaker.Builder().power(5).target(pos, state).durability(1F).player(player).tool(fakeShears).fortune(treasureLevel).alwaysDrop().build();
                    BlockBreaker.schedule(world, 1, breaker);
                }
            }
        }
    }

    @Override
    @NotNull
    public Source getSource() {
        return Sources.SKY;
    }

    @Override
    @NotNull
    public Identifier getSprite() {
        return SPRITE;
    }

    @Override
    public int getBaseManaCost(SpellPropertyConfiguration properties) {
        return 5;
    }

    @Override
    public void playSounds(@NotNull Level world, @NotNull BlockPos origin) {
        world.playSound(null, origin, SoundsPM.SPELL_SHEAR.get(), SoundSource.PLAYERS, 1.0F, 1.0F + (float)(world.getRandom().nextGaussian() * 0.05D));
    }

    @Override
    protected String getPayloadType() {
        return TYPE;
    }
}
