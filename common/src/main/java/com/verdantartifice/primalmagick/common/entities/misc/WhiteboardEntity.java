package com.verdantartifice.primalmagick.common.entities.misc;

import com.google.common.collect.Sets;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.components.WhiteboardDataComponent;
import com.verdantartifice.primalmagick.common.entities.EntityDataSerializersPM;
import com.verdantartifice.primalmagick.common.entities.EntityTypesPM;
import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.research.ResearchEntry;
import com.verdantartifice.primalmagick.common.research.ResearchManager;
import com.verdantartifice.primalmagick.common.research.keys.ResearchEntryKey;
import com.verdantartifice.primalmagick.common.sounds.SoundsPM;
import com.verdantartifice.primalmagick.common.tags.ResearchEntryTagsPM;
import com.verdantartifice.primalmagick.common.util.InventoryUtils;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponentGetter;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.Packet;
import net.minecraft.network.protocol.game.ClientGamePacketListener;
import net.minecraft.network.protocol.game.ClientboundAddEntityPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.decoration.HangingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class WhiteboardEntity extends HangingEntity {
    private static final EntityDataAccessor<WhiteboardDataComponent> WHITEBOARD_DATA = SynchedEntityData.defineId(WhiteboardEntity.class, EntityDataSerializersPM.WHITEBOARD_DATA.get());

    public static final float DEPTH = 0.0625F;
    public static final int WIDTH = 3;
    public static final int HEIGHT = 2;

    public WhiteboardEntity(EntityType<? extends WhiteboardEntity> type, Level level) {
        super(type, level);
    }

    private WhiteboardEntity(Level level, BlockPos pos) {
        super(EntityTypesPM.WHITEBOARD.get(), level, pos);
    }

    public WhiteboardEntity(Level level, BlockPos pos, Direction direction) {
        this(level, pos);
        this.setDirection(direction);
    }

    public WhiteboardEntity(Level level, BlockPos pos, Direction direction, WhiteboardDataComponent dataComponent) {
        this(level, pos, direction);
        this.setWhiteboardData(dataComponent);
    }

    @Override
    protected void defineSynchedData(@NotNull SynchedEntityData.Builder entityData) {
        super.defineSynchedData(entityData);
        entityData.define(WHITEBOARD_DATA, WhiteboardDataComponent.EMPTY);
    }

    private void setWhiteboardData(@NotNull WhiteboardDataComponent data) {
        this.entityData.set(WHITEBOARD_DATA, data);
    }

    public WhiteboardDataComponent getWhiteboardData() {
        return this.entityData.get(WHITEBOARD_DATA);
    }

    public <T> @Nullable T get(@NotNull DataComponentType<? extends T> type) {
        return type == DataComponentsPM.WHITEBOARD.get() ? castComponentValue(type, this.getWhiteboardData()) : super.get(type);
    }

    @Override
    protected void applyImplicitComponents(@NotNull DataComponentGetter components) {
        this.applyImplicitComponentIfPresent(components, DataComponentsPM.WHITEBOARD.get());
        super.applyImplicitComponents(components);
    }

    @Override
    protected <T> boolean applyImplicitComponent(@NotNull DataComponentType<T> type, @NotNull T value) {
        if (type == DataComponentsPM.WHITEBOARD.get()) {
            this.setWhiteboardData(castComponentValue(DataComponentsPM.WHITEBOARD.get(), value));
            return true;
        } else {
            return super.applyImplicitComponent(type, value);
        }
    }

    @SuppressWarnings("deprecation")
    @Override
    protected void addAdditionalSaveData(@NotNull ValueOutput output) {
        output.store("Facing", Direction.LEGACY_ID_CODEC_2D, this.getDirection());
        super.addAdditionalSaveData(output);

        ValueOutput.ValueOutputList childList = output.childrenList("ResearchEntries");
        this.getWhiteboardData().entries().stream().map(Holder::unwrapKey).forEach(entryOpt -> {
            entryOpt.ifPresent(entryKey -> {
                ValueOutput child = childList.addChild();
                child.store("Id", Identifier.CODEC, entryKey.identifier());
            });
        });
    }

    @SuppressWarnings("deprecation")
    @Override
    protected void readAdditionalSaveData(@NotNull ValueInput input) {
        Direction direction = input.read("Facing", Direction.LEGACY_ID_CODEC_2D).orElse(Direction.SOUTH);
        super.readAdditionalSaveData(input);
        this.setDirection(direction);

        List<Holder<ResearchEntry>> data = new ArrayList<>();
        HolderLookup.Provider registries = Objects.requireNonNull(input.lookup());
        input.childrenList("ResearchEntries").ifPresent(childList -> {
            childList.forEach(child -> {
                child.read("Id", Identifier.CODEC).map(id -> ResourceKey.create(RegistryKeysPM.RESEARCH_ENTRIES, id)).flatMap(registries::get).ifPresent(data::add);
            });
        });
        this.setWhiteboardData(new WhiteboardDataComponent(data));
    }

    @Override
    @NotNull
    protected AABB calculateBoundingBox(@NotNull BlockPos blockPos, @NotNull Direction direction) {
        final float shiftToBlockWall = 0.46875F;
        Vec3 attachedToWall = Vec3.atCenterOf(pos).relative(direction, -shiftToBlockWall);
        double horizontalOffset = this.offsetForPaintingSize(WIDTH);
        double verticalOffset = this.offsetForPaintingSize(HEIGHT);
        Direction left = direction.getCounterClockWise();
        Vec3 position = attachedToWall.relative(left, horizontalOffset).relative(Direction.UP, verticalOffset);
        Direction.Axis axis = direction.getAxis();
        double xSize = axis == Direction.Axis.X ? (double)DEPTH : (double)WIDTH;
        double zSize = axis == Direction.Axis.Z ? (double)DEPTH : (double)WIDTH;
        return AABB.ofSize(position, xSize, HEIGHT, zSize);
    }

    private double offsetForPaintingSize(int size) {
        return size % 2 == 0 ? (double)0.5F : (double)0.0F;
    }

    @Override
    public void playPlacementSound() {
        this.playSound(SoundEvents.PAINTING_PLACE, 1.0F, 1.0F);
    }

    @Override
    public void dropItem(ServerLevel serverLevel, @Nullable Entity entity) {
        if (serverLevel.getGameRules().get(GameRules.ENTITY_DROPS)) {
            this.playSound(SoundEvents.PAINTING_BREAK, 1.0F, 1.0F);
            if (entity instanceof Player player && player.hasInfiniteMaterials()) {
                return;
            }

            ItemStack dropStack = new ItemStack(ItemsPM.WHITEBOARD.get());
            dropStack.set(DataComponentsPM.WHITEBOARD.get(), this.getWhiteboardData());
            this.spawnAtLocation(serverLevel, dropStack);
        }
    }

    @Override
    public void snapTo(double x, double y, double z, float yRot, float xRot) {
        this.setPos(x, y, z);
    }

    @Override
    @NotNull
    public Vec3 trackingPosition() {
        return Vec3.atLowerCornerOf(this.pos);
    }

    @Override
    @NotNull
    public Packet<ClientGamePacketListener> getAddEntityPacket(@NotNull ServerEntity serverEntity) {
        return new ClientboundAddEntityPacket(this, this.getDirection().get3DDataValue(), this.getPos());
    }

    @Override
    public void recreateFromPacket(@NotNull ClientboundAddEntityPacket packet) {
        super.recreateFromPacket(packet);
        this.setDirection(Direction.from3DDataValue(packet.getData()));
    }

    @Override
    public @Nullable ItemStack getPickResult() {
        return new ItemStack(ItemsPM.WHITEBOARD.get());
    }

    @Override
    @NotNull
    public InteractionResult interact(@NotNull Player player, @NotNull InteractionHand hand, @NotNull Vec3 location) {
        if (this.isAlive()) {
            RegistryAccess registries = player.registryAccess();
            Set<Holder<ResearchEntry>> boardEntries = new HashSet<>(this.getWhiteboardData().entries());
            int boardSize = boardEntries.size();

            if (player.getItemInHand(hand).is(ItemsPM.MAGNIFYING_GLASS.get())) {
                // Cycle the tooltip display mode in the player's settings
                Services.CAPABILITIES.settings(player).ifPresent(settings -> {
                    settings.setWhiteboardSettings(settings.getWhiteboardSettings().withNextTooltipDisplay());
                    if (player instanceof ServerPlayer serverPlayer) {
                        settings.sync(serverPlayer);
                        player.sendSystemMessage(settings.getWhiteboardSettings().tooltipDisplay().getActivationMessage());
                    }
                });
                return InteractionResult.SUCCESS;
            } else if (player.getItemInHand(hand).is(Items.WATER_BUCKET)) {
                // Erase the whiteboard
                this.setWhiteboardData(WhiteboardDataComponent.EMPTY);
                if (!player.getAbilities().instabuild) {
                    player.setItemInHand(hand, new ItemStack(Items.BUCKET));
                }
                player.sendOverlayMessage(Component.translatable("event.primalmagick.whiteboard.erase_success", boardEntries.size()).withStyle(ChatFormatting.GREEN));
                player.playSound(SoundEvents.BUCKET_EMPTY);
                return InteractionResult.SUCCESS;
            } else {
                // Retrieve all of the player's eligible research entries; eligible entries are the set of non-internal ones plus source unlocks
                Set<Holder<ResearchEntry>> playerEntries = Services.CAPABILITIES.knowledge(player).map(knowledge -> knowledge.getResearchSet().stream()
                                .map(abstractResearchKey -> abstractResearchKey instanceof ResearchEntryKey key ? key : null)
                                .filter(Objects::nonNull)
                                .map(key -> registries.lookupOrThrow(RegistryKeysPM.RESEARCH_ENTRIES).get(key.getRootKey()).orElse(null))
                                .filter(Objects::nonNull)
                                .filter(holder -> holder.is(ResearchEntryTagsPM.SOURCE_UNLOCK) || !holder.value().flags().internal())
                                .map(holder -> (Holder<ResearchEntry>)holder)
                                .collect(Collectors.toSet()))
                        .orElseGet(HashSet::new);
                Set<Holder<ResearchEntry>> union = Sets.union(boardEntries, playerEntries).immutableCopy();
                int unionSize = union.size();
                int differenceSize = Sets.difference(boardEntries, playerEntries).size();

                if (player.getItemInHand(hand).is(ItemsPM.ENCHANTED_INK.get())) {
                    // Write to the whiteboard if enough enchanted ink is in inventory
                    int contributableCount = unionSize - boardSize;
                    if (contributableCount > 0) {
                        // Check to see if the player has enough enchanted ink, waiving if in creative mode
                        if (player.getAbilities().instabuild || InventoryUtils.consumeItem(player, ItemsPM.ENCHANTED_INK.get(), contributableCount, false)) {
                            this.setWhiteboardData(new WhiteboardDataComponent(union.stream().toList()));
                            player.sendOverlayMessage(Component.translatable("event.primalmagick.whiteboard.write_success", contributableCount).withStyle(ChatFormatting.GREEN));
                            player.playSound(SoundsPM.WRITING.get());
                            return InteractionResult.SUCCESS;
                        } else {
                            player.sendOverlayMessage(Component.translatable("event.primalmagick.whiteboard.not_enough_ink", contributableCount).withStyle(ChatFormatting.RED));
                            return InteractionResult.FAIL;
                        }
                    }
                } else {
                    // Read from the whiteboard
                    if (differenceSize > 0) {
                        boardEntries.forEach(entryHolder -> ResearchManager.forceGrantWithAllParents(player, entryHolder));
                        player.sendOverlayMessage(Component.translatable("event.primalmagick.whiteboard.read_success", differenceSize).withStyle(ChatFormatting.GREEN));
                        player.playSound(SoundsPM.WRITING.get());
                        return InteractionResult.SUCCESS;
                    }
                }
            }
        }
        return InteractionResult.PASS;
    }
}
