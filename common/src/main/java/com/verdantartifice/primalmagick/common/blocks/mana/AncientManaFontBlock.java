package com.verdantartifice.primalmagick.common.blocks.mana;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.misc.DeviceTier;
import com.verdantartifice.primalmagick.common.sources.Source;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

/**
 * Block definition for an ancient mana font.  Ancient mana fonts are found in shrines placed into the
 * world at generation time.
 * 
 * @author Daedalus4096
 */
public class AncientManaFontBlock extends ManaFontBlock {
    public static final MapCodec<AncientManaFontBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Source.CODEC.fieldOf("source").forGetter(b -> b.source),
            propertiesCodec()
    ).apply(instance, AncientManaFontBlock::new));
    
    public AncientManaFontBlock(Source source, Block.Properties properties) {
        super(source, DeviceTier.BASIC, properties);
    }
    
    @Override
    @NotNull
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }
}
