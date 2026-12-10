package com.verdantartifice.primalmagick.common.blocks.mana;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.misc.DeviceTier;
import com.verdantartifice.primalmagick.common.misc.ITieredDevice;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.tiles.BlockEntityTypesPM;
import com.verdantartifice.primalmagick.common.tiles.mana.ManaFontTileEntity;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.BaseEntityBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import org.jetbrains.annotations.NotNull;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Block definition for a mana font.  Mana fonts contain a slowly replenishing supply of mana,
 * which can be drained by a wand to power it.
 * 
 * @author Daedalus4096
 */
public class ManaFontBlock extends BaseEntityBlock implements ITieredDevice {
    public static final MapCodec<ManaFontBlock> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Source.CODEC.fieldOf("source").forGetter(b -> b.source),
            DeviceTier.CODEC.fieldOf("tier").forGetter(b -> b.tier),
            propertiesCodec()
        ).apply(instance, ManaFontBlock::new));

    protected static final VoxelShape SHAPE = Block.box(2.0D, 0.0D, 2.0D, 14.0D, 16.0D, 14.0D);
    
    protected static final Map<DeviceTier, List<ManaFontBlock>> REGISTRY = new HashMap<>();

    protected Source source;
    protected DeviceTier tier;
    
    public ManaFontBlock(Source source, DeviceTier tier, Block.Properties properties) {
        super(properties);
        this.source = source;
        this.tier = tier;
        REGISTRY.computeIfAbsent(tier, (t) -> new ArrayList<>()).add(this);
    }

    @Override
    @NotNull
    protected MapCodec<? extends BaseEntityBlock> codec() {
        return CODEC;
    }

    @Override
    @NotNull
    public VoxelShape getShape(@NotNull BlockState state, @NotNull BlockGetter worldIn, @NotNull BlockPos pos, @NotNull CollisionContext context) {
        return SHAPE;
    }
    
    @Override
    @NotNull
    public RenderShape getRenderShape(@NotNull BlockState state) {
        return RenderShape.MODEL;
    }

    public Source getSource() {
        return this.source;
    }

    @Override
    public DeviceTier getDeviceTier() {
        return this.tier;
    }
    
    public String getTierDescriptor() {
        return switch (this.tier) {
            case BASIC -> "ancient";
            case ENCHANTED -> "artificial";
            default -> this.tier.getSerializedName();
        };
    }
    
    public int getManaCapacity() {
        return switch (this.tier) {
            // The "basic" tier refers to ancient mana fonts, which cannot be constructed
            case BASIC, FORBIDDEN -> 10000;
            case ENCHANTED -> 1000;
            case HEAVENLY -> 100000;
            default -> 0;
        };
    }

    @Override
    public @Nullable BlockEntity newBlockEntity(@NotNull BlockPos blockPos, @NotNull BlockState blockState) {
        return new ManaFontTileEntity(blockPos, blockState);
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(@NotNull Level level, @NotNull BlockState state, @NotNull BlockEntityType<T> type) {
        return createTickerHelper(type, BlockEntityTypesPM.MANA_FONT.get(), ManaFontTileEntity::tick);
    }

    public static Collection<ManaFontBlock> getAll() {
        return REGISTRY.entrySet().stream().flatMap(e -> e.getValue().stream()).toList();
    }
    
    public static Collection<ManaFontBlock> getAllManaFontsForTier(DeviceTier tier) {
        return Collections.unmodifiableList(REGISTRY.getOrDefault(tier, List.of()));
    }
}
