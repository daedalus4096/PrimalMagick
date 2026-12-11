package com.verdantartifice.primalmagick.common.entities.pixies.guardians;

import com.verdantartifice.primalmagick.client.fx.FxDispatcher;
import com.verdantartifice.primalmagick.common.components.PixieVariantDataComponent;
import com.verdantartifice.primalmagick.common.entities.misc.PixieHouseEntity;
import com.verdantartifice.primalmagick.common.entities.pixies.IPixie;
import com.verdantartifice.primalmagick.common.entities.pixies.PixieRank;
import com.verdantartifice.primalmagick.common.items.misc.DrainedPixieItem;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.common.spells.SpellPropertiesPM;
import com.verdantartifice.primalmagick.common.spells.payloads.AbstractSpellPayload;
import com.verdantartifice.primalmagick.common.spells.payloads.SpellPayloadsPM;
import com.verdantartifice.primalmagick.common.spells.vehicles.BoltSpellVehicle;
import net.minecraft.core.BlockPos;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.TimeUtil;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.NeutralMob;
import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.MoveTowardsTargetGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RangedAttackGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.ResetUniversalAngerTargetGoal;
import net.minecraft.world.entity.ai.goal.target.TargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.ai.targeting.TargetingConditions;
import net.minecraft.world.entity.animal.FlyingAnimal;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.annotation.Nonnull;
import java.util.EnumSet;
import java.util.Optional;

/**
 * Definition of a guardian pixie that is deployed by a Pixie House in self-defense.
 *
 * @author Daedalus4096
 */
public abstract class AbstractGuardianPixieEntity extends PathfinderMob implements NeutralMob, FlyingAnimal, RangedAttackMob, IPixie {
    protected static final EntityDataAccessor<Long> DATA_ANGER_END_TIME = SynchedEntityData.defineId(AbstractGuardianPixieEntity.class, EntityDataSerializers.LONG);
    protected static final EntityDataAccessor<Optional<EntityReference<LivingEntity>>> DATA_HOME = SynchedEntityData.defineId(AbstractGuardianPixieEntity.class, EntityDataSerializers.OPTIONAL_LIVING_ENTITY_REFERENCE);
    protected static final EntityDataAccessor<Integer> DATA_RANK_ID = SynchedEntityData.defineId(AbstractGuardianPixieEntity.class, EntityDataSerializers.INT);
    protected static final EntityDataAccessor<String> DATA_SOURCE_TAG = SynchedEntityData.defineId(AbstractGuardianPixieEntity.class, EntityDataSerializers.STRING);
    protected static final UniformInt ANGER_TIME_RANGE = TimeUtil.rangeOfSeconds(20, 39);
    protected static final byte PIXIE_DUST_EVENT = 15;

    @Nullable protected Source source;
    @Nullable protected SpellPackage spellCache;
    protected int attackTimer;
    @Nullable protected EntityReference<LivingEntity> angerTarget;
    @Nullable protected PixieHouseEntity homeCache;

    protected AbstractGuardianPixieEntity(EntityType<? extends AbstractGuardianPixieEntity> pEntityType, Level pLevel) {
        super(pEntityType, pLevel);
        this.moveControl = new FlyingMoveControl(this, 20, false);
    }

    public static <T extends AbstractGuardianPixieEntity> T spawn(EntityType<T> entityType, PixieVariantDataComponent variant, PixieHouseEntity home, ServerLevel level, BlockPos pos) {
        T pixie = entityType.create(level, $ -> {}, pos, EntitySpawnReason.SPAWN_ITEM_USE, true, true);
        if (pixie != null) {
            pixie.setVariant(variant);
            pixie.setHome(home);
            level.addFreshEntityWithPassengers(pixie);
        }
        return pixie;
    }

    @NotNull
    public PixieVariantDataComponent getVariant() {
        Source source = Sources.get(Identifier.parse(this.entityData.get(DATA_SOURCE_TAG)));
        return new PixieVariantDataComponent(PixieRank.byId(this.entityData.get(DATA_RANK_ID)), source == null ? Sources.EARTH : source);
    }

    public void setVariant(@NotNull PixieVariantDataComponent variant) {
        this.entityData.set(DATA_RANK_ID, variant.rank().getId());
        this.entityData.set(DATA_SOURCE_TAG, variant.source().getId().toString());
        this.source = variant.source();
    }

    @Nullable
    public PixieHouseEntity getHome() {
        if (this.homeCache == null) {
            this.homeCache = this.entityData.get(DATA_HOME).map(ref -> EntityReference.getLivingEntity(ref, this.level()))
                    .map(l -> l instanceof PixieHouseEntity pixieHouseEntity ? pixieHouseEntity : null).orElse(null);
        }
        return this.homeCache;
    }

    public void setHome(@NotNull PixieHouseEntity home) {
        this.homeCache = home;
        this.entityData.set(DATA_HOME, Optional.of(EntityReference.of(home)));
    }

    @Override
    public boolean isFlying() {
        return !this.onGround();
    }

    @Nonnull
    protected SpellPackage createSpellPackage() {
        // Not all pixie spells need the duration property, but those that don't need it will ignore it
        return SpellPackage.builder().name("Pixie Bolt")
                .vehicle().type(BoltSpellVehicle.INSTANCE).with(SpellPropertiesPM.RANGE.get(), 2).end()
                .payload().type(this.getSpellPayload()).with(SpellPropertiesPM.POWER.get(), this.getSpellPower()).with(SpellPropertiesPM.DURATION.get(), this.getSpellPower()).end()
                .build();
    }

    @Nonnull
    protected AbstractSpellPayload<?> getSpellPayload() {
        return SpellPayloadsPM.getSpellDamagePayload(this.getPixieSource());
    }

    @Nonnull
    protected SpellPackage getSpellPackage() {
        if (this.spellCache == null) {
            this.spellCache = this.createSpellPackage();
        }
        return this.spellCache;
    }

    @Override
    protected void registerGoals() {
        super.registerGoals();
        this.goalSelector.addGoal(1, new StayNearHomeGoal(this, 0.9D, 16F, 10F));
        this.goalSelector.addGoal(2, new RangedAttackGoal(this, 1.0D, 20, 30, 10.0F));
        this.goalSelector.addGoal(3, new MoveTowardsTargetGoal(this, 0.9D, 32.0F));
        this.goalSelector.addGoal(4, new EnterHomeGoal(this, 0.5F));
        this.goalSelector.addGoal(5, new ReturnHomeGoal(this, 0.9D, 0.5F));
        this.goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0F));
        this.goalSelector.addGoal(8, new RandomLookAroundGoal(this));
        this.targetSelector.addGoal(1, new HomeAngerTargetGoal(this));
        this.targetSelector.addGoal(3, new HurtByTargetGoal(this));
        this.targetSelector.addGoal(5, new ResetUniversalAngerTargetGoal<>(this, false));
    }

    @Override
    protected void defineSynchedData(@NotNull SynchedEntityData.Builder pBuilder) {
        super.defineSynchedData(pBuilder);
        pBuilder.define(DATA_ANGER_END_TIME, 0L);
        pBuilder.define(DATA_HOME, Optional.empty());
        pBuilder.define(DATA_RANK_ID, PixieRank.DEFAULT.getId());
        pBuilder.define(DATA_SOURCE_TAG, Sources.EARTH.getId().toString());
    }

    @Override
    public void addAdditionalSaveData(@NotNull ValueOutput output) {
        super.addAdditionalSaveData(output);
        this.addPersistentAngerSaveData(output);
        if (this.getHome() != null) {
            output.store("HomeEntity", EntityReference.codec(), EntityReference.of(this.getHome()));
        }
    }

    @Override
    public void readAdditionalSaveData(@NotNull ValueInput input) {
        super.readAdditionalSaveData(input);
        this.readPersistentAngerSaveData(this.level(), input);
        input.read("HomeEntity", EntityReference.<LivingEntity>codec()).ifPresent(ref -> {
            if (EntityReference.getLivingEntity(ref, this.level()) instanceof PixieHouseEntity house) {
                this.setHome(house);
            }
        });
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
    public long getPersistentAngerEndTime() {
        return this.entityData.get(DATA_ANGER_END_TIME);
    }

    @Override
    public void setPersistentAngerEndTime(long time) {
        this.entityData.set(DATA_ANGER_END_TIME, time);
    }

    @Override
    public @Nullable EntityReference<LivingEntity> getPersistentAngerTarget() {
        return this.angerTarget;
    }

    @Override
    public void setPersistentAngerTarget(@Nullable EntityReference<LivingEntity> target) {
        this.angerTarget = target;
    }

    @Override
    public void startPersistentAngerTimer() {
        this.setTimeToRemainAngry(ANGER_TIME_RANGE.sample(this.random));
    }

    @Override
    public void aiStep() {
        super.aiStep();

        if (this.attackTimer > 0) {
            this.attackTimer--;
        }

        Level level = this.level();
        if (!level.isClientSide() && level instanceof ServerLevel serverLevel) {
            this.updatePersistentAnger(serverLevel, true);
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
    public void die(@NotNull DamageSource pDamageSource) {
        if (!this.isRemoved() && !this.dead && this.getHome() != null) {
            this.getHome().setHousedPixie(DrainedPixieItem.getDrainedPixie(this.getPixieRank(), this.getPixieSource()));
            this.getHome().removeDeployedPixie();
        }
        super.die(pDamageSource);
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
    protected PathNavigation createNavigation(@NotNull Level level) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
        nav.setCanOpenDoors(false);
        return nav;
    }

    @Override
    public void performRangedAttack(@NotNull LivingEntity target, float distanceFactor) {
        this.getSpellPackage().cast(this.level(), this, ItemStack.EMPTY);
    }

    protected static class StayNearHomeGoal extends Goal {
        private final AbstractGuardianPixieEntity mob;
        @Nullable private LivingEntity home;
        @Nullable private Vec3 wantedPos;
        private final double speedModifier;
        private final double startDistanceSqr;
        private final double stopDistanceSqr;

        public StayNearHomeGoal(AbstractGuardianPixieEntity mob, double speedModifier, float startDistance, float stopDistance) {
            this.mob = mob;
            this.speedModifier = speedModifier;
            this.startDistanceSqr = startDistance * startDistance;
            this.stopDistanceSqr = stopDistance * stopDistance;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            this.home = this.mob.getHome();
            if (this.home == null) {
                return false;
            } else if (this.home.distanceToSqr(this.mob) < this.startDistanceSqr) {
                return false;
            } else {
                this.wantedPos = this.home.position().add(0D, 1.5D, 0D);
                return true;
            }
        }

        @Override
        public boolean canContinueToUse() {
            return !this.mob.getNavigation().isDone() && this.home != null && this.home.isAlive() && this.home.distanceToSqr(this.mob) > this.stopDistanceSqr;
        }

        @Override
        public void stop() {
            this.home = null;
        }

        @Override
        public void start() {
            if (this.wantedPos != null) {
                this.mob.getNavigation().moveTo(this.wantedPos.x(), this.wantedPos.y(), this.wantedPos.z(), this.speedModifier);
            }
        }
    }

    protected static class EnterHomeGoal extends Goal {
        private final AbstractGuardianPixieEntity mob;
        @Nullable private PixieHouseEntity home;
        private final double withinDistanceSqr;

        public EnterHomeGoal(AbstractGuardianPixieEntity mob, float withinDistance) {
            this.mob = mob;
            this.withinDistanceSqr = withinDistance * withinDistance;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            this.home = this.mob.getHome();
            if (this.home == null) {
                return false;
            } else if (this.mob.getPersistentAngerTarget() != null) {
                // Don't return home if there's still a target to attack
                return false;
            } else {
                return this.home.distanceToSqr(this.mob) < this.withinDistanceSqr;
            }
        }

        @Override
        public void start() {
            if (this.home != null) {
                this.home.undeployGuardian();
            }
        }
    }

    protected static class ReturnHomeGoal extends Goal {
        private final AbstractGuardianPixieEntity mob;
        @Nullable private LivingEntity home;
        @Nullable private Vec3 wantedPos;
        private final double speedModifier;
        private final double targetDistanceSqr;

        public ReturnHomeGoal(AbstractGuardianPixieEntity mob, double speedModifier, float targetDistance) {
            this.mob = mob;
            this.speedModifier = speedModifier;
            this.targetDistanceSqr = targetDistance * targetDistance;
            this.setFlags(EnumSet.of(Flag.MOVE));
        }

        @Override
        public boolean canUse() {
            this.home = this.mob.getHome();
            if (this.home == null) {
                return false;
            } else if (this.mob.getPersistentAngerTarget() != null) {
                // Don't return home if there's still a target to attack
                return false;
            } else if (this.home.distanceToSqr(this.mob) < this.targetDistanceSqr) {
                return false;
            } else {
                this.wantedPos = this.home.position().add(0D, 1.5D, 0D);
                return true;
            }
        }

        @Override
        public boolean canContinueToUse() {
            return !this.mob.getNavigation().isDone() && this.home != null && this.home.isAlive() && this.home.distanceToSqr(this.mob) > this.targetDistanceSqr;
        }

        @Override
        public void stop() {
            this.home = null;
        }

        @Override
        public void start() {
            if (this.wantedPos != null) {
                this.mob.getNavigation().moveTo(this.wantedPos.x(), this.wantedPos.y(), this.wantedPos.z(), this.speedModifier);
            }
        }
    }

    protected static class HomeAngerTargetGoal extends TargetGoal {
        private final AbstractGuardianPixieEntity mob;
        private LivingEntity attacked;
        private int timestamp;

        public HomeAngerTargetGoal(AbstractGuardianPixieEntity mob) {
            super(mob, false);
            this.mob = mob;
            this.setFlags(EnumSet.of(Goal.Flag.TARGET));
        }

        @Override
        public boolean canUse() {
            PixieHouseEntity home = this.mob.getHome();
            if (home != null && home.getTarget() != null) {
                this.attacked = home.getTarget();
                int time = home.getTargetTimestamp();
                return time != this.timestamp && this.canAttack(this.attacked, TargetingConditions.DEFAULT);
            } else {
                return false;
            }
        }

        @Override
        public void start() {
            this.mob.setPersistentAngerTarget(EntityReference.of(this.attacked));
            this.mob.setTarget(this.attacked);
            PixieHouseEntity home = this.mob.getHome();
            if (home != null) {
                this.timestamp = home.getTargetTimestamp();
            }
            super.start();
        }
    }
}
