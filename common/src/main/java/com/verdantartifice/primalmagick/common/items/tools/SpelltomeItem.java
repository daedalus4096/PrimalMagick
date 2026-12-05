package com.verdantartifice.primalmagick.common.items.tools;

import com.verdantartifice.primalmagick.client.util.ClientUtils;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.components.SpellContainerDataComponent;
import com.verdantartifice.primalmagick.common.misc.DeviceTier;
import com.verdantartifice.primalmagick.common.misc.ITieredDevice;
import com.verdantartifice.primalmagick.common.sounds.SoundsPM;
import com.verdantartifice.primalmagick.common.spells.SpellManager;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.item.equipment.Equippable;
import org.jetbrains.annotations.NotNull;

import java.util.function.Consumer;

public abstract class SpelltomeItem extends Item implements ITieredDevice {
    private final DeviceTier tier;

    public SpelltomeItem(DeviceTier tier, Item.Properties pProperties) {
        super(pProperties
                .component(DataComponents.EQUIPPABLE, Equippable.builder(EquipmentSlot.OFFHAND).setDamageOnHurt(false).setEquipSound(SoundsPM.PAGE.getHolder()).build())
                .component(DataComponentsPM.SPELL_CONTAINER.get(), SpellContainerDataComponent.emptyContainer(getSpellCapacity(tier))));
        this.tier = tier;
    }

    @Override
    public DeviceTier getDeviceTier() {
        return this.tier;
    }

    protected static int getSpellCapacity(DeviceTier tier) {
        return tier == null ? 0 : switch (tier) {
            case BASIC -> 1;
            case ENCHANTED -> 2;
            case FORBIDDEN -> 3;
            case HEAVENLY, CREATIVE -> 4;
        };
    }

    @Override
    public void appendHoverText(@NotNull ItemStack pStack, @NotNull TooltipContext pContext, @NotNull TooltipDisplay pTooltipDisplay, @NotNull Consumer<Component> pTooltipComponents, @NotNull TooltipFlag pTooltipFlag) {
        Player player = Services.PLATFORM.isClientDist() ? ClientUtils.getCurrentPlayer() : null;
        boolean showDetails = Services.PLATFORM.isClientDist() && ClientUtils.hasShiftDown();
        if (showDetails) {
            // Add inscribed spell listing
            SpellManager.appendSpellListingText(player, pStack, pContext, pTooltipComponents);
        } else {
            // Add active spell
            SpellManager.appendActiveSpellText(pStack, pTooltipComponents);

            // Add more info tooltip
            pTooltipComponents.accept(Component.translatable("tooltip.primalmagick.more_info").withStyle(ChatFormatting.ITALIC, ChatFormatting.GRAY));
        }
    }
}
