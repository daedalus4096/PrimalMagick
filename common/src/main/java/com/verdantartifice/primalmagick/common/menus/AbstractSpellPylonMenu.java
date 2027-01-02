package com.verdantartifice.primalmagick.common.menus;

import com.verdantartifice.primalmagick.common.entities.spell_pylons.ISpellPylon;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

public abstract class AbstractSpellPylonMenu extends AbstractContainerMenu {
    protected final ISpellPylon pylonEntity;

    protected AbstractSpellPylonMenu(@Nullable MenuType<?> menuType, int containerId, @NotNull Inventory inventory, @NotNull UUID entityUuid) {
        this(menuType, containerId, inventory,
                Optional.of(EntityReference.<LivingEntity>of(entityUuid))
                        .map(ref -> EntityReference.getLivingEntity(ref, inventory.player.level()) instanceof ISpellPylon pylon ? pylon : null)
                        .orElseThrow());
    }

    protected AbstractSpellPylonMenu(@Nullable MenuType<?> menuType, int containerId, @NotNull Inventory inventory, @NotNull ISpellPylon pylonEntity) {
        super(menuType, containerId);
        this.pylonEntity = pylonEntity;

        // Slots ??-??: Pylon inventory
        for (int dx = 0; dx < this.pylonEntity.getContainerSize(); dx++) {
            this.addSlot(new Slot(this.pylonEntity, dx, 8 + (dx * 18), 122));
        }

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
