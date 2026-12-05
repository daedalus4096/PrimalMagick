package com.verdantartifice.primalmagick.common.items.tools;

import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.mana.ManaStorageDataComponent;
import com.verdantartifice.primalmagick.common.mana.TooltipStyle;
import com.verdantartifice.primalmagick.common.misc.DeviceTier;
import com.verdantartifice.primalmagick.common.misc.ITieredDevice;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.wands.IManaContainer;
import com.verdantartifice.primalmagick.common.wands.WandGem;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.Equippable;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Optional;

public abstract class ManaOrbItem extends Item implements ITieredDevice, IManaContainer {
    private final DeviceTier tier;

    public ManaOrbItem(DeviceTier tier, Item.Properties pProperties) {
        super(pProperties
                .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.OFFHAND).setDamageOnHurt(false).build())
                .component(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.EMPTY.withStyle(TooltipStyle.MANA_ORB)));
        this.tier = tier;
    }

    @Override
    public DeviceTier getDeviceTier() {
        return this.tier;
    }

    private static @NotNull Optional<WandGem> getWandGemEquivalent(@NotNull ItemStack stack) {
        if (stack.getItem() instanceof ManaOrbItem orbItem) {
            WandGem gem = switch (orbItem.getDeviceTier()) {
                case BASIC -> WandGem.APPRENTICE;
                case ENCHANTED -> WandGem.ADEPT;
                case FORBIDDEN -> WandGem.WIZARD;
                case HEAVENLY -> WandGem.ARCHMAGE;
                case CREATIVE -> WandGem.CREATIVE;
            };
            return Optional.of(gem);
        } else {
            return Optional.empty();
        }
    }

    @Override
    @NotNull
    public ManaStorageDataComponent getManaStorage(ItemStack stack) {
        return stack.getOrDefault(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.EMPTY);
    }

    public static ItemStack attuneStorage(@NotNull ItemStack stack, @Nullable Source source) {
        if (stack.getItem() instanceof ManaOrbItem) {
            ItemStack retVal = stack.copy();
            if (source == null) {
                // If no source is given, then de-attune the orb; any stored mana is lost
                retVal.set(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.EMPTY.withStyle(TooltipStyle.MANA_ORB));
            } else if (!stack.getOrDefault(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.EMPTY).allowed().contains(source)) {
                // If attuning to a source other than the one currently used, replace the stack's mana storage component
                // with one for the given source; any stored mana of other sources is lost.
                retVal.set(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.emptyManaOrb(source,
                        getWandGemEquivalent(stack).map(WandGem::getCapacity).orElse(0)));
            }
            return retVal;
        } else {
            return ItemStack.EMPTY;
        }
    }

    @Override
    public int getMaxMana(@Nullable ItemStack stack, @Nullable Source source) {
        if (stack == null || source == null) {
            return 0;
        }
        return this.getManaStorage(stack).manaCapacity(source);
    }

    @Override
    public void setMana(@NotNull ItemStack stack, @NotNull Source source, int amount) {
        stack.update(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.EMPTY, mana -> mana.withStored(source, amount));
    }
}
