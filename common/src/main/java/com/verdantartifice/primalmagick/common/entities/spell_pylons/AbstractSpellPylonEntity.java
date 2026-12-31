package com.verdantartifice.primalmagick.common.entities.spell_pylons;

import com.mojang.logging.LogUtils;
import com.verdantartifice.primalmagick.client.fx.FxDispatcher;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.entities.EntityDataSerializersPM;
import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.mana.ManaStorageDataComponent;
import com.verdantartifice.primalmagick.common.mana.TooltipStyle;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.SourceList;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AnimationState;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.joml.Math;
import org.slf4j.Logger;

import java.util.Arrays;
import java.util.Optional;
import java.util.Set;

/**
 * Entity definition for a spell pylon, which is a deployable block-like entity, similar to a Pixie House, which can
 * cast spells from a scroll provided to it. Maintains an internal buffer of mana, scaling with tier, which can be
 * refilled either by inserting a wand in its GUI or through a mana network. Its GUI also allows for selection of a
 * targeting strategy which the pylon will use to pick targets for its spells.
 *
 * @author Daedalus4096
 */
public abstract class AbstractSpellPylonEntity extends LivingEntity {
    private static final Logger LOGGER = LogUtils.getLogger();

    private static final EntityDataAccessor<ManaStorageDataComponent> MANA_STORAGE = SynchedEntityData.defineId(AbstractSpellPylonEntity.class, EntityDataSerializersPM.MANA_STORAGE.get());
    private static final EntityDataAccessor<Optional<SpellPackage>> SPELL_PACKAGE = SynchedEntityData.defineId(AbstractSpellPylonEntity.class, EntityDataSerializersPM.OPTIONAL_SPELL_PACKAGE.get());

    protected static final int ROD_COUNT = 3;
    protected static final int SURGE_DURATION = 20;

    public final AnimationState surgeAnimationState = new AnimationState();
    protected final float ageSalt;
    private final RodJitter[] rodJitters;

    protected int surgeTime = 0;

    protected AbstractSpellPylonEntity(EntityType<? extends AbstractSpellPylonEntity> type, Level level) {
        super(type, level);
        this.ageSalt = 40F * this.getRandom().nextFloat();
        this.rodJitters = new RodJitter[ROD_COUNT];
        for (int index = 0; index < this.rodJitters.length; index++) {
            this.rodJitters[index] = RodJitter.create(this.getRandom());
        }
    }

    public static AttributeSupplier.Builder getAttributeModifiers() {
        return createLivingAttributes().add(Attributes.MAX_HEALTH, 10.0D).add(Attributes.KNOCKBACK_RESISTANCE, 1.0D).add(Attributes.STEP_HEIGHT, 0.0D).add(Attributes.FOLLOW_RANGE, 16.0D);
    }

    @Override
    protected void defineSynchedData(@NotNull SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(MANA_STORAGE, ManaStorageDataComponent.EMPTY);
        entityData.define(SPELL_PACKAGE, Optional.empty());
    }

    private void setManaStorage(@NotNull ManaStorageDataComponent manaStorage) {
        this.entityData.set(MANA_STORAGE, manaStorage);
    }

    @NotNull
    public ManaStorageDataComponent getManaStorage() {
        return this.entityData.get(MANA_STORAGE);
    }

    protected abstract int getMaxManaCapacityValue();

    private void setSpellPackage(@NotNull Optional<SpellPackage> spellPackageOpt) {
        this.entityData.set(SPELL_PACKAGE, spellPackageOpt);

        // Update the pylon's mana storage to allow for mana intake of the spell's source, and only that source
        spellPackageOpt.ifPresentOrElse(
                spellPackage -> {
                    Source spellSource = spellPackage.payload().getComponent().getSource();
                    SourceList newCapacity = SourceList.EMPTY.add(spellSource, this.getMaxManaCapacityValue());
                    SourceList newStored = this.getManaStorage().manaStored().trim(newCapacity);
                    // FIXME Find more constrained values for receive and extract limits
                    this.setManaStorage(new ManaStorageDataComponent(newCapacity, Integer.MAX_VALUE, Integer.MAX_VALUE, newStored, Set.of(spellSource), TooltipStyle.BASIC));
                },
                () -> this.setManaStorage(ManaStorageDataComponent.EMPTY)
        );
    }

    @NotNull
    public Optional<SpellPackage> getSpellPackage() {
        return this.entityData.get(SPELL_PACKAGE);
    }

    public int getSpellColor() {
        return this.getSpellPackage().map(spell -> ARGB.opaque(spell.payload().getComponent().getSource().getColor())).orElse(ARGB.transparent(0));
    }

    @Override
    public <T> @Nullable T get(@NotNull DataComponentType<? extends T> type) {
        if (type == DataComponentsPM.MANA_STORAGE.get()) {
            return castComponentValue(type, this.getManaStorage());
        } else {
            return super.get(type);
        }
    }

    @Override
    protected void applyImplicitComponents(@NotNull DataComponentGetter components) {
        this.applyImplicitComponentIfPresent(components, DataComponentsPM.MANA_STORAGE.get());
        super.applyImplicitComponents(components);
    }

    @Override
    protected <T> boolean applyImplicitComponent(@NotNull DataComponentType<T> type, @NotNull T value) {
        if (type == DataComponentsPM.MANA_STORAGE.get()) {
            this.setManaStorage(castComponentValue(DataComponentsPM.MANA_STORAGE.get(), value));
            return true;
        } else {
            return super.applyImplicitComponent(type, value);
        }
    }

    @Override
    protected void addAdditionalSaveData(@NotNull ValueOutput output) {
        super.addAdditionalSaveData(output);
        this.getSpellPackage().ifPresent(spellPackage -> {
            output.store("SpellPackage", SpellPackage.codec(), spellPackage);
        });
    }

    @Override
    protected void readAdditionalSaveData(@NotNull ValueInput input) {
        super.readAdditionalSaveData(input);
        this.setSpellPackage(input.read("SpellPackage", SpellPackage.codec()));
    }

    public float getAgeSalt() {
        return this.ageSalt;
    }

    @Override
    public void refreshDimensions() {
        double d0 = this.getX();
        double d1 = this.getY();
        double d2 = this.getZ();
        super.refreshDimensions();
        this.setPos(d0, d1, d2);
    }

    private boolean hasPhysics() {
        return !this.isNoGravity();
    }

    @Override
    public boolean isEffectiveAi() {
        return super.isEffectiveAi() && this.hasPhysics();
    }

    @Override
    public boolean isPushable() {
        return false;
    }

    @Override
    protected void doPush(@NotNull Entity pEntity) {
    }

    protected ItemStack getDropItem() {
        ItemStack retVal = this.getDropItemInner().create();
        // TODO Set any necessary data components, such as stored mana
        retVal.set(DataComponentsPM.MANA_STORAGE.get(), this.getManaStorage());
        return retVal;
    }

    /**
     * Gets an item stack template for the item to be dropped when the pylon is deconstructed in a controlled fashion.
     * Does not include any non-standard data components; those are added by {@link getDropItem}. Pylons do not drop
     * themselves when killed in combat.
     *
     * @return the template for the pylon's drop item
     */
    protected abstract ItemStackTemplate getDropItemInner();

    protected ItemStack getSpellScrollItem() {
        return this.getSpellPackage().map(spellPackage -> {
            ItemStack retVal = new ItemStack(ItemsPM.SPELL_SCROLL_FILLED.get());
            retVal.set(DataComponentsPM.SPELL_PACKAGE.get(), spellPackage);
            return retVal;
        }).orElse(ItemStack.EMPTY);
    }

    protected void dropSpellScroll(@NotNull ServerLevel level) {
        ItemStack spellScroll = this.getSpellScrollItem();
        if (!spellScroll.isEmpty()) {
            this.spawnAtLocation(level, spellScroll);
        }
    }

    @Override
    protected void dropCustomDeathLoot(@NotNull ServerLevel level, @NotNull DamageSource source, boolean killedByPlayer) {
        super.dropCustomDeathLoot(level, source, killedByPlayer);
        this.dropSpellScroll(level);    // Drop inserted spell scroll, if any
    }

    @Override
    @NotNull
    public InteractionResult interact(@NotNull Player player, @NotNull InteractionHand hand, @NotNull Vec3 location) {
        // TODO Only allow interaction by permitted players
        if (this.level() instanceof ServerLevel serverLevel && this.isAlive()) {
            if (player.isSecondaryUseActive()) {
                this.spawnAtLocation(serverLevel, this.getDropItem(), 0.0F);
                this.dropSpellScroll(serverLevel);  // Drop inserted spell scroll, if any
                serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.BLOCKS, 0.75F, 0.8F);
                this.discard();
                return InteractionResult.SUCCESS;
            } else if (player.getItemInHand(hand).isEmpty()) {
                // TODO Open configuration menu
                serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.AMETHYST_BLOCK_PLACE, SoundSource.BLOCKS, 0.75F, 0.8F);
                return InteractionResult.SUCCESS;
            } else if (player.getItemInHand(hand).is(ItemsPM.SPELL_SCROLL_FILLED.get()) && player.getItemInHand(hand).has(DataComponentsPM.SPELL_PACKAGE.get())) {
                // TODO Remove when configuration menu is implemented
                this.setSpellPackage(Optional.ofNullable(player.getItemInHand(hand).get(DataComponentsPM.SPELL_PACKAGE.get())));
                serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.AMETHYST_BLOCK_PLACE, SoundSource.BLOCKS, 0.75F, 0.8F);
                if (!player.getAbilities().instabuild) {
                    player.getItemInHand(hand).shrink(1);
                }
                return InteractionResult.SUCCESS;
            } else {
                return super.interact(player, hand, location);
            }
        }
        // TODO Remove when proper spell casting is added
        if (this.isAlive() && player.getItemInHand(hand).isEmpty()) {
            this.surgeTime = SURGE_DURATION;
            if (this.level().isClientSide() && this.getSpellPackage().isPresent()) {
                Vec3 loc = this.position().add(location);
                FxDispatcher.INSTANCE.spellImpact(loc.x(), loc.y(), loc.z(), 2, this.getSpellColor());
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    protected @Nullable SoundEvent getHurtSound(@NotNull DamageSource source) {
        return SoundEvents.AMETHYST_BLOCK_HIT;
    }

    @Override
    protected @Nullable SoundEvent getDeathSound() {
        return SoundEvents.AMETHYST_BLOCK_BREAK;
    }

    @Override
    @NotNull
    public LivingEntity.Fallsounds getFallSounds() {
        return new LivingEntity.Fallsounds(SoundEvents.AMETHYST_BLOCK_FALL, SoundEvents.AMETHYST_BLOCK_FALL);
    }

    @Override
    public boolean shouldRenderAtSqrDistance(double pDistance) {
        double d0 = this.getBoundingBox().getSize() * 4.0D;
        if (Double.isNaN(d0) || d0 == 0.0D) {
            d0 = 4.0D;
        }

        d0 *= 64.0D;
        return pDistance < d0 * d0;
    }

    @Override
    protected void tickHeadTurn(float pYRot) {
        this.yBodyRotO = this.yRotO;
        this.yBodyRot = this.getYRot();
    }

    @Override
    public void travel(@NotNull Vec3 pTravelVector) {
        if (this.hasPhysics()) {
            super.travel(pTravelVector);
        }
    }

    @Override
    public boolean skipAttackInteraction(@NotNull Entity pEntity) {
        return pEntity instanceof Player player && !this.level().mayInteract(player, this.blockPosition());
    }

    @Override
    public boolean isAffectedByPotions() {
        return false;
    }

    @Override
    public ItemStack getPickResult() {
        return this.getDropItemInner().create();
    }

    public boolean isSurging() {
        return this.surgeTime > 0;
    }

    public double[] getRodYOffsets(float partialTicks) {
        return Arrays.stream(this.rodJitters).mapToDouble(rj -> rj.getYOffset(partialTicks)).toArray();
    }

    @Override
    public void tick() {
        super.tick();

        // Tick each jitter tracker for the pylon's rods, creating a new one once each has run its course
        for (int index = 0; index < this.rodJitters.length; index++) {
            if (this.rodJitters[index].isComplete()) {
                this.rodJitters[index] = this.rodJitters[index].getNext(this.getRandom());
            } else {
                this.rodJitters[index].tick();
            }
        }

        // Tick down the pylon's casting surge timer
        this.surgeAnimationState.animateWhen(this.isSurging(), this.tickCount);
        this.surgeTime = Math.max(0, this.surgeTime - 1);
    }

    private static class RodJitter {
        private static final double SWING = 5.0D;
        private static final int MIN_AGE = 5;
        private static final int MAX_AGE = 30;
        private static final int MIN_DELAY = 5;
        private static final int MAX_DELAY = 15;

        private int age = 0;
        private final int lifetime;
        private final int delay;
        private final double lastY;
        private final double nextY;

        public RodJitter(int lifetime, int delay, double lastY, double nextY) {
            this.lifetime = lifetime;
            this.delay = delay;
            this.lastY = lastY;
            this.nextY = nextY;
        }

        @NotNull
        public static RodJitter create(@NotNull RandomSource random) {
            return new RodJitter(random.nextIntBetweenInclusive(MIN_AGE, MAX_AGE),
                    random.nextIntBetweenInclusive(MIN_DELAY, MAX_DELAY),
                    getRandomOffset(random),
                    getRandomOffset(random));
        }

        private static double getRandomOffset(@NotNull RandomSource random) {
            // Calculate an offset between -SWING and SWING
            return 2D * SWING * (random.nextDouble() - 0.5D);
        }

        public double getYOffset(float partialTicks) {
            return Mth.lerp(Math.min(1D, (this.age + partialTicks) / this.lifetime), this.lastY, this.nextY);
        }

        public boolean isComplete() {
            // Not complete until both the natural lifetime and the delay have run their course
            return this.age >= this.lifetime + this.delay;
        }

        public void tick() {
            this.age++;
        }

        @NotNull
        public RodJitter getNext(@NotNull RandomSource random) {
            // Create a new jitter tracker using the current tracker's nextY as its lastY, to continue motion smoothly
            return new RodJitter(random.nextIntBetweenInclusive(MIN_AGE, MAX_AGE), random.nextIntBetweenInclusive(MIN_DELAY, MAX_DELAY), this.nextY, getRandomOffset(random));
        }
    }
}
