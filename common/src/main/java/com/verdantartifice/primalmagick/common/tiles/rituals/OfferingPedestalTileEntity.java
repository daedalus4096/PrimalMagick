package com.verdantartifice.primalmagick.common.tiles.rituals;

import com.google.common.collect.ImmutableSet;
import com.verdantartifice.primalmagick.common.capabilities.IItemHandlerPM;
import com.verdantartifice.primalmagick.common.tiles.BlockEntityTypesPM;
import com.verdantartifice.primalmagick.common.tiles.base.AbstractTileSidedInventoryPM;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.NonNullList;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.Optional;
import java.util.Set;

/**
 * Definition of an offering pedestal tile entity.  Holds the pedestal's inventory.
 * 
 * @author Daedalus4096
 * @see com.verdantartifice.primalmagick.common.blocks.rituals.OfferingPedestalBlock
 */
public abstract class OfferingPedestalTileEntity extends AbstractTileSidedInventoryPM {
    public static final int INPUT_INV_INDEX = 0;
    
    protected BlockPos altarPos = null;

    public OfferingPedestalTileEntity(BlockPos pos, BlockState state) {
        super(BlockEntityTypesPM.OFFERING_PEDESTAL.get(), pos, state);
    }
    
    @Override
    protected Set<Integer> getSyncedSlotIndices(int inventoryIndex) {
        // Sync the pedestal's item stack for client rendering use
        return inventoryIndex == INPUT_INV_INDEX ? ImmutableSet.of(0) : ImmutableSet.of();
    }
    
    @Nullable
    public BlockPos getAltarPos() {
        return this.altarPos;
    }
    
    public void setAltarPos(@Nullable BlockPos pos) {
        this.altarPos = pos;
        this.setChanged();
    }

    @Override
    protected void loadAdditional(@NotNull ValueInput input) {
        super.loadAdditional(input);
        input.getLong("AltarPos").ifPresentOrElse(pos -> this.altarPos = BlockPos.of(pos), () -> this.altarPos = null);
    }

    @Override
    protected void saveAdditional(@NotNull ValueOutput output) {
        super.saveAdditional(output);
        if (this.altarPos != null) {
            output.putLong("AltarPos", this.altarPos.asLong());
        }
    }

    public ItemStack getItem() {
        return this.getItem(INPUT_INV_INDEX, 0);
    }
    
    public ItemStack getSyncedStack() {
        return this.syncedInventories.get(INPUT_INV_INDEX).getFirst();
    }
    
    public void addItem(ItemStack stack) {
        this.addItem(INPUT_INV_INDEX, 0, stack);
    }

    public ItemStack removeItem() {
        return this.removeItem(this.getItem().count());
    }

    public ItemStack removeItem(int count) {
        return this.removeItem(INPUT_INV_INDEX, 0, count);
    }

    public ItemStack replaceItem(ItemStack newStack) {
        return this.replaceItem(INPUT_INV_INDEX, 0, newStack);
    }

    @Override
    protected int getInventoryCount() {
        return 1;
    }

    @Override
    protected int getInventorySize(int inventoryIndex) {
        return inventoryIndex == INPUT_INV_INDEX ? 1 : 0;
    }

    @Override
    public Optional<Integer> getInventoryIndexForFace(@NotNull Direction face) {
        return Optional.of(INPUT_INV_INDEX);
    }

    @Override
    protected NonNullList<IItemHandlerPM> createItemHandlers() {
        NonNullList<IItemHandlerPM> retVal = NonNullList.withSize(this.getInventoryCount(), Services.ITEM_HANDLERS.empty());
        
        // Create input handler
        retVal.set(INPUT_INV_INDEX, Services.ITEM_HANDLERS.builder(this.inventories.get(INPUT_INV_INDEX), this)
                .slotLimitFunction(slot -> 1)
                .build());

        return retVal;
    }

    @Override
    public Optional<IItemHandlerPM> getTargetRandomizedInventory() {
        return Optional.of(this.itemHandlers.get(INPUT_INV_INDEX));
    }
}
