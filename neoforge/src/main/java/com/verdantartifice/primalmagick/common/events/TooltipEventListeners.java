package com.verdantartifice.primalmagick.common.events;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import net.minecraft.core.component.DataComponents;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.tooltip.TooltipAppender;
import net.neoforged.neoforge.event.RegisterTooltipAppendersEvent;

/**
 * Neoforge listeners for tooltip related events.
 *
 * @author Daedalus4096
 */
@EventBusSubscriber(modid = Constants.MOD_ID)
public class TooltipEventListeners {
    @SubscribeEvent
    public static void onRegisterTooltipAppenders(RegisterTooltipAppendersEvent event) {
        // FIXME Abstract this event listener into common code
        event.registerComponentAppenderBeforeAll(DataComponentsPM.MANA_STORAGE.get(), TooltipAppender.createComponentAppender(DataComponentsPM.MANA_STORAGE.get()));
        event.registerComponentAppenderBeforeAll(DataComponentsPM.SPELL_CONTAINER.get(), TooltipAppender.createComponentAppender(DataComponentsPM.SPELL_CONTAINER.get()));
        event.registerComponentAppenderBeforeAll(DataComponentsPM.MORE_INFO.get(), TooltipAppender.createComponentAppender(DataComponentsPM.MORE_INFO.get()));
        event.registerComponentAppenderBeforeAll(DataComponentsPM.STATIC_BOOK.get(), TooltipAppender.createComponentAppender(DataComponentsPM.STATIC_BOOK.get()));
        event.registerComponentAppenderAfter(DataComponentsPM.STYLED_ITEM_LORE.get(), DataComponents.LORE, TooltipAppender.createComponentAppender(DataComponentsPM.STYLED_ITEM_LORE.get()));
        event.registerComponentAppenderAfter(DataComponentsPM.INSCRIBED_RUNES.get(), DataComponents.ENCHANTMENTS, TooltipAppender.createComponentAppender(DataComponentsPM.INSCRIBED_RUNES.get()));
        event.registerComponentAppenderAfter(DataComponentsPM.MANA_DISCOUNT.get(), DataComponentsPM.INSCRIBED_RUNES.get(), TooltipAppender.createComponentAppender(DataComponentsPM.MANA_DISCOUNT.get()));
        event.registerComponentAppenderAfter(DataComponentsPM.MODULAR_WAND.get(), DataComponentsPM.MANA_DISCOUNT.get(), TooltipAppender.createComponentAppender(DataComponentsPM.MODULAR_WAND.get()));
        event.registerComponentAppenderAfter(DataComponentsPM.WARD_LEVEL.get(), DataComponentsPM.MODULAR_WAND.get(), TooltipAppender.createComponentAppender(DataComponentsPM.WARD_LEVEL.get()));
        event.registerComponentAppenderAfter(DataComponentsPM.WHITEBOARD.get(), DataComponents.PAINTING_VARIANT, TooltipAppender.createComponentAppender(DataComponentsPM.WHITEBOARD.get()));
    }
}
