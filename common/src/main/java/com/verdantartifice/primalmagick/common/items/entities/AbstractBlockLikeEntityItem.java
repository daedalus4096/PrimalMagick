package com.verdantartifice.primalmagick.common.items.entities;

import com.verdantartifice.primalmagick.common.entities.EntityTypesPM;
import com.verdantartifice.primalmagick.common.entities.misc.PixieHouseEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntitySpawnReason;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

import java.util.Optional;
import java.util.function.Consumer;

/**
 * Base class for an item that spawns an entity in the world which snaps to the center of the block on which it's
 * placed. Typically used for stationary entities which behave like blocks, such as Pixie Houses or Spell Pylons.
 *
 * @param <T> the class of entity to be spawned
 */
public abstract class AbstractBlockLikeEntityItem<T extends Entity> extends Item {
    protected final EntityType<T> entityType;

    protected AbstractBlockLikeEntityItem(EntityType<T> entityType, Item.Properties properties) {
        super(properties);
        this.entityType = entityType;
    }

    @Override
    @NotNull
    public InteractionResult useOn(@NotNull UseOnContext pContext) {
        Direction direction = pContext.getClickedFace();
        if (direction == Direction.DOWN) {
            return InteractionResult.FAIL;
        } else {
            Level level = pContext.getLevel();
            BlockPlaceContext blockPlaceContext = new BlockPlaceContext(pContext);
            BlockPos blockPos = blockPlaceContext.getClickedPos();
            ItemStack itemStack = pContext.getItemInHand();
            Vec3 vec3 = Vec3.atBottomCenterOf(blockPos);
            AABB aabb = this.entityType.getDimensions().makeBoundingBox(vec3.x(), vec3.y(), vec3.z());
            if (level.noCollision(null, aabb) && level.getEntities(null, aabb).isEmpty()) {
                if (level instanceof ServerLevel serverLevel) {
                    Consumer<T> consumer = EntityType.createDefaultStackConfig(serverLevel, itemStack, pContext.getPlayer());
                    T entity = this.entityType.create(serverLevel, consumer, blockPos, EntitySpawnReason.SPAWN_ITEM_USE, true, true);
                    if (entity == null) {
                        return InteractionResult.FAIL;
                    }

                    float facing = (float) Mth.floor((Mth.wrapDegrees(pContext.getRotation() - 180.0F) + 45.0F) / 90.0F) * 90.0F;
                    entity.snapTo(entity.getX(), entity.getY(), entity.getZ(), facing, 0.0F);
                    serverLevel.addFreshEntityWithPassengers(entity);

                    this.getPlacementSound().ifPresent(sound ->
                            level.playSound(null, entity.getX(), entity.getY(), entity.getZ(), sound, SoundSource.BLOCKS, 0.75F, 0.8F));
                    entity.gameEvent(GameEvent.ENTITY_PLACE, pContext.getPlayer());
                }

                if (pContext.getPlayer() != null && !pContext.getPlayer().getAbilities().instabuild) {
                    itemStack.shrink(1);
                }

                return InteractionResult.SUCCESS;
            } else {
                return InteractionResult.FAIL;
            }
        }
    }

    protected Optional<SoundEvent> getPlacementSound() {
        return Optional.empty();
    }
}
