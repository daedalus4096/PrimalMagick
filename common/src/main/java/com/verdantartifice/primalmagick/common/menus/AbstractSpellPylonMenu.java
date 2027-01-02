package com.verdantartifice.primalmagick.common.menus;

import com.verdantartifice.primalmagick.common.entities.spell_pylons.ClientSideSpellPylon;
import com.verdantartifice.primalmagick.common.entities.spell_pylons.ISpellPylon;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AbstractSpellPylonMenu extends AbstractContainerMenu {
    protected AbstractSpellPylonMenu(@Nullable MenuType<?> menuType, int containerId, @NotNull Inventory inventory) {
        this(menuType, containerId, inventory, new ClientSideSpellPylon(inventory.player));
    }

    protected AbstractSpellPylonMenu(@Nullable MenuType<?> menuType, int containerId, @NotNull Inventory inventory, @NotNull ISpellPylon pylonEntity) {
        super(menuType, containerId);

        // Slots ??-??: Player backpack
        // Slots ??-??: Player hotbar
        this.addStandardInventorySlots(inventory, 8, 153);
    }

    @Override
    @NotNull
    public ItemStack quickMoveStack(@NotNull Player player, int index) {
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return true;
    }
}
