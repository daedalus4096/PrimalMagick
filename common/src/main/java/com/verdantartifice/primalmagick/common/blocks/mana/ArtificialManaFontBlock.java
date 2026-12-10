package com.verdantartifice.primalmagick.common.blocks.mana;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.misc.DeviceTier;
import com.verdantartifice.primalmagick.common.sources.Source;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import org.jetbrains.annotations.NotNull;

/**
 * Block definition for an artificial mana font.  Artificial mana fonts may be constructed by players
 * and contain sources other than the terrestrial five.
 * 
 * @author Daedalus4096
 */
public class ArtificialManaFontBlock extends ManaFontBlock {
    public static final MapCodec<ArtificialManaFontBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Source.CODEC.fieldOf("source").forGetter(b -> b.source),
            DeviceTier.CODEC.fieldOf("tier").forGetter(b -> b.tier),
            propertiesCodec()
    ).apply(instance, ArtificialManaFontBlock::new));
    
    public ArtificialManaFontBlock(Source source, DeviceTier tier, Block.Properties properties) {
        super(source, tier, properties);
    }

    @Override
    @NotNull
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }
}
