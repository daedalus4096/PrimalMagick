package com.verdantartifice.primalmagick.common.components;

import com.mojang.serialization.Codec;
import com.verdantartifice.primalmagick.common.books.BookDefinition;
import com.verdantartifice.primalmagick.common.books.BookLanguage;
import com.verdantartifice.primalmagick.common.books.StaticBookDataComponent;
import com.verdantartifice.primalmagick.common.concoctions.ConcoctionType;
import com.verdantartifice.primalmagick.common.concoctions.FuseType;
import com.verdantartifice.primalmagick.common.mana.ManaStorageDataComponent;
import com.verdantartifice.primalmagick.common.registries.IRegistryItem;
import com.verdantartifice.primalmagick.common.runes.InscribedRunesDataComponent;
import com.verdantartifice.primalmagick.common.runes.Rune;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.spells.SpellPackage;
import com.verdantartifice.primalmagick.common.wands.FormFactor;
import com.verdantartifice.primalmagick.common.wands.ModularWandDataComponent;
import com.verdantartifice.primalmagick.common.wands.WandCap;
import com.verdantartifice.primalmagick.common.wands.WandCore;
import com.verdantartifice.primalmagick.common.wands.WandGem;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.network.codec.ByteBufCodecs;

import java.util.List;
import java.util.function.UnaryOperator;

/**
 * Deferred registry for mod data component types.
 * 
 * @author Daedalus4096
 */
public class DataComponentsPM {
    public static void init() {
        // Pass the service initialization through this class so it gets class loaded and fields registered
        Services.DATA_COMPONENT_TYPES_REGISTRY.init();
    }

    public static final IRegistryItem<DataComponentType<?>, DataComponentType<StaticBookDataComponent>> STATIC_BOOK = register("static_book", builder -> builder.persistent(StaticBookDataComponent.CODEC).networkSynchronized(StaticBookDataComponent.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<Holder<BookDefinition>>> BOOK_DEFINITION = register("book_definition", builder -> builder.persistent(BookDefinition.HOLDER_CODEC).networkSynchronized(BookDefinition.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<Holder<BookLanguage>>> BOOK_LANGUAGE = register("book_language", builder -> builder.persistent(BookLanguage.HOLDER_CODEC).networkSynchronized(BookLanguage.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<String>> AUTHOR_OVERRIDE = register("author_override", builder -> builder.persistent(Codec.STRING).networkSynchronized(ByteBufCodecs.STRING_UTF8));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<Integer>> BOOK_GENERATION = register("book_generation", builder -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<Integer>> TRANSLATED_COMPREHENSION = register("translated_comprehension", builder -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<ConcoctionType>> CONCOCTION_TYPE = register("concoction_type", builder -> builder.persistent(ConcoctionType.CODEC).networkSynchronized(ConcoctionType.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<Integer>> CONCOCTION_DOSES = register("concoction_doses", builder -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<FuseType>> FUSE_TYPE = register("fuse_type", builder -> builder.persistent(FuseType.CODEC).networkSynchronized(FuseType.STREAM_CODEC));
    
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<Integer>> STORED_EXPERIENCE = register("stored_experience", builder -> builder.persistent(Codec.INT).networkSynchronized(ByteBufCodecs.VAR_INT));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<Boolean>> ENABLED = register("enabled", builder -> builder.persistent(Codec.BOOL).networkSynchronized(ByteBufCodecs.BOOL));
    
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<ManaDiscountDataComponent>> MANA_DISCOUNT = register("mana_discount", builder -> builder.persistent(ManaDiscountDataComponent.CODEC).networkSynchronized(ManaDiscountDataComponent.STREAM_CODEC));

    public static final IRegistryItem<DataComponentType<?>, DataComponentType<InscribedRunesDataComponent>> INSCRIBED_RUNES = register("inscribed_runes", builder -> builder.persistent(InscribedRunesDataComponent.CODEC).networkSynchronized(InscribedRunesDataComponent.STREAM_CODEC));
    
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<SpellPackage>> SPELL_PACKAGE = register("spell_package", builder -> builder.persistent(SpellPackage.codec()).networkSynchronized(SpellPackage.streamCodec()));

    public static final IRegistryItem<DataComponentType<?>, DataComponentType<ModularWandDataComponent>> MODULAR_WAND = register("modular_wand", builder -> builder.persistent(ModularWandDataComponent.CODEC).networkSynchronized(ModularWandDataComponent.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<FormFactor>> PROVIDES_FORM_FACTOR = register("provides_form_factor", builder -> builder.persistent(FormFactor.CODEC).networkSynchronized(FormFactor.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<WandCore>> PROVIDES_WAND_CORE = register("provides_wand_core", builder -> builder.persistent(WandCore.CODEC).networkSynchronized(WandCore.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<WandCap>> PROVIDES_WAND_CAP = register("provides_wand_cap", builder -> builder.persistent(WandCap.CODEC).networkSynchronized(WandCap.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<WandGem>> PROVIDES_WAND_GEM = register("provides_wand_gem", builder -> builder.persistent(WandGem.CODEC).networkSynchronized(WandGem.STREAM_CODEC));

    public static final IRegistryItem<DataComponentType<?>, DataComponentType<ManaStorageDataComponent>> MANA_STORAGE = register("mana_storage", builder -> builder.persistent(ManaStorageDataComponent.CODEC).networkSynchronized(ManaStorageDataComponent.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<SpellContainerDataComponent>> SPELL_CONTAINER = register("spell_container", builder -> builder.persistent(SpellContainerDataComponent.codec()).networkSynchronized(SpellContainerDataComponent.streamCodec()));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<MoreInfoDataComponent>> MORE_INFO = register("more_info", builder -> builder.persistent(MoreInfoDataComponent.CODEC).networkSynchronized(MoreInfoDataComponent.STREAM_CODEC));

    public static final IRegistryItem<DataComponentType<?>, DataComponentType<BlockPos>> WAND_USE_POSITION = register("wand_use_position", builder -> builder.persistent(BlockPos.CODEC).networkSynchronized(BlockPos.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<BlockPos>> DOWSING_PRIMARY_POSITION = register("dowsing_primary_position", builder -> builder.persistent(BlockPos.CODEC).networkSynchronized(BlockPos.STREAM_CODEC));
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<BlockPos>> DOWSING_SECONDARY_POSITION = register("dowsing_secondary_position", builder -> builder.persistent(BlockPos.CODEC).networkSynchronized(BlockPos.STREAM_CODEC));

    public static final IRegistryItem<DataComponentType<?>, DataComponentType<WardDataComponent>> WARD_LEVEL = register("ward", builder -> builder.persistent(WardDataComponent.CODEC).networkSynchronized(WardDataComponent.STREAM_CODEC));
    
    public static final IRegistryItem<DataComponentType<?>, DataComponentType<Source>> SOURCE_TINT = register("source_tint", builder -> builder.persistent(Source.CODEC).networkSynchronized(Source.STREAM_CODEC));

    public static final IRegistryItem<DataComponentType<?>, DataComponentType<Float>> ANTENNA_ANGLE = register("antenna_angle", builder -> builder.persistent(Codec.FLOAT));

    private static <T> IRegistryItem<DataComponentType<?>, DataComponentType<T>> register(String name, UnaryOperator<DataComponentType.Builder<T>> operator) {
        return Services.DATA_COMPONENT_TYPES_REGISTRY.register(name, () -> operator.apply(DataComponentType.builder()).build());
    }
}
