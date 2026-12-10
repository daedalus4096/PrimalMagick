package com.verdantartifice.primalmagick.common.tiles.mana;

import com.verdantartifice.primalmagick.common.tiles.BlockEntityTypesPM;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Definition of an ancient mana font tile entity.  The focal point for discovering ancient
 * shrines.
 * 
 * @author Daedalus4096
 * @see com.verdantartifice.primalmagick.common.blocks.mana.AncientManaFontBlock
 */
public class AncientManaFontTileEntity extends ManaFontTileEntity {
    public AncientManaFontTileEntity(BlockPos pos, BlockState state) {
        super(BlockEntityTypesPM.ANCIENT_MANA_FONT.get(), pos, state);
    }
}
