package com.verdantartifice.primalmagick.common.menus;

import com.verdantartifice.primalmagick.common.blocks.BlocksPM;
import com.verdantartifice.primalmagick.common.capabilities.IItemHandlerPM;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.crafting.WandInscriptionRecipe;
import com.verdantartifice.primalmagick.common.items.wands.SpellScrollItem;
import com.verdantartifice.primalmagick.common.menus.slots.FilteredSlotProperties;
import com.verdantartifice.primalmagick.common.menus.slots.IWandSlot;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import net.minecraft.resources.Identifier;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.Container;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.ResultContainer;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.inventory.TransientCraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

import java.util.List;

/**
 * Server data container for the wand inscription table GUI.
 * 
 * @author Daedalus4096
 */
public class WandInscriptionTableMenu extends AbstractContainerMenu {
    protected static final Component CASTER_SLOT_TOOLTIP = Component.translatable("tooltip.primalmagick.wand_inscription_table.slot.caster");
    protected static final Component SCROLL_SLOT_TOOLTIP = Component.translatable("tooltip.primalmagick.wand_inscription_table.slot.scroll");
    protected static final Identifier TOME_BACKGROUND = ResourceUtils.loc("container/slot/empty_book_slot");

    protected final ContainerLevelAccess worldPosCallable;
    protected final InscriptionComponentInventory componentInv = new InscriptionComponentInventory();
    protected final ResultContainer resultInv = new ResultContainer();
    protected final Player player;
    protected final Slot wandSlot;
    protected final Slot scrollSlot;
    
    public WandInscriptionTableMenu(int windowId, Inventory inv) {
        this(windowId, inv, ContainerLevelAccess.NULL);
    }

    public WandInscriptionTableMenu(int windowId, Inventory inv, ContainerLevelAccess callable) {
        super(MenuTypesPM.WAND_INSCRIPTION_TABLE.get(), windowId);
        this.worldPosCallable = callable;
        this.player = inv.player;
        
        IItemHandlerPM componentInvWrapper = Services.ITEM_HANDLERS.wrap(this.componentInv, null);
        
        // Slot 0: Result
        this.addSlot(new ResultSlot(this.player, this.componentInv, this.resultInv, 0, 124, 35));
        
        // Slot 1: Input wand
        this.wandSlot = this.addSlot(Services.MENU.makeFilteredSlot(componentInvWrapper, 0, 30, 35,
                new FilteredSlotProperties().filter(stack -> stack.has(DataComponentsPM.SPELL_CONTAINER.get())).tooltip(CASTER_SLOT_TOOLTIP)
                        .background(IWandSlot.TEXTURE).background(TOME_BACKGROUND)));
        
        // Slot 2: Input scroll
        this.scrollSlot = this.addSlot(Services.MENU.makeFilteredSlot(componentInvWrapper, 1, 66, 35, new FilteredSlotProperties().typeOf(SpellScrollItem.class).tooltip(SCROLL_SLOT_TOOLTIP)));
        
        // Slots 3-29: Player backpack
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 9; j++) {
                this.addSlot(new Slot(inv, j + (i * 9) + 9, 8 + (j * 18), 84 + (i * 18)));
            }
        }
        
        // Slots 30-38: Player hotbar
        for (int i = 0; i < 9; i++) {
            this.addSlot(new Slot(inv, i, 8 + (i * 18), 142));
        }
    }

    @Override
    public boolean stillValid(@NotNull Player playerIn) {
        return stillValid(this.worldPosCallable, playerIn, BlocksPM.WAND_INSCRIPTION_TABLE.get());
    }

    @Override
    public void removed(@NotNull Player playerIn) {
        // Return components to the player's inventory when the GUI is closed
        super.removed(playerIn);
        this.clearContainer(playerIn, this.componentInv);
    }
    
    @Override
    @NotNull
    public ItemStack quickMoveStack(@NotNull Player playerIn, int index) {
        ItemStack stack = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot.hasItem()) {
            ItemStack slotStack = slot.getItem();
            stack = slotStack.copy();
            if (index == 0) {
                // If transferring the output item, move it into the player's backpack or hotbar
                if (!this.moveItemStackTo(slotStack, 3, 39, true)) {
                    return ItemStack.EMPTY;
                }
                slot.onQuickCraft(slotStack, stack);
            } else if (index >= 3 && index < 30) {
                // If transferring from the backpack, move wands and blank scrolls to the appropriate slots, and everything else to the hotbar
                if (this.wandSlot.mayPlace(slotStack)) {
                    if (!this.moveItemStackTo(slotStack, 1, 2, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (this.scrollSlot.mayPlace(slotStack)) {
                    if (!this.moveItemStackTo(slotStack, 2, 3, false)) {
                        return ItemStack.EMPTY;
                    }
                } else {
                    if (!this.moveItemStackTo(slotStack, 30, 39, false)) {
                        return ItemStack.EMPTY;
                    }
                }
            } else if (index >= 30 && index < 39) {
                // If transferring from the hotbar, move wands and blank scrolls to the appropriate slots, and everything else to the backpack
                if (this.wandSlot.mayPlace(slotStack)) {
                    if (!this.moveItemStackTo(slotStack, 1, 2, false)) {
                        return ItemStack.EMPTY;
                    }
                } else if (this.scrollSlot.mayPlace(slotStack)) {
                    if (!this.moveItemStackTo(slotStack, 2, 3, false)) {
                        return ItemStack.EMPTY;
                    }
                } else {
                    if (!this.moveItemStackTo(slotStack, 3, 30, false)) {
                        return ItemStack.EMPTY;
                    }
                }
            } else if (!this.moveItemStackTo(slotStack, 3, 39, false)) {
                // Move all other transfers to the backpack or hotbar
                return ItemStack.EMPTY;
            }
            
            if (slotStack.isEmpty()) {
                slot.set(ItemStack.EMPTY);
            } else {
                slot.setChanged();
            }
            
            if (slotStack.getCount() == stack.getCount()) {
                return ItemStack.EMPTY;
            }
            
            slot.onTake(playerIn, slotStack);
        }
        return stack;
    }
    
    @Override
    public boolean canTakeItemForPickAll(@NotNull ItemStack stack, @NotNull Slot slotIn) {
        return slotIn.container != this.resultInv && super.canTakeItemForPickAll(stack, slotIn);
    }
    
    @Override
    public void slotsChanged(@NotNull Container inventoryIn) {
        super.slotsChanged(inventoryIn);
        this.worldPosCallable.execute((world, blockPos) -> this.slotChangedCraftingGrid(world));
    }
    
    protected void slotChangedCraftingGrid(Level world) {
        if (!world.isClientSide() && this.player instanceof ServerPlayer spe) {
            ItemStack stack = ItemStack.EMPTY;

            @SuppressWarnings("unchecked")
            List<RecipeHolder<WandInscriptionRecipe>> relevantRecipes = spe.level().recipeAccess().getRecipes().stream()
                    .filter(holder -> holder.value() instanceof WandInscriptionRecipe)
                    .map(holder -> (RecipeHolder<WandInscriptionRecipe>)holder)
                    .toList();
            for (RecipeHolder<WandInscriptionRecipe> holder : relevantRecipes) {
                // If the inputs are valid for inscribing a spell onto a wand or staff, show the output
                if (holder.value().matches(this.componentInv.asCraftInput(), world)) {
                    stack = holder.value().assemble(this.componentInv.asCraftInput());
                    break;
                }
            }

            // Send a packet to the client to update its GUI with the shown output
            this.resultInv.setItem(0, stack);
            spe.connection.send(new ClientboundContainerSetSlotPacket(this.containerId, this.incrementStateId(), 0, stack));
        }
    }

    protected class InscriptionComponentInventory extends TransientCraftingContainer {
        public InscriptionComponentInventory() {
            super(WandInscriptionTableMenu.this, 2, 1);
        }
        
        @Override
        public int getMaxStackSize() {
            return 1;
        }
    }
}
