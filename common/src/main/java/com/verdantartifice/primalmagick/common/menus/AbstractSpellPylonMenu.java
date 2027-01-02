package com.verdantartifice.primalmagick.common.menus;

import com.verdantartifice.primalmagick.common.entities.spell_pylons.ISpellPylon;
import com.verdantartifice.primalmagick.common.menus.data.ContainerSynchronizerLarge;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.Sources;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.inventory.ContainerSynchronizer;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;
import java.util.UUID;

public abstract class AbstractSpellPylonMenu extends AbstractContainerMenu {
    protected final Player player;
    protected final ISpellPylon pylonEntity;
    protected final ContainerData data;

    protected AbstractSpellPylonMenu(@Nullable MenuType<?> menuType, int containerId, @NotNull Inventory inventory, @NotNull UUID entityUuid) {
        this(menuType, containerId, inventory,
                Optional.of(EntityReference.<LivingEntity>of(entityUuid))
                        .map(ref -> EntityReference.getLivingEntity(ref, inventory.player.level()) instanceof ISpellPylon pylon ? pylon : null)
                        .orElseThrow());
    }

    protected AbstractSpellPylonMenu(@Nullable MenuType<?> menuType, int containerId, @NotNull Inventory inventory, @NotNull ISpellPylon pylonEntity) {
        super(menuType, containerId);
        this.player = inventory.player;
        this.pylonEntity = pylonEntity;
        this.data = pylonEntity.getManaContainerData();

        // Slots ??-??: Pylon inventory
        for (int dx = 0; dx < this.pylonEntity.getContainerSize(); dx++) {
            this.addSlot(new Slot(this.pylonEntity, dx, 8 + (dx * 18), 122));
        }

        // Slots ??-??: Player backpack
        // Slots ??-??: Player hotbar
        this.addStandardInventorySlots(inventory, 8, 153);

        this.addDataSlots(this.data);
    }

    @Override
    @NotNull
    public ItemStack quickMoveStack(@NotNull Player player, int index) {
        // TODO Stub
        return ItemStack.EMPTY;
    }

    @Override
    public boolean stillValid(@NotNull Player player) {
        return this.pylonEntity.stillValid(player);
    }

    @Override
    public void setSynchronizer(@NotNull ContainerSynchronizer pSynchronizer) {
        // The data slot values anticipated by this menu are too large to be transferred by the vanilla synchronizer,
        // which transmits data slot values as shorts.  Assuming that this menu is on the server side, ignore the
        // given synchronizer and substitute in one which can handle larger values.
        if (this.player instanceof ServerPlayer serverPlayer) {
            super.setSynchronizer(new ContainerSynchronizerLarge(serverPlayer));
        } else {
            super.setSynchronizer(pSynchronizer);
        }
    }

    public int getCurrentMana(Source source) {
        int sourceIndex = Sources.getAllSorted().indexOf(source);
        return this.data.get(2 * sourceIndex);
    }

    public int getMaxMana(Source source) {
        int sourceIndex = Sources.getAllSorted().indexOf(source);
        return this.data.get(1 + (2 * sourceIndex));
    }
}
