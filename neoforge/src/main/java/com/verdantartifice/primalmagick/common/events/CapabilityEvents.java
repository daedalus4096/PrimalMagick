package com.verdantartifice.primalmagick.common.events;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.capabilities.CapabilitiesNeoforge;
import com.verdantartifice.primalmagick.common.capabilities.FluidHandlerPMNeoforge;
import com.verdantartifice.primalmagick.common.capabilities.IFluidHandlerPM;
import com.verdantartifice.primalmagick.common.capabilities.IItemHandlerPM;
import com.verdantartifice.primalmagick.common.capabilities.ItemStackHandlerPMNeoforge;
import com.verdantartifice.primalmagick.common.tiles.BlockEntityTypesPM;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.transfer.ResourceHandler;
import net.neoforged.neoforge.transfer.fluid.FluidResource;
import net.neoforged.neoforge.transfer.item.ItemResource;

@EventBusSubscriber(modid = Constants.MOD_ID)
public class CapabilityEvents {
    @SubscribeEvent
    public static void onRegisterCapabilities(final RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.AUTO_CHARGER.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.CALCINATOR.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(CapabilitiesNeoforge.RESEARCH_CACHE, BlockEntityTypesPM.CALCINATOR.get(), (be, _) -> be.getUncachedTileResearchCache());
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.CARVED_BOOKSHELF.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.CONCOCTER.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(CapabilitiesNeoforge.RESEARCH_CACHE, BlockEntityTypesPM.CONCOCTER.get(), (be, _) -> be.getUncachedTileResearchCache());
        event.registerBlockEntity(CapabilitiesNeoforge.BLOCK_MANA_STORAGE, BlockEntityTypesPM.CONCOCTER.get(), (be, _) -> be.getUncachedManaStorage());
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.DESALINATOR.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Fluid.BLOCK, BlockEntityTypesPM.DESALINATOR.get(), (be, _) -> cast(be.getUncachedFluidHandler()));
        event.registerBlockEntity(CapabilitiesNeoforge.BLOCK_MANA_STORAGE, BlockEntityTypesPM.DESALINATOR.get(), (be, _) -> be.getUncachedManaStorage());
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.DISSOLUTION_CHAMBER.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(CapabilitiesNeoforge.BLOCK_MANA_STORAGE, BlockEntityTypesPM.DISSOLUTION_CHAMBER.get(), (be, _) -> be.getUncachedManaStorage());
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.ESSENCE_CASK.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.ESSENCE_FURNACE.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.ESSENCE_TRANSMUTER.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(CapabilitiesNeoforge.RESEARCH_CACHE, BlockEntityTypesPM.ESSENCE_TRANSMUTER.get(), (be, _) -> be.getUncachedTileResearchCache());
        event.registerBlockEntity(CapabilitiesNeoforge.BLOCK_MANA_STORAGE, BlockEntityTypesPM.ESSENCE_TRANSMUTER.get(), (be, _) -> be.getUncachedManaStorage());
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.HONEY_EXTRACTOR.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(CapabilitiesNeoforge.BLOCK_MANA_STORAGE, BlockEntityTypesPM.HONEY_EXTRACTOR.get(), (be, _) -> be.getUncachedManaStorage());
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.INFERNAL_FURNACE.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(CapabilitiesNeoforge.BLOCK_MANA_STORAGE, BlockEntityTypesPM.INFERNAL_FURNACE.get(), (be, _) -> be.getUncachedManaStorage());
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.MANA_BATTERY.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(CapabilitiesNeoforge.BLOCK_MANA_STORAGE, BlockEntityTypesPM.MANA_BATTERY.get(), (be, _) -> be.getUncachedManaStorage());
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.OFFERING_PEDESTAL.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.RESEARCH_TABLE.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.RITUAL_ALTAR.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.RITUAL_LECTERN.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.RUNECARVING_TABLE.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.SANGUINE_CRUCIBLE.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.SCRIBE_TABLE.get(), (be, face) -> cast(be.getRawItemHandler(face)));
        event.registerBlockEntity(Capabilities.Item.BLOCK, BlockEntityTypesPM.WAND_CHARGER.get(), (be, face) -> cast(be.getRawItemHandler(face)));
    }

    private static ResourceHandler<ItemResource> cast(final IItemHandlerPM handler) {
        if (handler instanceof ItemStackHandlerPMNeoforge nfHandler) {
            return nfHandler;
        } else {
            return null;
        }
    }

    private static ResourceHandler<FluidResource> cast(final IFluidHandlerPM handler) {
        if (handler instanceof FluidHandlerPMNeoforge nfHandler) {
            return nfHandler;
        } else {
            return null;
        }
    }
}
