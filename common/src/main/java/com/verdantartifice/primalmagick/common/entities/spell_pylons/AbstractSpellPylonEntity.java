package com.verdantartifice.primalmagick.common.entities.spell_pylons;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/**
 * Entity definition for a spell pylon, which is a deployable block-like entity, similar to a Pixie House, which can
 * cast spells from a scroll provided to it. Maintains an internal buffer of mana, scaling with tier, which can be
 * refilled either by inserting a wand in its GUI or through a mana network. Its GUI also allows for selection of a
 * targeting strategy which the pylon will use to pick targets for its spells.
 *
 * @author Daedalus4096
 */
public abstract class AbstractSpellPylonEntity extends LivingEntity {
    protected final float ageSalt;

    protected AbstractSpellPylonEntity(EntityType<? extends AbstractSpellPylonEntity> type, Level level) {
        super(type, level);
        this.ageSalt = 40F * this.getRandom().nextFloat();
    }

    public static AttributeSupplier.Builder getAttributeModifiers() {
        return createLivingAttributes().add(Attributes.MAX_HEALTH, 10.0D).add(Attributes.KNOCKBACK_RESISTANCE, 1.0D).add(Attributes.STEP_HEIGHT, 0.0D).add(Attributes.FOLLOW_RANGE, 16.0D);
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

    @Override
    protected void dropCustomDeathLoot(@NotNull ServerLevel level, @NotNull DamageSource source, boolean killedByPlayer) {
        super.dropCustomDeathLoot(level, source, killedByPlayer);
        // TODO Drop inserted spell scroll, if any
    }

    @Override
    @NotNull
    public InteractionResult interact(@NotNull Player player, @NotNull InteractionHand hand, @NotNull Vec3 location) {
        // TODO Only allow interaction by permitted players
        if (this.level() instanceof ServerLevel serverLevel && this.isAlive()) {
            if (player.isSecondaryUseActive()) {
                this.spawnAtLocation(serverLevel, this.getDropItem(), 0.0F);
                // TODO Drop inserted spell scroll, if any
                serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.AMETHYST_BLOCK_BREAK, SoundSource.BLOCKS, 0.75F, 0.8F);
                this.discard();
                return InteractionResult.SUCCESS;
            } else if (player.getItemInHand(hand).isEmpty()) {
                // TODO Open configuration menu
                serverLevel.playSound(null, this.getX(), this.getY(), this.getZ(), SoundEvents.AMETHYST_BLOCK_PLACE, SoundSource.BLOCKS, 0.75F, 0.8F);
                return InteractionResult.SUCCESS;
            } else {
                return super.interact(player, hand, location);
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
}
