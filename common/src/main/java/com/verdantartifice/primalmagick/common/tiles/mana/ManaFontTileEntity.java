package com.verdantartifice.primalmagick.common.tiles.mana;

import com.mojang.logging.LogUtils;
import com.verdantartifice.primalmagick.common.blocks.mana.ManaFontBlock;
import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.mana.network.IManaSupplier;
import com.verdantartifice.primalmagick.common.mana.network.RouteManager;
import com.verdantartifice.primalmagick.common.mana.network.RouteTable;
import com.verdantartifice.primalmagick.common.misc.DeviceTier;
import com.verdantartifice.primalmagick.common.network.PacketHandler;
import com.verdantartifice.primalmagick.common.network.packets.fx.ManaSparklePacket;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.research.ResearchManager;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.stats.StatsManager;
import com.verdantartifice.primalmagick.common.stats.StatsPM;
import com.verdantartifice.primalmagick.common.tiles.BlockEntityTypesPM;
import com.verdantartifice.primalmagick.common.tiles.base.AbstractTilePM;
import com.verdantartifice.primalmagick.common.tiles.base.ITieredDeviceBlockEntity;
import com.verdantartifice.primalmagick.common.util.EntityUtils;
import com.verdantartifice.primalmagick.common.util.InventoryUtils;
import com.verdantartifice.primalmagick.common.wands.IInteractWithWand;
import com.verdantartifice.primalmagick.common.wands.IWand;
import com.verdantartifice.primalmagick.common.wands.ManaManager;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.VisibleForTesting;
import org.slf4j.Logger;

import java.util.List;

/**
 * Definition of a mana font tile entity.  Provides the recharge and wand interaction
 * functionality for the corresponding block.
 * 
 * @author Daedalus4096
 */
public class ManaFontTileEntity extends AbstractTilePM implements IInteractWithWand, IManaSupplier, ITieredDeviceBlockEntity {
    protected static final Logger LOGGER = LogUtils.getLogger();
    protected static final int MAX_RECHARGE_DELAY = 10;

    protected int ticksExisted = 0;
    protected int rechargeDelay = 0;
    protected int mana;
    
    public ManaFontTileEntity(BlockPos pos, BlockState state) {
        super(BlockEntityTypesPM.MANA_FONT.get(), pos, state);
        this.mana = this.getInitialMana();
    }

    @Override
    protected void loadAdditional(@NotNull ValueInput input) {
        super.loadAdditional(input);
        this.mana = input.getIntOr("mana", 0);
        this.rechargeDelay = input.getIntOr("delay", 0);
    }
    
    @Override
    protected void saveAdditional(@NotNull ValueOutput output) {
        super.saveAdditional(output);
        output.putInt("mana", this.mana);
        output.putInt("delay", this.rechargeDelay);
    }

    @Override
    public void preRemoveSideEffects(@NotNull BlockPos pos, @NotNull BlockState state) {
        // Before the block entity is removed, invalidate its route table
        super.preRemoveSideEffects(pos, state);
        this.getRouteTable().invalidate();
    }

    public int getMana() {
        return this.mana;
    }

    /**
     * Sets the font's current mana level, to a max of its capacity.
     *
     * @param mana the new mana total for the font
     * @return true if the font's mana total was changed, false otherwise
     */
    public boolean setMana(int mana) {
        int startMana = this.getMana();
        this.mana = Math.min(mana, this.getManaCapacity());
        return this.getMana() != startMana;
    }
    
    public int getManaCapacity() {
        return this.getBlockState().getBlock() instanceof ManaFontBlock fontBlock ? fontBlock.getManaCapacity() : 0;
    }

    public int getManaRechargedPerTick() {
        return switch (this.getDeviceTier()) {
            case ENCHANTED -> 1;
            case BASIC, FORBIDDEN -> 5;
            case HEAVENLY, CREATIVE -> 25;
        };
    }

    protected int getInitialMana() {
        // A font should load into the world for the first time fully charged IFF it's an ancient font
        return this.getDeviceTier() == DeviceTier.BASIC ? this.getManaCapacity() : 0;
    }

    @Override
    public InteractionResult onWandRightClick(ItemStack wandStack, Level world, Player player, BlockPos pos, Direction direction) {
        if (wandStack.getItem() instanceof IWand wand) {
            // On initial interaction, save this tile's position into the wand's NBT for use during future ticks
            wand.setPositionInUse(wandStack, this.getBlockPos());
            return InteractionResult.SUCCESS;
        } else {
            return InteractionResult.FAIL;
        }
    }

    @Override
    public void onWandUseTick(ItemStack wandStack, Level level, Player player, Vec3 targetPos, int count) {
        if (count % 5 == 0) {
            this.doSiphon(wandStack, level, player, targetPos);
        }
    }
    
    public void doSiphon(ItemStack wandStack, Level level, Player player, Vec3 targetPos) {
        if (wandStack.getItem() instanceof IWand wand) {
            if (this.getBlockState().getBlock() instanceof ManaFontBlock fontBlock) {
                Source source = fontBlock.getSource();
                if (source != null) {
                    // Transfer mana from the font to the wand
                    int tap = Math.min(this.mana, wand.getSiphonAmount(wandStack));
                    int leftover = ManaManager.addMana(player, wandStack, source, tap);
                    if (leftover < tap) {
                        this.mana -= (tap - leftover);
                        this.rechargeDelay = MAX_RECHARGE_DELAY; // Delay recharging by a short amount to prevent visual stutter while siphoning
                        StatsManager.incrementValue(player, StatsPM.MANA_SIPHONED, (tap - leftover) / 100); // Record whole mana siphoned for stats
                        this.setChanged();
                        this.syncTile(true);
                        
                        // Show fancy sparkles
                        if (level instanceof ServerLevel serverLevel) {
                            PacketHandler.sendToAllAround(
                                    new ManaSparklePacket(this.worldPosition.getCenter(), targetPos, 20, source),
                                    serverLevel,
                                    this.worldPosition, 
                                    32.0D);
                        }
                    }
                }
            }
        }
    }
    
    @Override
    public int extractMana(@NotNull Source source, int maxExtract, boolean simulate) {
        if (this.getBlockState().getBlock() instanceof ManaFontBlock fontBlock) {
            Source fontSource = fontBlock.getSource();
            if (source.equals(fontSource) && !simulate) {
                int tap = Math.min(this.mana, maxExtract);
                this.mana -= tap;
                this.setChanged();
                this.syncTile(true);
                return tap;
            }
        }
        return 0;
    }

    @VisibleForTesting
    public void doRecharge() {
        // Recharge the font over time
        if (this.setMana(this.getMana() + this.getManaRechargedPerTick())) {
            // Sync the tile if its mana total changed
            this.setChanged();
            this.syncTile(true);
        }
    }

    @Override
    public int getNetworkRange() {
        return 5;
    }

    @Override
    public boolean canSupply(@NotNull Source source) {
        return this.getBlockState().getBlock() instanceof ManaFontBlock fontBlock && source.equals(fontBlock.getSource());
    }

    @Override
    public int getManaThroughput() {
        return this.getManaCapacity();
    }

    @Override
    public @NotNull RouteTable getRouteTable() {
        return RouteManager.getRouteTable(this.getLevel());
    }

    public static void tick(Level level, BlockPos pos, BlockState state, ManaFontTileEntity entity) {
        entity.ticksExisted++;
        if (!level.isClientSide() && state.getBlock() instanceof ManaFontBlock fontBlock && fontBlock.getDeviceTier() == DeviceTier.BASIC && entity.ticksExisted % 10 == 0) {
            // Have players in range discover this font's shrine, IFF this is an ancient font
            List<Player> players = EntityUtils.getEntitiesInRange(level, pos, null, Player.class, 5.0D);
            for (Player player : players) {
                if (!ResearchManager.isResearchComplete(player, ResearchEntries.FOUND_SHRINE) && !ResearchManager.isResearchComplete(player, ResearchEntries.FIRST_STEPS)) {
                    ResearchManager.completeResearch(player, ResearchEntries.FOUND_SHRINE);
                    player.sendSystemMessage(Component.translatable("event.primalmagick.found_shrine").withStyle(ChatFormatting.GREEN));
                }
                if (!ResearchManager.isResearchComplete(player, ResearchEntries.SIPHON_PROMPT) && InventoryUtils.isPlayerCarrying(player, new ItemStack(ItemsPM.MUNDANE_WAND.get()))) {
                    ResearchManager.completeResearch(player, ResearchEntries.SIPHON_PROMPT);
                    player.sendSystemMessage(Component.translatable("event.primalmagick.siphon_prompt").withStyle(ChatFormatting.GREEN));
                }
                StatsManager.discoverShrine(player, fontBlock.getSource(), pos);
            }
        }
        if (!level.isClientSide()) {
            if (entity.rechargeDelay <= 0) {
                entity.doRecharge();
            } else {
                entity.rechargeDelay = Math.max(0, entity.rechargeDelay - 1);
            }
        }
    }
}
