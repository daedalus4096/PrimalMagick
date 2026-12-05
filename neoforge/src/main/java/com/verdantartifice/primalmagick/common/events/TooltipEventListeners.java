package com.verdantartifice.primalmagick.common.events;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.tooltip.TooltipAppender;
import net.neoforged.neoforge.common.tooltip.TooltipLocation;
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
        event.registerAppender(TooltipLocation.POST_CUSTOM, TooltipAppender.createComponentAppender(DataComponentsPM.MANA_STORAGE.get()));
        event.registerAppender(TooltipLocation.POST_CUSTOM, TooltipAppender.createComponentAppender(DataComponentsPM.SPELL_CONTAINER.get()));
        event.registerAppender(TooltipLocation.POST_CUSTOM, TooltipAppender.createComponentAppender(DataComponentsPM.MORE_INFO.get()));
    }
}
