package com.verdantartifice.primalmagick.common.tiles.mana;

import com.verdantartifice.primalmagick.common.tiles.BlockEntityTypesPM;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.block.state.BlockState;

/**
 * Definition of an artificial mana font tile entity.
 * 
 * @author Daedalus4096
 */
public class ArtificialManaFontTileEntity extends ManaFontTileEntity {
    public ArtificialManaFontTileEntity(BlockPos pos, BlockState state) {
        super(BlockEntityTypesPM.MANA_FONT.get(), pos, state);
    }
}
