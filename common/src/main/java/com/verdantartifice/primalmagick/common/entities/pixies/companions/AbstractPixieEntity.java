package com.verdantartifice.primalmagick.common.entities.pixies.companions;

import com.verdantartifice.primalmagick.client.fx.FxDispatcher;
import com.verdantartifice.primalmagick.common.capabilities.IPlayerCompanions.CompanionType;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.components.PixieVariantDataComponent;
import com.verdantartifice.primalmagick.common.entities.ai.goals.FollowCompanionOwnerGoal;
import com.verdantartifice.primalmagick.common.entities.companions.AbstractCompanionEntity;
import com.verdantartifice.primalmagick.common.entities.companions.CompanionManager;
import com.verdantartifice.primalmagick.common.entities.pixies.IPixie;
import com.verdantartifice.primalmagick.common.entities.pixies.PixieRank;
import com.verdantartifice.primalmagick.common.entities.pixies.guardians.AbstractGuardianPixieEntity;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.common.spells.SpellPropertiesPM;
import com.verdantartifice.primalmagick.common.spells.payloads.AbstractSpellPayload;
import com.verdantartifice.primalmagick.common.spells.vehicles.BoltSpellVehicle;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.RandomSource;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.control.MoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.animal.fox.Fox;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

import java.util.EnumSet;

/**
 * Base definition for a pixie entity.  Follows the player around as a companion.  Has other capabilities
 * determined by subclasses.
 * 
 * @author Daedalus4096
 */
public abstract class AbstractPixieEntity extends AbstractCompanionEntity implements NeutralMob, FlyingAnimal, IPixie {
    protected static final EntityDataAccessor<Long> ANGER_END_TIME = SynchedEntityData.defineId(AbstractPixieEntity.class, EntityDataSerializers.LONG);
    protected static final EntityDataAccessor<Integer> DATA_RANK_ID = SynchedEntityData.defineId(AbstractPixieEntity.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<String> DATA_SOURCE_TAG = SynchedEntityData.defineId(AbstractPixieEntity.class, EntityDataSerializers.STRING);
    protected static final UniformInt ANGER_TIME_RANGE = TimeUtil.rangeOfSeconds(20, 39);
    protected static final byte PIXIE_DUST_EVENT = 15;

    protected int attackTimer;
    protected EntityReference<LivingEntity> angerTarget;
    protected SpellPackage spellCache;

    public AbstractPixieEntity(EntityType<? extends AbstractPixieEntity> type, Level worldIn) {
        super(type, worldIn);
        this.moveControl = new FlyingMoveControl(this, 20, false);
    }

    @NotNull
    protected abstract SpawnEggItem getSpawnItem();
    
    @NotNull
    protected SpellPackage createSpellPackage() {
        // Not all pixie spells need the duration property, but those that don't have it will ignore it
        return SpellPackage.builder().name("Pixie Bolt")
                .vehicle().type(BoltSpellVehicle.INSTANCE).with(SpellPropertiesPM.RANGE.get(), 5).end()
                .payload().type(this.getSpellPayload()).with(SpellPropertiesPM.POWER.get(), this.getSpellPower()).with(SpellPropertiesPM.DURATION.get(), this.getSpellPower()).end()
                .build();
    }
    
    @NotNull
    protected abstract AbstractSpellPayload<?> getSpellPayload();
    
    @NotNull
    protected SpellPackage getSpellPackage() {
        if (this.spellCache == null) {
            this.spellCache = this.createSpellPackage();
        }
        return this.spellCache;
    }

    @Override
    public void addAdditionalSaveData(@NotNull ValueOutput output) {
        super.addAdditionalSaveData(output);
        this.addPersistentAngerSaveData(output);
    }

    @Override
    public void readAdditionalSaveData(@NotNull ValueInput input) {
        super.readAdditionalSaveData(input);
        this.readPersistentAngerSaveData(this.level(), input);
    }

    @Override
    protected void registerGoals() {
        this.goalSelector.addGoal(5, new FollowCompanionOwnerGoal(this, 1.0D, 5.0F, 1.0F, true));
        this.goalSelector.addGoal(6, new AbstractPixieEntity.RandomFlyGoal(this, 16.0F));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(5, new ResetUniversalAngerTargetGoal<>(this, false));
    }

    @Override
    protected void defineSynchedData(@NotNull SynchedEntityData.Builder pBuilder) {
        super.defineSynchedData(pBuilder);
        pBuilder.define(ANGER_END_TIME, 0L);
        pBuilder.define(DATA_RANK_ID, PixieRank.DEFAULT.getId());
        pBuilder.define(DATA_SOURCE_TAG, Sources.EARTH.getId().toString());
    }

    @Override
    public boolean isFlying() {
        return !this.onGround();
    }

    @Override
    protected void checkFallDamage(double y, boolean onGroundIn, @NotNull BlockState state, @NotNull BlockPos pos) {
        // Pixies fly, not fall
    }

    @Override
    public boolean isIgnoringBlockTriggers() {
        return true;
    }

    @Override
    public int getAmbientSoundInterval() {
        return 120;
    }

    @Override
    public boolean removeWhenFarAway(double distanceToClosestPlayer) {
        return false;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        
        if (this.attackTimer > 0) {
            this.attackTimer--;
        }
        
        Level level = this.level();
        if (!level.isClientSide()) {
            this.updatePersistentAnger((ServerLevel)level, true);
            if (this.isAlive()) {
                level.broadcastEntityEvent(this, PIXIE_DUST_EVENT);
            }
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.setDeltaMovement(this.getDeltaMovement().multiply(1.0D, 0.6D, 1.0D));
    }

    /**
     * Handler for {@link Level#broadcastEntityEvent}
     */
    @Override
    public void handleEntityEvent(byte id) {
        if (id == PIXIE_DUST_EVENT) {
            FxDispatcher.INSTANCE.pixieDust(this.getX() + (this.random.nextGaussian() * 0.25D), this.getY() + 0.25D, this.getZ() + (this.random.nextGaussian() * 0.25D), this.getPixieSource().getColor());
        } else {
            super.handleEntityEvent(id);
        }
    }

    @Override
    public boolean canAttack(@NotNull LivingEntity target) {
        return !this.isCompanionOwner(target) && super.canAttack(target);
    }

    @Override
    public long getPersistentAngerEndTime() {
        return this.entityData.get(ANGER_END_TIME);
    }

    @Override
    public void setPersistentAngerEndTime(long time) {
        this.entityData.set(ANGER_END_TIME, time);
    }

    @Override
    public EntityReference<LivingEntity> getPersistentAngerTarget() {
        return this.angerTarget;
    }

    @Override
    public void setPersistentAngerTarget(EntityReference<LivingEntity> target) {
        this.angerTarget = target;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setTimeToRemainAngry(ANGER_TIME_RANGE.sample(this.random));
    }

    @Override
    public CompanionType getCompanionType() {
        return CompanionType.PIXIE;
    }

    @Override
    protected SoundEvent getHurtSound(@NotNull DamageSource damageSourceIn) {
        // TODO Replace with custom sounds
        return SoundEvents.BAT_HURT;
    }

    @Override
    protected SoundEvent getDeathSound() {
        // TODO Replace with custom sounds
        return SoundEvents.BAT_DEATH;
    }

    @Override
    @NotNull
    protected InteractionResult mobInteract(@NotNull Player player, @NotNull InteractionHand hand) {
        Level level = this.level();
        InteractionResult actionResult = super.mobInteract(player, hand);
        if (!actionResult.consumesAction() && !level.isClientSide() && this.isCompanionOwner(player)) {
            ItemStack held = player.getItemInHand(hand);
            ItemStack stack = new ItemStack(this.getSpawnItem());
            if (ItemStack.isSameItem(held, stack)) {
                held.grow(1);
            } else if (held.isEmpty()) {
                player.setItemInHand(hand, stack);
            } else {
                return InteractionResult.FAIL;
            }
            CompanionManager.removeCompanion(this.getCompanionOwner(), this);
            SoundEvent hurtSound = this.getHurtSound(player.damageSources().playerAttack(player));
            if (hurtSound != null) {
                this.playSound(hurtSound, 1.0F, 1.0F);
            }
            this.discard();
            return InteractionResult.SUCCESS;
        } else {
            return actionResult;
        }
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void doPush(@NotNull Entity entityIn) {
        // Pixies pass through other entities
    }

    @Override
    protected void pushEntities() {
        // Pixies pass through other entities
    }

    @Override
    public boolean canBeLeashed() {
        return false;
    }

    @Override
    @NotNull
    protected PathNavigation createNavigation(@NotNull Level worldIn) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, worldIn);
        nav.setCanOpenDoors(false);
        return nav;
    }

    @NotNull
    public PixieVariantDataComponent getVariant() {
        Source source = Sources.get(Identifier.parse(this.entityData.get(DATA_SOURCE_TAG)));
        return new PixieVariantDataComponent(PixieRank.byId(this.entityData.get(DATA_RANK_ID)), source == null ? Sources.EARTH : source);
    }

    private void setVariant(@NotNull PixieVariantDataComponent variant) {
        this.entityData.set(DATA_RANK_ID, variant.rank().getId());
        this.entityData.set(DATA_SOURCE_TAG, variant.source().getId().toString());
    }

    @Override
    @SuppressWarnings("unchecked")
    public <T> @Nullable T get(@NotNull DataComponentType<? extends T> type) {
        return type == DataComponentsPM.PIXIE_VARIANT.get() ? castComponentValue((DataComponentType<T>)type, this.getVariant()) : super.get(type);
    }

    @Override
    protected void applyImplicitComponents(@NotNull DataComponentGetter components) {
        this.applyImplicitComponentIfPresent(components, DataComponentsPM.PIXIE_VARIANT.get());
        super.applyImplicitComponents(components);
    }

    @Override
    protected <T> boolean applyImplicitComponent(@NotNull DataComponentType<T> type, @NotNull T value) {
        if (type == DataComponentsPM.PIXIE_VARIANT.get()) {
            this.setVariant(castComponentValue(DataComponentsPM.PIXIE_VARIANT.get(), value));
            return true;
        } else {
            return super.applyImplicitComponent(type, value);
        }
    }

    protected static class RandomFlyGoal extends Goal {
        protected final AbstractPixieEntity pixie;
        protected final PathNavigation navigator;
        protected final float wanderDistance;
        protected int timeToRecalcPath;
        
        public RandomFlyGoal(AbstractPixieEntity pixie, float wanderDistance) {
            this.pixie = pixie;
            this.navigator = this.pixie.getNavigation();
            this.wanderDistance = wanderDistance;
            this.setFlags(EnumSet.of(Goal.Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            MoveControl movementController = this.pixie.getMoveControl();
            if (!movementController.hasWanted()) {
                return true;
            } else {
                double dx = movementController.getWantedX() - this.pixie.getX();
                double dy = movementController.getWantedY() - this.pixie.getY();
                double dz = movementController.getWantedZ() - this.pixie.getZ();
                double dist = dx * dx + dy * dy + dz * dz;
                return dist < 1.0D || dist > 3600.0D;
            }
        }

        @Override
        public boolean canContinueToUse() {
            return this.timeToRecalcPath > 0;
        }

        @Override
        public void start() {
            this.timeToRecalcPath = 0;
        }

        @Override
        public void tick() {
            if (--this.timeToRecalcPath <= 0) {
                this.timeToRecalcPath = 40;
                RandomSource random = this.pixie.getRandom();
                double d0 = this.pixie.getX() + (double)((random.nextFloat() * 2.0F - 1.0F) * this.wanderDistance);
                double d1 = this.pixie.getY() + (double)((random.nextFloat() * 2.0F - 1.0F) * 2.0F);
                double d2 = this.pixie.getZ() + (double)((random.nextFloat() * 2.0F - 1.0F) * this.wanderDistance);
                this.navigator.moveTo(d0, d1, d2, 1.0D);
            }
        }
    }
}
