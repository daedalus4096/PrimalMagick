package com.verdantartifice.primalmagick.common.items;

import com.verdantartifice.primalmagick.common.armortrim.TrimMaterialsPM;
import com.verdantartifice.primalmagick.common.armortrim.TrimPatternsPM;
import com.verdantartifice.primalmagick.common.blocks.BlocksPM;
import com.verdantartifice.primalmagick.common.books.BookType;
import com.verdantartifice.primalmagick.common.components.ConsumablesPM;
import com.verdantartifice.primalmagick.common.components.DataComponentsPM;
import com.verdantartifice.primalmagick.common.components.KnowledgeGainDataComponent;
import com.verdantartifice.primalmagick.common.components.ManaDiscountDataComponent;
import com.verdantartifice.primalmagick.common.components.MoreInfoDataComponent;
import com.verdantartifice.primalmagick.common.components.ResearchDiscoveryDataComponent;
import com.verdantartifice.primalmagick.common.components.StyledItemLore;
import com.verdantartifice.primalmagick.common.components.WhiteboardDataComponent;
import com.verdantartifice.primalmagick.common.creative.CreativeModeTabsPM;
import com.verdantartifice.primalmagick.common.entities.EntityTypesPM;
import com.verdantartifice.primalmagick.common.entities.pixies.PixieRank;
import com.verdantartifice.primalmagick.common.entities.spell_pylons.EnchantedSpellPylonEntity;
import com.verdantartifice.primalmagick.common.entities.spell_pylons.ForbiddenSpellPylonEntity;
import com.verdantartifice.primalmagick.common.entities.spell_pylons.HeavenlySpellPylonEntity;
import com.verdantartifice.primalmagick.common.items.armor.ArmorMaterialsPM;
import com.verdantartifice.primalmagick.common.items.armor.WardingModuleItem;
import com.verdantartifice.primalmagick.common.items.books.LootGeneratorItem;
import com.verdantartifice.primalmagick.common.items.books.StaticBookItem;
import com.verdantartifice.primalmagick.common.items.concoctions.AlchemicalBombItem;
import com.verdantartifice.primalmagick.common.items.concoctions.BombCasingItem;
import com.verdantartifice.primalmagick.common.items.concoctions.ConcoctionItem;
import com.verdantartifice.primalmagick.common.items.concoctions.SkyglassFlaskItem;
import com.verdantartifice.primalmagick.common.items.entities.FlyingCarpetItem;
import com.verdantartifice.primalmagick.common.items.entities.ManaArrowItem;
import com.verdantartifice.primalmagick.common.items.entities.PixieHouseItem;
import com.verdantartifice.primalmagick.common.items.entities.SpellPylonItem;
import com.verdantartifice.primalmagick.common.items.essence.EssenceItem;
import com.verdantartifice.primalmagick.common.items.essence.EssenceType;
import com.verdantartifice.primalmagick.common.items.food.AmbrosiaItem;
import com.verdantartifice.primalmagick.common.items.food.FoodsPM;
import com.verdantartifice.primalmagick.common.items.food.ManafruitItem;
import com.verdantartifice.primalmagick.common.items.minerals.EnergizedGemItem;
import com.verdantartifice.primalmagick.common.items.misc.ArcanometerItem;
import com.verdantartifice.primalmagick.common.items.misc.AttunementShacklesItem;
import com.verdantartifice.primalmagick.common.items.misc.BurnableBlockItem;
import com.verdantartifice.primalmagick.common.items.misc.DowsingRodItem;
import com.verdantartifice.primalmagick.common.items.misc.DrainedPixieItem;
import com.verdantartifice.primalmagick.common.items.misc.DreamVisionTalismanItem;
import com.verdantartifice.primalmagick.common.items.misc.EnchantedInkAndQuillItem;
import com.verdantartifice.primalmagick.common.items.misc.GrimoireItem;
import com.verdantartifice.primalmagick.common.items.misc.HummingArtifactItem;
import com.verdantartifice.primalmagick.common.items.misc.IgnyxItem;
import com.verdantartifice.primalmagick.common.items.misc.ManaFontBlockItem;
import com.verdantartifice.primalmagick.common.items.misc.ManaInjectorBlockItem;
import com.verdantartifice.primalmagick.common.items.misc.ManaRelayBlockItem;
import com.verdantartifice.primalmagick.common.items.misc.PixieItem;
import com.verdantartifice.primalmagick.common.items.misc.RecallStoneItem;
import com.verdantartifice.primalmagick.common.items.misc.RuneItem;
import com.verdantartifice.primalmagick.common.items.misc.SanguineCoreItem;
import com.verdantartifice.primalmagick.common.items.misc.SeascribePenItem;
import com.verdantartifice.primalmagick.common.items.misc.SpellcraftingAltarBlockItem;
import com.verdantartifice.primalmagick.common.items.misc.TickStickItem;
import com.verdantartifice.primalmagick.common.items.misc.WhiteboardItem;
import com.verdantartifice.primalmagick.common.items.tools.AbstractTieredBowItem;
import com.verdantartifice.primalmagick.common.items.tools.ForbiddenBowItem;
import com.verdantartifice.primalmagick.common.items.tools.ForbiddenSwordItem;
import com.verdantartifice.primalmagick.common.items.tools.ForbiddenTridentItem;
import com.verdantartifice.primalmagick.common.items.tools.HallowsteelShieldItem;
import com.verdantartifice.primalmagick.common.items.tools.HallowsteelTridentItem;
import com.verdantartifice.primalmagick.common.items.tools.HexiumShieldItem;
import com.verdantartifice.primalmagick.common.items.tools.HexiumTridentItem;
import com.verdantartifice.primalmagick.common.items.tools.ManaOrbItem;
import com.verdantartifice.primalmagick.common.items.tools.PrimalAxeItem;
import com.verdantartifice.primalmagick.common.items.tools.PrimalFishingRodItem;
import com.verdantartifice.primalmagick.common.items.tools.PrimalHoeItem;
import com.verdantartifice.primalmagick.common.items.tools.PrimalPickaxeItem;
import com.verdantartifice.primalmagick.common.items.tools.PrimalShovelItem;
import com.verdantartifice.primalmagick.common.items.tools.PrimaliteShieldItem;
import com.verdantartifice.primalmagick.common.items.tools.PrimaliteTridentItem;
import com.verdantartifice.primalmagick.common.items.tools.SacredShieldItem;
import com.verdantartifice.primalmagick.common.items.tools.SpelltomeItem;
import com.verdantartifice.primalmagick.common.items.tools.TieredFishingRodItem;
import com.verdantartifice.primalmagick.common.items.tools.ToolMaterialsPM;
import com.verdantartifice.primalmagick.common.items.wands.ModularStaffItem;
import com.verdantartifice.primalmagick.common.items.wands.ModularWandItem;
import com.verdantartifice.primalmagick.common.items.wands.MundaneWandItem;
import com.verdantartifice.primalmagick.common.items.wands.SpellScrollItem;
import com.verdantartifice.primalmagick.common.items.wands.StaffCoreItem;
import com.verdantartifice.primalmagick.common.items.wands.WandCapItem;
import com.verdantartifice.primalmagick.common.items.wands.WandCoreItem;
import com.verdantartifice.primalmagick.common.items.wands.WandGemItem;
import com.verdantartifice.primalmagick.common.loot.LootTablesPM;
import com.verdantartifice.primalmagick.common.mana.ManaStorageDataComponent;
import com.verdantartifice.primalmagick.common.misc.DeviceTier;
import com.verdantartifice.primalmagick.common.registries.IRegistryItem;
import com.verdantartifice.primalmagick.common.research.KnowledgeType;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.runes.Rune;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.wands.WandCap;
import com.verdantartifice.primalmagick.common.wands.WandCore;
import com.verdantartifice.primalmagick.common.wands.WandGem;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.ChatFormatting;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.DoubleHighBlockItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.HoneycombItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SmithingTemplateItem;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.equipment.ArmorType;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BannerPatternLayers;

import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;

/**
 * Common repository for block registry objects.
 *
 * @author Daedalus4096
 */
public class ItemsPM {
    public static void init() {
        // Pass the service initialization through this class so it gets class loaded and fields registered
        Services.ITEMS_REGISTRY.init();
    }

    protected static <I extends Item> IRegistryItem<Item, I> registerSupplier(String name, Function<Item.Properties, ? extends I> itemFactory, Supplier<Item.Properties> propertiesSupplier) {
        IRegistryItem<Item, I> obj = registerWithoutTab(name, itemFactory, propertiesSupplier);
        CreativeModeTabsPM.registerSupplier(obj);
        return obj;
    }

    protected static <I extends Item> IRegistryItem<Item, I> registerSupplier(String name, Function<Item.Properties, ? extends I> itemFactory) {
        IRegistryItem<Item, I> obj = registerWithoutTab(name, itemFactory);
        CreativeModeTabsPM.registerSupplier(obj);
        return obj;
    }

    protected static IRegistryItem<Item, BlockItem> registerSimpleBlockItemSupplier(String name, Supplier<? extends Block> blockSupplier) {
        IRegistryItem<Item, BlockItem> obj = registerSimpleBlockItemWithoutTab(name, blockSupplier);
        CreativeModeTabsPM.registerSupplier(obj);
        return obj;
    }

    protected static IRegistryItem<Item, BlockItem> registerSimpleBlockItemSupplier(String name, Supplier<? extends Block> blockSupplier, Supplier<Item.Properties> propertiesSupplier) {
        IRegistryItem<Item, BlockItem> obj = registerSimpleBlockItemWithoutTab(name, blockSupplier, propertiesSupplier);
        CreativeModeTabsPM.registerSupplier(obj);
        return obj;
    }

    protected static <T extends BlockItem> IRegistryItem<Item, T> registerBlockItemSupplier(String name, Function<Item.Properties, ? extends T> itemFactory) {
        return registerBlockItemSupplier(name, itemFactory, Item.Properties::new);
    }

    protected static <T extends BlockItem> IRegistryItem<Item, T> registerBlockItemSupplier(String name, Function<Item.Properties, ? extends T> itemFactory, Supplier<Item.Properties> propertiesSupplier) {
        IRegistryItem<Item, T> obj = registerBlockItemSupplierWithoutTab(name, itemFactory, propertiesSupplier);
        CreativeModeTabsPM.registerSupplier(obj);
        return obj;
    }

    protected static IRegistryItem<Item, Item> registerSimpleItemSupplier(String name, Supplier<Item.Properties> propertiesSupplier) {
        IRegistryItem<Item, Item> obj = registerSimpleItemWithoutTab(name, propertiesSupplier);
        CreativeModeTabsPM.registerSupplier(obj);
        return obj;
    }

    protected static IRegistryItem<Item, Item> registerSimpleItemSupplier(String name) {
        IRegistryItem<Item, Item> obj = registerSimpleItemWithoutTab(name);
        CreativeModeTabsPM.registerSupplier(obj);
        return obj;
    }

    protected static <I extends Item> IRegistryItem<Item, I> registerDefaultInstance(String name, Function<Item.Properties, I> itemFactory, Supplier<Item.Properties> propertiesSupplier) {
        IRegistryItem<Item, I> obj = registerWithoutTab(name, itemFactory, propertiesSupplier);
        CreativeModeTabsPM.registerDefaultInstance(obj);
        return obj;
    }

    protected static <I extends Item> IRegistryItem<Item, I> registerCustom(String name, CreativeModeTabsPM.CustomTabRegistrar registrar, Function<Item.Properties, I> itemFactory, Supplier<Item.Properties> propertiesSupplier) {
        IRegistryItem<Item, I> obj = registerWithoutTab(name, itemFactory, propertiesSupplier);
        CreativeModeTabsPM.registerCustom(obj, registrar);
        return obj;
    }

    protected static IRegistryItem<Item, BlockItem> registerSimpleBlockItemWithoutTab(String name, Supplier<? extends Block> blockSupplier) {
        return Services.ITEMS_REGISTRY.registerSimpleBlockItem(name, blockSupplier);
    }

    protected static IRegistryItem<Item, BlockItem> registerSimpleBlockItemWithoutTab(String name, Supplier<? extends Block> blockSupplier, Supplier<Item.Properties> propertiesSupplier) {
        return Services.ITEMS_REGISTRY.registerSimpleBlockItem(name, blockSupplier, propertiesSupplier);
    }

    protected static <T extends BlockItem> IRegistryItem<Item, T> registerBlockItemSupplierWithoutTab(String name, Function<Item.Properties, ? extends T> itemFactory, Supplier<Item.Properties> propertiesSupplier) {
        return Services.ITEMS_REGISTRY.registerItem(name, itemFactory, () -> propertiesSupplier.get().useBlockDescriptionPrefix());
    }

    protected static <I extends Item> IRegistryItem<Item, I> registerWithoutTab(String name, Function<Item.Properties, ? extends I> itemFactory, Supplier<Item.Properties> propertiesSupplier) {
        return Services.ITEMS_REGISTRY.registerItem(name, itemFactory, propertiesSupplier);
    }

    protected static <I extends Item> IRegistryItem<Item, I> registerWithoutTab(String name, Function<Item.Properties, ? extends I> itemFactory) {
        return Services.ITEMS_REGISTRY.registerItem(name, itemFactory);
    }

    protected static IRegistryItem<Item, Item> registerSimpleItemWithoutTab(String name, Supplier<Item.Properties> propertiesSupplier) {
        return Services.ITEMS_REGISTRY.registerSimpleItem(name, propertiesSupplier);
    }

    protected static IRegistryItem<Item, Item> registerSimpleItemWithoutTab(String name) {
        return Services.ITEMS_REGISTRY.registerSimpleItem(name);
    }

    // Register grimoire items
    public static final IRegistryItem<Item, GrimoireItem> GRIMOIRE = registerSupplier("grimoire", props -> new GrimoireItem(false, props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, GrimoireItem> CREATIVE_GRIMOIRE = registerSupplier("grimoire_creative", props -> new GrimoireItem(true, props), () -> new Item.Properties().stacksTo(1).rarity(Rarity.EPIC));

    // Register raw marble block items
    public static final IRegistryItem<Item, BlockItem> MARBLE = registerSimpleBlockItemSupplier("marble", BlocksPM.MARBLE);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SLAB = registerSimpleBlockItemSupplier("marble_slab", BlocksPM.MARBLE_SLAB);
    public static final IRegistryItem<Item, BlockItem> MARBLE_STAIRS = registerSimpleBlockItemSupplier("marble_stairs", BlocksPM.MARBLE_STAIRS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_WALL = registerSimpleBlockItemSupplier("marble_wall", BlocksPM.MARBLE_WALL);
    public static final IRegistryItem<Item, BlockItem> MARBLE_BRICKS = registerSimpleBlockItemSupplier("marble_bricks", BlocksPM.MARBLE_BRICKS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_BRICK_SLAB = registerSimpleBlockItemSupplier("marble_brick_slab", BlocksPM.MARBLE_BRICK_SLAB);
    public static final IRegistryItem<Item, BlockItem> MARBLE_BRICK_STAIRS = registerSimpleBlockItemSupplier("marble_brick_stairs", BlocksPM.MARBLE_BRICK_STAIRS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_BRICK_WALL = registerSimpleBlockItemSupplier("marble_brick_wall", BlocksPM.MARBLE_BRICK_WALL);
    public static final IRegistryItem<Item, BlockItem> MARBLE_PILLAR = registerSimpleBlockItemSupplier("marble_pillar", BlocksPM.MARBLE_PILLAR);
    public static final IRegistryItem<Item, BlockItem> MARBLE_CHISELED = registerSimpleBlockItemSupplier("marble_chiseled", BlocksPM.MARBLE_CHISELED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_RUNED = registerSimpleBlockItemSupplier("marble_runed", BlocksPM.MARBLE_RUNED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_TILES = registerSimpleBlockItemSupplier("marble_tiles", BlocksPM.MARBLE_TILES);
    public static final IRegistryItem<Item, BlockItem> MARBLE_BOOKSHELF = registerSimpleBlockItemSupplier("marble_bookshelf", BlocksPM.MARBLE_BOOKSHELF);

    // Register enchanted marble block items
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED = registerSimpleBlockItemSupplier("marble_enchanted", BlocksPM.MARBLE_ENCHANTED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_SLAB = registerSimpleBlockItemSupplier("marble_enchanted_slab", BlocksPM.MARBLE_ENCHANTED_SLAB);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_STAIRS = registerSimpleBlockItemSupplier("marble_enchanted_stairs", BlocksPM.MARBLE_ENCHANTED_STAIRS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_WALL = registerSimpleBlockItemSupplier("marble_enchanted_wall", BlocksPM.MARBLE_ENCHANTED_WALL);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_BRICKS = registerSimpleBlockItemSupplier("marble_enchanted_bricks", BlocksPM.MARBLE_ENCHANTED_BRICKS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_BRICK_SLAB = registerSimpleBlockItemSupplier("marble_enchanted_brick_slab", BlocksPM.MARBLE_ENCHANTED_BRICK_SLAB);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_BRICK_STAIRS = registerSimpleBlockItemSupplier("marble_enchanted_brick_stairs", BlocksPM.MARBLE_ENCHANTED_BRICK_STAIRS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_BRICK_WALL = registerSimpleBlockItemSupplier("marble_enchanted_brick_wall", BlocksPM.MARBLE_ENCHANTED_BRICK_WALL);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_PILLAR = registerSimpleBlockItemSupplier("marble_enchanted_pillar", BlocksPM.MARBLE_ENCHANTED_PILLAR);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_CHISELED = registerSimpleBlockItemSupplier("marble_enchanted_chiseled", BlocksPM.MARBLE_ENCHANTED_CHISELED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_RUNED = registerSimpleBlockItemSupplier("marble_enchanted_runed", BlocksPM.MARBLE_ENCHANTED_RUNED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_ENCHANTED_BOOKSHELF = registerSimpleBlockItemSupplier("marble_enchanted_bookshelf", BlocksPM.MARBLE_ENCHANTED_BOOKSHELF);

    // Register smoked marble block items
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED = registerSimpleBlockItemSupplier("marble_smoked", BlocksPM.MARBLE_SMOKED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_SLAB = registerSimpleBlockItemSupplier("marble_smoked_slab", BlocksPM.MARBLE_SMOKED_SLAB);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_STAIRS = registerSimpleBlockItemSupplier("marble_smoked_stairs", BlocksPM.MARBLE_SMOKED_STAIRS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_WALL = registerSimpleBlockItemSupplier("marble_smoked_wall", BlocksPM.MARBLE_SMOKED_WALL);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_BRICKS = registerSimpleBlockItemSupplier("marble_smoked_bricks", BlocksPM.MARBLE_SMOKED_BRICKS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_BRICK_SLAB = registerSimpleBlockItemSupplier("marble_smoked_brick_slab", BlocksPM.MARBLE_SMOKED_BRICK_SLAB);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_BRICK_STAIRS = registerSimpleBlockItemSupplier("marble_smoked_brick_stairs", BlocksPM.MARBLE_SMOKED_BRICK_STAIRS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_BRICK_WALL = registerSimpleBlockItemSupplier("marble_smoked_brick_wall", BlocksPM.MARBLE_SMOKED_BRICK_WALL);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_PILLAR = registerSimpleBlockItemSupplier("marble_smoked_pillar", BlocksPM.MARBLE_SMOKED_PILLAR);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_CHISELED = registerSimpleBlockItemSupplier("marble_smoked_chiseled", BlocksPM.MARBLE_SMOKED_CHISELED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_RUNED = registerSimpleBlockItemSupplier("marble_smoked_runed", BlocksPM.MARBLE_SMOKED_RUNED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_SMOKED_BOOKSHELF = registerSimpleBlockItemSupplier("marble_smoked_bookshelf", BlocksPM.MARBLE_SMOKED_BOOKSHELF);

    // Register hallowed marble block items
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED = registerSimpleBlockItemSupplier("marble_hallowed", BlocksPM.MARBLE_HALLOWED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_SLAB = registerSimpleBlockItemSupplier("marble_hallowed_slab", BlocksPM.MARBLE_HALLOWED_SLAB);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_STAIRS = registerSimpleBlockItemSupplier("marble_hallowed_stairs", BlocksPM.MARBLE_HALLOWED_STAIRS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_WALL = registerSimpleBlockItemSupplier("marble_hallowed_wall", BlocksPM.MARBLE_HALLOWED_WALL);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_BRICKS = registerSimpleBlockItemSupplier("marble_hallowed_bricks", BlocksPM.MARBLE_HALLOWED_BRICKS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_BRICK_SLAB = registerSimpleBlockItemSupplier("marble_hallowed_brick_slab", BlocksPM.MARBLE_HALLOWED_BRICK_SLAB);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_BRICK_STAIRS = registerSimpleBlockItemSupplier("marble_hallowed_brick_stairs", BlocksPM.MARBLE_HALLOWED_BRICK_STAIRS);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_BRICK_WALL = registerSimpleBlockItemSupplier("marble_hallowed_brick_wall", BlocksPM.MARBLE_HALLOWED_BRICK_WALL);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_PILLAR = registerSimpleBlockItemSupplier("marble_hallowed_pillar", BlocksPM.MARBLE_HALLOWED_PILLAR);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_CHISELED = registerSimpleBlockItemSupplier("marble_hallowed_chiseled", BlocksPM.MARBLE_HALLOWED_CHISELED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_RUNED = registerSimpleBlockItemSupplier("marble_hallowed_runed", BlocksPM.MARBLE_HALLOWED_RUNED);
    public static final IRegistryItem<Item, BlockItem> MARBLE_HALLOWED_BOOKSHELF = registerSimpleBlockItemSupplier("marble_hallowed_bookshelf", BlocksPM.MARBLE_HALLOWED_BOOKSHELF);

    // Register sunwood block items
    public static final IRegistryItem<Item, BlockItem> SUNWOOD_LOG = registerSimpleBlockItemSupplier("sunwood_log", BlocksPM.SUNWOOD_LOG);
    public static final IRegistryItem<Item, BlockItem> STRIPPED_SUNWOOD_LOG = registerSimpleBlockItemSupplier("stripped_sunwood_log", BlocksPM.STRIPPED_SUNWOOD_LOG);
    public static final IRegistryItem<Item, BlockItem> SUNWOOD_WOOD = registerSimpleBlockItemSupplier("sunwood_wood", BlocksPM.SUNWOOD_WOOD);
    public static final IRegistryItem<Item, BlockItem> STRIPPED_SUNWOOD_WOOD = registerSimpleBlockItemSupplier("stripped_sunwood_wood", BlocksPM.STRIPPED_SUNWOOD_WOOD);
    public static final IRegistryItem<Item, BlockItem> SUNWOOD_LEAVES = registerSimpleBlockItemSupplier("sunwood_leaves", BlocksPM.SUNWOOD_LEAVES);
    public static final IRegistryItem<Item, BlockItem> SUNWOOD_SAPLING = registerSimpleBlockItemSupplier("sunwood_sapling", BlocksPM.SUNWOOD_SAPLING);
    public static final IRegistryItem<Item, BlockItem> SUNWOOD_PLANKS = registerSimpleBlockItemSupplier("sunwood_planks", BlocksPM.SUNWOOD_PLANKS);
    public static final IRegistryItem<Item, BlockItem> SUNWOOD_SLAB = registerSimpleBlockItemSupplier("sunwood_slab", BlocksPM.SUNWOOD_SLAB);
    public static final IRegistryItem<Item, BlockItem> SUNWOOD_STAIRS = registerSimpleBlockItemSupplier("sunwood_stairs", BlocksPM.SUNWOOD_STAIRS);
    public static final IRegistryItem<Item, BurnableBlockItem> SUNWOOD_PILLAR = registerBlockItemSupplier("sunwood_pillar", Services.ITEM_PROTOTYPES.burnable(BlocksPM.SUNWOOD_PILLAR, 300));

    // Register moonwood block items
    public static final IRegistryItem<Item, BlockItem> MOONWOOD_LOG = registerSimpleBlockItemSupplier("moonwood_log", BlocksPM.MOONWOOD_LOG);
    public static final IRegistryItem<Item, BlockItem> STRIPPED_MOONWOOD_LOG = registerSimpleBlockItemSupplier("stripped_moonwood_log", BlocksPM.STRIPPED_MOONWOOD_LOG);
    public static final IRegistryItem<Item, BlockItem> MOONWOOD_WOOD = registerSimpleBlockItemSupplier("moonwood_wood", BlocksPM.MOONWOOD_WOOD);
    public static final IRegistryItem<Item, BlockItem> STRIPPED_MOONWOOD_WOOD = registerSimpleBlockItemSupplier("stripped_moonwood_wood", BlocksPM.STRIPPED_MOONWOOD_WOOD);
    public static final IRegistryItem<Item, BlockItem> MOONWOOD_LEAVES = registerSimpleBlockItemSupplier("moonwood_leaves", BlocksPM.MOONWOOD_LEAVES);
    public static final IRegistryItem<Item, BlockItem> MOONWOOD_SAPLING = registerSimpleBlockItemSupplier("moonwood_sapling", BlocksPM.MOONWOOD_SAPLING);
    public static final IRegistryItem<Item, BlockItem> MOONWOOD_PLANKS = registerSimpleBlockItemSupplier("moonwood_planks", BlocksPM.MOONWOOD_PLANKS);
    public static final IRegistryItem<Item, BlockItem> MOONWOOD_SLAB = registerSimpleBlockItemSupplier("moonwood_slab", BlocksPM.MOONWOOD_SLAB);
    public static final IRegistryItem<Item, BlockItem> MOONWOOD_STAIRS = registerSimpleBlockItemSupplier("moonwood_stairs", BlocksPM.MOONWOOD_STAIRS);
    public static final IRegistryItem<Item, BurnableBlockItem> MOONWOOD_PILLAR = registerBlockItemSupplier("moonwood_pillar", Services.ITEM_PROTOTYPES.burnable(BlocksPM.MOONWOOD_PILLAR, 300));

    // Register hallowood block items
    public static final IRegistryItem<Item, BlockItem> HALLOWOOD_LOG = registerSimpleBlockItemSupplier("hallowood_log", BlocksPM.HALLOWOOD_LOG);
    public static final IRegistryItem<Item, BlockItem> STRIPPED_HALLOWOOD_LOG = registerSimpleBlockItemSupplier("stripped_hallowood_log", BlocksPM.STRIPPED_HALLOWOOD_LOG);
    public static final IRegistryItem<Item, BlockItem> HALLOWOOD_WOOD = registerSimpleBlockItemSupplier("hallowood_wood", BlocksPM.HALLOWOOD_WOOD);
    public static final IRegistryItem<Item, BlockItem> STRIPPED_HALLOWOOD_WOOD = registerSimpleBlockItemSupplier("stripped_hallowood_wood", BlocksPM.STRIPPED_HALLOWOOD_WOOD);
    public static final IRegistryItem<Item, BlockItem> HALLOWOOD_LEAVES = registerSimpleBlockItemSupplier("hallowood_leaves", BlocksPM.HALLOWOOD_LEAVES);
    public static final IRegistryItem<Item, BlockItem> HALLOWOOD_SAPLING = registerSimpleBlockItemSupplier("hallowood_sapling", BlocksPM.HALLOWOOD_SAPLING);
    public static final IRegistryItem<Item, BlockItem> HALLOWOOD_PLANKS = registerSimpleBlockItemSupplier("hallowood_planks", BlocksPM.HALLOWOOD_PLANKS);
    public static final IRegistryItem<Item, BlockItem> HALLOWOOD_SLAB = registerSimpleBlockItemSupplier("hallowood_slab", BlocksPM.HALLOWOOD_SLAB);
    public static final IRegistryItem<Item, BlockItem> HALLOWOOD_STAIRS = registerSimpleBlockItemSupplier("hallowood_stairs", BlocksPM.HALLOWOOD_STAIRS);
    public static final IRegistryItem<Item, BurnableBlockItem> HALLOWOOD_PILLAR = registerBlockItemSupplier("hallowood_pillar", Services.ITEM_PROTOTYPES.burnable(BlocksPM.HALLOWOOD_PILLAR, 300));

    // Register crop items
    public static final IRegistryItem<Item, BlockItem> HYDROMELON_SEEDS = registerSimpleBlockItemSupplier("hydromelon_seeds", BlocksPM.HYDROMELON_STEM, () -> new Item.Properties().useItemDescriptionPrefix());
    public static final IRegistryItem<Item, BlockItem> HYDROMELON = registerSimpleBlockItemSupplier("hydromelon", BlocksPM.HYDROMELON);
    public static final IRegistryItem<Item, Item> HYDROMELON_SLICE = registerSupplier("hydromelon_slice", Item::new, () -> new Item.Properties().food(FoodsPM.HYDROMELON_SLICE));
    public static final IRegistryItem<Item, DoubleHighBlockItem> BLOOD_ROSE = registerSupplier("blood_rose", props -> new DoubleHighBlockItem(BlocksPM.BLOOD_ROSE.get(), props));
    public static final IRegistryItem<Item, DoubleHighBlockItem> EMBERFLOWER = registerSupplier("emberflower", props -> new DoubleHighBlockItem(BlocksPM.EMBERFLOWER.get(), props));

    // Register infused stone block items
    public static final IRegistryItem<Item, BlockItem> INFUSED_STONE_EARTH = registerSimpleBlockItemSupplier("infused_stone_earth", BlocksPM.INFUSED_STONE_EARTH);
    public static final IRegistryItem<Item, BlockItem> INFUSED_STONE_SEA = registerSimpleBlockItemSupplier("infused_stone_sea", BlocksPM.INFUSED_STONE_SEA);
    public static final IRegistryItem<Item, BlockItem> INFUSED_STONE_SKY = registerSimpleBlockItemSupplier("infused_stone_sky", BlocksPM.INFUSED_STONE_SKY);
    public static final IRegistryItem<Item, BlockItem> INFUSED_STONE_SUN = registerSimpleBlockItemSupplier("infused_stone_sun", BlocksPM.INFUSED_STONE_SUN);
    public static final IRegistryItem<Item, BlockItem> INFUSED_STONE_MOON = registerSimpleBlockItemSupplier("infused_stone_moon", BlocksPM.INFUSED_STONE_MOON);

    // Register budding gem block items
    public static final IRegistryItem<Item, BlockItem> SYNTHETIC_AMETHYST_CLUSTER = registerSimpleBlockItemSupplier("synthetic_amethyst_cluster", BlocksPM.SYNTHETIC_AMETHYST_CLUSTER);
    public static final IRegistryItem<Item, BlockItem> LARGE_SYNTHETIC_AMETHYST_BUD = registerSimpleBlockItemSupplier("large_synthetic_amethyst_bud", BlocksPM.LARGE_SYNTHETIC_AMETHYST_BUD);
    public static final IRegistryItem<Item, BlockItem> MEDIUM_SYNTHETIC_AMETHYST_BUD = registerSimpleBlockItemSupplier("medium_synthetic_amethyst_bud", BlocksPM.MEDIUM_SYNTHETIC_AMETHYST_BUD);
    public static final IRegistryItem<Item, BlockItem> SMALL_SYNTHETIC_AMETHYST_BUD = registerSimpleBlockItemSupplier("small_synthetic_amethyst_bud", BlocksPM.SMALL_SYNTHETIC_AMETHYST_BUD);
    public static final IRegistryItem<Item, BlockItem> DAMAGED_BUDDING_AMETHYST_BLOCK = registerSimpleBlockItemSupplier("damaged_budding_amethyst_block", BlocksPM.DAMAGED_BUDDING_AMETHYST_BLOCK);
    public static final IRegistryItem<Item, BlockItem> CHIPPED_BUDDING_AMETHYST_BLOCK = registerSimpleBlockItemSupplier("chipped_budding_amethyst_block", BlocksPM.CHIPPED_BUDDING_AMETHYST_BLOCK);
    public static final IRegistryItem<Item, BlockItem> FLAWED_BUDDING_AMETHYST_BLOCK = registerSimpleBlockItemSupplier("flawed_budding_amethyst_block", BlocksPM.FLAWED_BUDDING_AMETHYST_BLOCK);
    public static final IRegistryItem<Item, BlockItem> SYNTHETIC_DIAMOND_CLUSTER = registerSimpleBlockItemSupplier("synthetic_diamond_cluster", BlocksPM.SYNTHETIC_DIAMOND_CLUSTER);
    public static final IRegistryItem<Item, BlockItem> LARGE_SYNTHETIC_DIAMOND_BUD = registerSimpleBlockItemSupplier("large_synthetic_diamond_bud", BlocksPM.LARGE_SYNTHETIC_DIAMOND_BUD);
    public static final IRegistryItem<Item, BlockItem> MEDIUM_SYNTHETIC_DIAMOND_BUD = registerSimpleBlockItemSupplier("medium_synthetic_diamond_bud", BlocksPM.MEDIUM_SYNTHETIC_DIAMOND_BUD);
    public static final IRegistryItem<Item, BlockItem> SMALL_SYNTHETIC_DIAMOND_BUD = registerSimpleBlockItemSupplier("small_synthetic_diamond_bud", BlocksPM.SMALL_SYNTHETIC_DIAMOND_BUD);
    public static final IRegistryItem<Item, BlockItem> DAMAGED_BUDDING_DIAMOND_BLOCK = registerSimpleBlockItemSupplier("damaged_budding_diamond_block", BlocksPM.DAMAGED_BUDDING_DIAMOND_BLOCK);
    public static final IRegistryItem<Item, BlockItem> CHIPPED_BUDDING_DIAMOND_BLOCK = registerSimpleBlockItemSupplier("chipped_budding_diamond_block", BlocksPM.CHIPPED_BUDDING_DIAMOND_BLOCK);
    public static final IRegistryItem<Item, BlockItem> FLAWED_BUDDING_DIAMOND_BLOCK = registerSimpleBlockItemSupplier("flawed_budding_diamond_block", BlocksPM.FLAWED_BUDDING_DIAMOND_BLOCK);
    public static final IRegistryItem<Item, BlockItem> SYNTHETIC_EMERALD_CLUSTER = registerSimpleBlockItemSupplier("synthetic_emerald_cluster", BlocksPM.SYNTHETIC_EMERALD_CLUSTER);
    public static final IRegistryItem<Item, BlockItem> LARGE_SYNTHETIC_EMERALD_BUD = registerSimpleBlockItemSupplier("large_synthetic_emerald_bud", BlocksPM.LARGE_SYNTHETIC_EMERALD_BUD);
    public static final IRegistryItem<Item, BlockItem> MEDIUM_SYNTHETIC_EMERALD_BUD = registerSimpleBlockItemSupplier("medium_synthetic_emerald_bud", BlocksPM.MEDIUM_SYNTHETIC_EMERALD_BUD);
    public static final IRegistryItem<Item, BlockItem> SMALL_SYNTHETIC_EMERALD_BUD = registerSimpleBlockItemSupplier("small_synthetic_emerald_bud", BlocksPM.SMALL_SYNTHETIC_EMERALD_BUD);
    public static final IRegistryItem<Item, BlockItem> DAMAGED_BUDDING_EMERALD_BLOCK = registerSimpleBlockItemSupplier("damaged_budding_emerald_block", BlocksPM.DAMAGED_BUDDING_EMERALD_BLOCK);
    public static final IRegistryItem<Item, BlockItem> CHIPPED_BUDDING_EMERALD_BLOCK = registerSimpleBlockItemSupplier("chipped_budding_emerald_block", BlocksPM.CHIPPED_BUDDING_EMERALD_BLOCK);
    public static final IRegistryItem<Item, BlockItem> FLAWED_BUDDING_EMERALD_BLOCK = registerSimpleBlockItemSupplier("flawed_budding_emerald_block", BlocksPM.FLAWED_BUDDING_EMERALD_BLOCK);
    public static final IRegistryItem<Item, BlockItem> SYNTHETIC_QUARTZ_CLUSTER = registerSimpleBlockItemSupplier("synthetic_quartz_cluster", BlocksPM.SYNTHETIC_QUARTZ_CLUSTER);
    public static final IRegistryItem<Item, BlockItem> LARGE_SYNTHETIC_QUARTZ_BUD = registerSimpleBlockItemSupplier("large_synthetic_quartz_bud", BlocksPM.LARGE_SYNTHETIC_QUARTZ_BUD);
    public static final IRegistryItem<Item, BlockItem> MEDIUM_SYNTHETIC_QUARTZ_BUD = registerSimpleBlockItemSupplier("medium_synthetic_quartz_bud", BlocksPM.MEDIUM_SYNTHETIC_QUARTZ_BUD);
    public static final IRegistryItem<Item, BlockItem> SMALL_SYNTHETIC_QUARTZ_BUD = registerSimpleBlockItemSupplier("small_synthetic_quartz_bud", BlocksPM.SMALL_SYNTHETIC_QUARTZ_BUD);
    public static final IRegistryItem<Item, BlockItem> DAMAGED_BUDDING_QUARTZ_BLOCK = registerSimpleBlockItemSupplier("damaged_budding_quartz_block", BlocksPM.DAMAGED_BUDDING_QUARTZ_BLOCK);
    public static final IRegistryItem<Item, BlockItem> CHIPPED_BUDDING_QUARTZ_BLOCK = registerSimpleBlockItemSupplier("chipped_budding_quartz_block", BlocksPM.CHIPPED_BUDDING_QUARTZ_BLOCK);
    public static final IRegistryItem<Item, BlockItem> FLAWED_BUDDING_QUARTZ_BLOCK = registerSimpleBlockItemSupplier("flawed_budding_quartz_block", BlocksPM.FLAWED_BUDDING_QUARTZ_BLOCK);

    // Register skyglass block items
    public static final IRegistryItem<Item, BlockItem> SKYGLASS = registerSimpleBlockItemSupplier("skyglass", BlocksPM.SKYGLASS);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_BLACK = registerSimpleBlockItemSupplier("stained_skyglass_black", BlocksPM.STAINED_SKYGLASS_BLACK);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_BLUE = registerSimpleBlockItemSupplier("stained_skyglass_blue", BlocksPM.STAINED_SKYGLASS_BLUE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_BROWN = registerSimpleBlockItemSupplier("stained_skyglass_brown", BlocksPM.STAINED_SKYGLASS_BROWN);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_CYAN = registerSimpleBlockItemSupplier("stained_skyglass_cyan", BlocksPM.STAINED_SKYGLASS_CYAN);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_GRAY = registerSimpleBlockItemSupplier("stained_skyglass_gray", BlocksPM.STAINED_SKYGLASS_GRAY);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_GREEN = registerSimpleBlockItemSupplier("stained_skyglass_green", BlocksPM.STAINED_SKYGLASS_GREEN);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_LIGHT_BLUE = registerSimpleBlockItemSupplier("stained_skyglass_light_blue", BlocksPM.STAINED_SKYGLASS_LIGHT_BLUE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_LIGHT_GRAY = registerSimpleBlockItemSupplier("stained_skyglass_light_gray", BlocksPM.STAINED_SKYGLASS_LIGHT_GRAY);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_LIME = registerSimpleBlockItemSupplier("stained_skyglass_lime", BlocksPM.STAINED_SKYGLASS_LIME);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_MAGENTA = registerSimpleBlockItemSupplier("stained_skyglass_magenta", BlocksPM.STAINED_SKYGLASS_MAGENTA);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_ORANGE = registerSimpleBlockItemSupplier("stained_skyglass_orange", BlocksPM.STAINED_SKYGLASS_ORANGE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PINK = registerSimpleBlockItemSupplier("stained_skyglass_pink", BlocksPM.STAINED_SKYGLASS_PINK);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PURPLE = registerSimpleBlockItemSupplier("stained_skyglass_purple", BlocksPM.STAINED_SKYGLASS_PURPLE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_RED = registerSimpleBlockItemSupplier("stained_skyglass_red", BlocksPM.STAINED_SKYGLASS_RED);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_WHITE = registerSimpleBlockItemSupplier("stained_skyglass_white", BlocksPM.STAINED_SKYGLASS_WHITE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_YELLOW = registerSimpleBlockItemSupplier("stained_skyglass_yellow", BlocksPM.STAINED_SKYGLASS_YELLOW);

    // Register skyglass pane block items
    public static final IRegistryItem<Item, BlockItem> SKYGLASS_PANE = registerSimpleBlockItemSupplier("skyglass_pane", BlocksPM.SKYGLASS_PANE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_BLACK = registerSimpleBlockItemSupplier("stained_skyglass_pane_black", BlocksPM.STAINED_SKYGLASS_PANE_BLACK);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_BLUE = registerSimpleBlockItemSupplier("stained_skyglass_pane_blue", BlocksPM.STAINED_SKYGLASS_PANE_BLUE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_BROWN = registerSimpleBlockItemSupplier("stained_skyglass_pane_brown", BlocksPM.STAINED_SKYGLASS_PANE_BROWN);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_CYAN = registerSimpleBlockItemSupplier("stained_skyglass_pane_cyan", BlocksPM.STAINED_SKYGLASS_PANE_CYAN);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_GRAY = registerSimpleBlockItemSupplier("stained_skyglass_pane_gray", BlocksPM.STAINED_SKYGLASS_PANE_GRAY);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_GREEN = registerSimpleBlockItemSupplier("stained_skyglass_pane_green", BlocksPM.STAINED_SKYGLASS_PANE_GREEN);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_LIGHT_BLUE = registerSimpleBlockItemSupplier("stained_skyglass_pane_light_blue", BlocksPM.STAINED_SKYGLASS_PANE_LIGHT_BLUE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_LIGHT_GRAY = registerSimpleBlockItemSupplier("stained_skyglass_pane_light_gray", BlocksPM.STAINED_SKYGLASS_PANE_LIGHT_GRAY);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_LIME = registerSimpleBlockItemSupplier("stained_skyglass_pane_lime", BlocksPM.STAINED_SKYGLASS_PANE_LIME);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_MAGENTA = registerSimpleBlockItemSupplier("stained_skyglass_pane_magenta", BlocksPM.STAINED_SKYGLASS_PANE_MAGENTA);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_ORANGE = registerSimpleBlockItemSupplier("stained_skyglass_pane_orange", BlocksPM.STAINED_SKYGLASS_PANE_ORANGE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_PINK = registerSimpleBlockItemSupplier("stained_skyglass_pane_pink", BlocksPM.STAINED_SKYGLASS_PANE_PINK);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_PURPLE = registerSimpleBlockItemSupplier("stained_skyglass_pane_purple", BlocksPM.STAINED_SKYGLASS_PANE_PURPLE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_RED = registerSimpleBlockItemSupplier("stained_skyglass_pane_red", BlocksPM.STAINED_SKYGLASS_PANE_RED);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_WHITE = registerSimpleBlockItemSupplier("stained_skyglass_pane_white", BlocksPM.STAINED_SKYGLASS_PANE_WHITE);
    public static final IRegistryItem<Item, BlockItem> STAINED_SKYGLASS_PANE_YELLOW = registerSimpleBlockItemSupplier("stained_skyglass_pane_yellow", BlocksPM.STAINED_SKYGLASS_PANE_YELLOW);

    // Register ritual candle block items
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_BLACK = registerSimpleBlockItemSupplier("ritual_candle_black", BlocksPM.RITUAL_CANDLE_BLACK);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_BLUE = registerSimpleBlockItemSupplier("ritual_candle_blue", BlocksPM.RITUAL_CANDLE_BLUE);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_BROWN = registerSimpleBlockItemSupplier("ritual_candle_brown", BlocksPM.RITUAL_CANDLE_BROWN);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_CYAN = registerSimpleBlockItemSupplier("ritual_candle_cyan", BlocksPM.RITUAL_CANDLE_CYAN);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_GRAY = registerSimpleBlockItemSupplier("ritual_candle_gray", BlocksPM.RITUAL_CANDLE_GRAY);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_GREEN = registerSimpleBlockItemSupplier("ritual_candle_green", BlocksPM.RITUAL_CANDLE_GREEN);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_LIGHT_BLUE = registerSimpleBlockItemSupplier("ritual_candle_light_blue", BlocksPM.RITUAL_CANDLE_LIGHT_BLUE);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_LIGHT_GRAY = registerSimpleBlockItemSupplier("ritual_candle_light_gray", BlocksPM.RITUAL_CANDLE_LIGHT_GRAY);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_LIME = registerSimpleBlockItemSupplier("ritual_candle_lime", BlocksPM.RITUAL_CANDLE_LIME);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_MAGENTA = registerSimpleBlockItemSupplier("ritual_candle_magenta", BlocksPM.RITUAL_CANDLE_MAGENTA);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_ORANGE = registerSimpleBlockItemSupplier("ritual_candle_orange", BlocksPM.RITUAL_CANDLE_ORANGE);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_PINK = registerSimpleBlockItemSupplier("ritual_candle_pink", BlocksPM.RITUAL_CANDLE_PINK);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_PURPLE = registerSimpleBlockItemSupplier("ritual_candle_purple", BlocksPM.RITUAL_CANDLE_PURPLE);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_RED = registerSimpleBlockItemSupplier("ritual_candle_red", BlocksPM.RITUAL_CANDLE_RED);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_WHITE = registerSimpleBlockItemSupplier("ritual_candle_white", BlocksPM.RITUAL_CANDLE_WHITE);
    public static final IRegistryItem<Item, BlockItem> RITUAL_CANDLE_YELLOW = registerSimpleBlockItemSupplier("ritual_candle_yellow", BlocksPM.RITUAL_CANDLE_YELLOW);

    // Register mana font block items
    public static final IRegistryItem<Item, ManaFontBlockItem> ANCIENT_FONT_EARTH = registerBlockItemSupplier("ancient_font_earth", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ANCIENT_FONT_EARTH), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> ANCIENT_FONT_SEA = registerBlockItemSupplier("ancient_font_sea", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ANCIENT_FONT_SEA), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> ANCIENT_FONT_SKY = registerBlockItemSupplier("ancient_font_sky", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ANCIENT_FONT_SKY), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> ANCIENT_FONT_SUN = registerBlockItemSupplier("ancient_font_sun", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ANCIENT_FONT_SUN), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> ANCIENT_FONT_MOON = registerBlockItemSupplier("ancient_font_moon", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ANCIENT_FONT_MOON), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> ARTIFICIAL_FONT_EARTH = registerBlockItemSupplier("artificial_font_earth", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ARTIFICIAL_FONT_EARTH), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaFontBlockItem> ARTIFICIAL_FONT_SEA = registerBlockItemSupplier("artificial_font_sea", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ARTIFICIAL_FONT_SEA), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaFontBlockItem> ARTIFICIAL_FONT_SKY = registerBlockItemSupplier("artificial_font_sky", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ARTIFICIAL_FONT_SKY), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaFontBlockItem> ARTIFICIAL_FONT_SUN = registerBlockItemSupplier("artificial_font_sun", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ARTIFICIAL_FONT_SUN), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaFontBlockItem> ARTIFICIAL_FONT_MOON = registerBlockItemSupplier("artificial_font_moon", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ARTIFICIAL_FONT_MOON), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaFontBlockItem> ARTIFICIAL_FONT_BLOOD = registerBlockItemSupplier("artificial_font_blood", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ARTIFICIAL_FONT_BLOOD), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaFontBlockItem> ARTIFICIAL_FONT_INFERNAL = registerBlockItemSupplier("artificial_font_infernal", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ARTIFICIAL_FONT_INFERNAL), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaFontBlockItem> ARTIFICIAL_FONT_VOID = registerBlockItemSupplier("artificial_font_void", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ARTIFICIAL_FONT_VOID), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaFontBlockItem> ARTIFICIAL_FONT_HALLOWED = registerBlockItemSupplier("artificial_font_hallowed", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.ARTIFICIAL_FONT_HALLOWED), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaFontBlockItem> FORBIDDEN_FONT_EARTH = registerBlockItemSupplier("forbidden_font_earth", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.FORBIDDEN_FONT_EARTH), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> FORBIDDEN_FONT_SEA = registerBlockItemSupplier("forbidden_font_sea", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.FORBIDDEN_FONT_SEA), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> FORBIDDEN_FONT_SKY = registerBlockItemSupplier("forbidden_font_sky", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.FORBIDDEN_FONT_SKY), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> FORBIDDEN_FONT_SUN = registerBlockItemSupplier("forbidden_font_sun", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.FORBIDDEN_FONT_SUN), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> FORBIDDEN_FONT_MOON = registerBlockItemSupplier("forbidden_font_moon", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.FORBIDDEN_FONT_MOON), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> FORBIDDEN_FONT_BLOOD = registerBlockItemSupplier("forbidden_font_blood", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.FORBIDDEN_FONT_BLOOD), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> FORBIDDEN_FONT_INFERNAL = registerBlockItemSupplier("forbidden_font_infernal", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.FORBIDDEN_FONT_INFERNAL), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> FORBIDDEN_FONT_VOID = registerBlockItemSupplier("forbidden_font_void", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.FORBIDDEN_FONT_VOID), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> FORBIDDEN_FONT_HALLOWED = registerBlockItemSupplier("forbidden_font_hallowed", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.FORBIDDEN_FONT_HALLOWED), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaFontBlockItem> HEAVENLY_FONT_EARTH = registerBlockItemSupplier("heavenly_font_earth", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.HEAVENLY_FONT_EARTH), () -> new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ManaFontBlockItem> HEAVENLY_FONT_SEA = registerBlockItemSupplier("heavenly_font_sea", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.HEAVENLY_FONT_SEA), () -> new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ManaFontBlockItem> HEAVENLY_FONT_SKY = registerBlockItemSupplier("heavenly_font_sky", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.HEAVENLY_FONT_SKY), () -> new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ManaFontBlockItem> HEAVENLY_FONT_SUN = registerBlockItemSupplier("heavenly_font_sun", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.HEAVENLY_FONT_SUN), () -> new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ManaFontBlockItem> HEAVENLY_FONT_MOON = registerBlockItemSupplier("heavenly_font_moon", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.HEAVENLY_FONT_MOON), () -> new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ManaFontBlockItem> HEAVENLY_FONT_BLOOD = registerBlockItemSupplier("heavenly_font_blood", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.HEAVENLY_FONT_BLOOD), () -> new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ManaFontBlockItem> HEAVENLY_FONT_INFERNAL = registerBlockItemSupplier("heavenly_font_infernal", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.HEAVENLY_FONT_INFERNAL), () -> new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ManaFontBlockItem> HEAVENLY_FONT_VOID = registerBlockItemSupplier("heavenly_font_void", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.HEAVENLY_FONT_VOID), () -> new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ManaFontBlockItem> HEAVENLY_FONT_HALLOWED = registerBlockItemSupplier("heavenly_font_hallowed", Services.ITEM_PROTOTYPES.manaFont(BlocksPM.HEAVENLY_FONT_HALLOWED), () -> new Item.Properties().stacksTo(16).rarity(Rarity.EPIC));

    // Register device block items
    public static final IRegistryItem<Item, BurnableBlockItem> ARCANE_WORKBENCH = registerBlockItemSupplier("arcane_workbench", Services.ITEM_PROTOTYPES.burnable(BlocksPM.ARCANE_WORKBENCH, 300));
    public static final IRegistryItem<Item, BlockItem> WAND_ASSEMBLY_TABLE = registerSimpleBlockItemSupplier("wand_assembly_table", BlocksPM.WAND_ASSEMBLY_TABLE);
    public static final IRegistryItem<Item, BurnableBlockItem> WOOD_TABLE = registerBlockItemSupplier("wood_table", Services.ITEM_PROTOTYPES.burnable(BlocksPM.WOOD_TABLE, 300));
    public static final IRegistryItem<Item, BurnableBlockItem> ANALYSIS_TABLE = registerBlockItemSupplier("analysis_table", Services.ITEM_PROTOTYPES.burnable(BlocksPM.ANALYSIS_TABLE, 300));
    public static final IRegistryItem<Item, BlockItem> ESSENCE_FURNACE = registerSimpleBlockItemSupplier("essence_furnace", BlocksPM.ESSENCE_FURNACE);
    public static final IRegistryItem<Item, BlockItem> CALCINATOR_BASIC = registerSimpleBlockItemSupplier("calcinator_basic", BlocksPM.CALCINATOR_BASIC, () -> new Item.Properties().rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, BlockItem> CALCINATOR_ENCHANTED = registerSimpleBlockItemSupplier("calcinator_enchanted", BlocksPM.CALCINATOR_ENCHANTED, () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, BlockItem> CALCINATOR_FORBIDDEN = registerSimpleBlockItemSupplier("calcinator_forbidden", BlocksPM.CALCINATOR_FORBIDDEN, () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, BlockItem> CALCINATOR_HEAVENLY = registerSimpleBlockItemSupplier("calcinator_heavenly", BlocksPM.CALCINATOR_HEAVENLY, () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, BurnableBlockItem> WAND_INSCRIPTION_TABLE = registerBlockItemSupplier("wand_inscription_table", Services.ITEM_PROTOTYPES.burnable(BlocksPM.WAND_INSCRIPTION_TABLE, 300));
    public static final IRegistryItem<Item, SpellcraftingAltarBlockItem> SPELLCRAFTING_ALTAR = registerBlockItemSupplier("spellcrafting_altar", Services.ITEM_PROTOTYPES.spellcraftingAltar(BlocksPM.SPELLCRAFTING_ALTAR));
    public static final IRegistryItem<Item, BlockItem> WAND_CHARGER = registerSimpleBlockItemSupplier("wand_charger", BlocksPM.WAND_CHARGER);
    public static final IRegistryItem<Item, BurnableBlockItem> RESEARCH_TABLE = registerBlockItemSupplier("research_table", Services.ITEM_PROTOTYPES.burnable(BlocksPM.RESEARCH_TABLE, 300));
    public static final IRegistryItem<Item, BlockItem> SUNLAMP = registerSimpleBlockItemSupplier("sunlamp", BlocksPM.SUNLAMP);
    public static final IRegistryItem<Item, BlockItem> SPIRIT_LANTERN = registerSimpleBlockItemSupplier("spirit_lantern", BlocksPM.SPIRIT_LANTERN);
    public static final IRegistryItem<Item, BlockItem> RITUAL_ALTAR = registerSimpleBlockItemSupplier("ritual_altar", BlocksPM.RITUAL_ALTAR, () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, BlockItem> OFFERING_PEDESTAL = registerSimpleBlockItemSupplier("offering_pedestal", BlocksPM.OFFERING_PEDESTAL);
    public static final IRegistryItem<Item, BlockItem> INCENSE_BRAZIER = registerSimpleBlockItemSupplier("incense_brazier", BlocksPM.INCENSE_BRAZIER);
    public static final IRegistryItem<Item, BurnableBlockItem> RITUAL_LECTERN = registerBlockItemSupplier("ritual_lectern", Services.ITEM_PROTOTYPES.burnable(BlocksPM.RITUAL_LECTERN, 300));
    public static final IRegistryItem<Item, BlockItem> RITUAL_BELL = registerSimpleBlockItemSupplier("ritual_bell", BlocksPM.RITUAL_BELL);
    public static final IRegistryItem<Item, BlockItem> BLOODLETTER = registerSimpleBlockItemSupplier("bloodletter", BlocksPM.BLOODLETTER);
    public static final IRegistryItem<Item, BlockItem> SOUL_ANVIL = registerSimpleBlockItemSupplier("soul_anvil", BlocksPM.SOUL_ANVIL);
    public static final IRegistryItem<Item, BlockItem> RUNESCRIBING_ALTAR_BASIC = registerSimpleBlockItemSupplier("runescribing_altar_basic", BlocksPM.RUNESCRIBING_ALTAR_BASIC, () -> new Item.Properties().rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, BlockItem> RUNESCRIBING_ALTAR_ENCHANTED = registerSimpleBlockItemSupplier("runescribing_altar_enchanted", BlocksPM.RUNESCRIBING_ALTAR_ENCHANTED, () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, BlockItem> RUNESCRIBING_ALTAR_FORBIDDEN = registerSimpleBlockItemSupplier("runescribing_altar_forbidden", BlocksPM.RUNESCRIBING_ALTAR_FORBIDDEN, () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, BlockItem> RUNESCRIBING_ALTAR_HEAVENLY = registerSimpleBlockItemSupplier("runescribing_altar_heavenly", BlocksPM.RUNESCRIBING_ALTAR_HEAVENLY, () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, BurnableBlockItem> RUNECARVING_TABLE = registerBlockItemSupplier("runecarving_table", Services.ITEM_PROTOTYPES.burnable(BlocksPM.RUNECARVING_TABLE, 300));
    public static final IRegistryItem<Item, BlockItem> RUNIC_GRINDSTONE = registerSimpleBlockItemSupplier("runic_grindstone", BlocksPM.RUNIC_GRINDSTONE);
    public static final IRegistryItem<Item, BlockItem> HONEY_EXTRACTOR = registerSimpleBlockItemSupplier("honey_extractor", BlocksPM.HONEY_EXTRACTOR);
    public static final IRegistryItem<Item, BlockItem> PRIMALITE_GOLEM_CONTROLLER = registerSimpleBlockItemSupplier("primalite_golem_controller", BlocksPM.PRIMALITE_GOLEM_CONTROLLER, () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, BlockItem> HEXIUM_GOLEM_CONTROLLER = registerSimpleBlockItemSupplier("hexium_golem_controller", BlocksPM.HEXIUM_GOLEM_CONTROLLER, () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, BlockItem> HALLOWSTEEL_GOLEM_CONTROLLER = registerSimpleBlockItemSupplier("hallowsteel_golem_controller", BlocksPM.HALLOWSTEEL_GOLEM_CONTROLLER, () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, BlockItem> SANGUINE_CRUCIBLE = registerSimpleBlockItemSupplier("sanguine_crucible", BlocksPM.SANGUINE_CRUCIBLE);
    public static final IRegistryItem<Item, BlockItem> CONCOCTER = registerSimpleBlockItemSupplier("concocter", BlocksPM.CONCOCTER);
    public static final IRegistryItem<Item, BurnableBlockItem> CELESTIAL_HARP = registerBlockItemSupplier("celestial_harp", Services.ITEM_PROTOTYPES.burnable(BlocksPM.CELESTIAL_HARP, 300));
    public static final IRegistryItem<Item, BlockItem> ENTROPY_SINK = registerSimpleBlockItemSupplier("entropy_sink", BlocksPM.ENTROPY_SINK);
    public static final IRegistryItem<Item, BlockItem> AUTO_CHARGER = registerSimpleBlockItemSupplier("auto_charger", BlocksPM.AUTO_CHARGER);
    public static final IRegistryItem<Item, BlockItem> ESSENCE_TRANSMUTER = registerSimpleBlockItemSupplier("essence_transmuter", BlocksPM.ESSENCE_TRANSMUTER);
    public static final IRegistryItem<Item, BlockItem> DISSOLUTION_CHAMBER = registerSimpleBlockItemSupplier("dissolution_chamber", BlocksPM.DISSOLUTION_CHAMBER);
    public static final IRegistryItem<Item, BlockItem> ZEPHYR_ENGINE = registerSimpleBlockItemSupplier("zephyr_engine", BlocksPM.ZEPHYR_ENGINE);
    public static final IRegistryItem<Item, BlockItem> VOID_TURBINE = registerSimpleBlockItemSupplier("void_turbine", BlocksPM.VOID_TURBINE);
    public static final IRegistryItem<Item, BurnableBlockItem> ESSENCE_CASK_ENCHANTED = registerBlockItemSupplier("essence_cask_enchanted", Services.ITEM_PROTOTYPES.burnable(BlocksPM.ESSENCE_CASK_ENCHANTED, 300), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, BurnableBlockItem> ESSENCE_CASK_FORBIDDEN = registerBlockItemSupplier("essence_cask_forbidden", Services.ITEM_PROTOTYPES.burnable(BlocksPM.ESSENCE_CASK_FORBIDDEN, 300), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, BurnableBlockItem> ESSENCE_CASK_HEAVENLY = registerBlockItemSupplier("essence_cask_heavenly", Services.ITEM_PROTOTYPES.burnable(BlocksPM.ESSENCE_CASK_HEAVENLY, 300), () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, BurnableBlockItem> WAND_GLAMOUR_TABLE = registerBlockItemSupplier("wand_glamour_table", Services.ITEM_PROTOTYPES.burnable(BlocksPM.WAND_GLAMOUR_TABLE, 300));
    public static final IRegistryItem<Item, BlockItem> INFERNAL_FURNACE = registerSimpleBlockItemSupplier("infernal_furnace", BlocksPM.INFERNAL_FURNACE);
    public static final IRegistryItem<Item, BlockItem> MANA_NEXUS = registerSimpleBlockItemSupplier("mana_nexus", BlocksPM.MANA_NEXUS, () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, BlockItem> MANA_SINGULARITY = registerSimpleBlockItemSupplier("mana_singularity", BlocksPM.MANA_SINGULARITY, () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, BlockItem> MANA_SINGULARITY_CREATIVE = registerSimpleBlockItemSupplier("mana_singularity_creative", BlocksPM.MANA_SINGULARITY_CREATIVE, () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, BurnableBlockItem> SCRIBE_TABLE = registerBlockItemSupplier("scribe_table", Services.ITEM_PROTOTYPES.burnable(BlocksPM.SCRIBE_TABLE, 300));
    public static final IRegistryItem<Item, ManaRelayBlockItem> MANA_RELAY_BASIC = registerBlockItemSupplier("mana_relay_basic", Services.ITEM_PROTOTYPES.manaRelay(BlocksPM.MANA_RELAY_BASIC));
    public static final IRegistryItem<Item, ManaRelayBlockItem> MANA_RELAY_ENCHANTED = registerBlockItemSupplier("mana_relay_enchanted", Services.ITEM_PROTOTYPES.manaRelay(BlocksPM.MANA_RELAY_ENCHANTED), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaRelayBlockItem> MANA_RELAY_FORBIDDEN = registerBlockItemSupplier("mana_relay_forbidden", Services.ITEM_PROTOTYPES.manaRelay(BlocksPM.MANA_RELAY_FORBIDDEN), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaRelayBlockItem> MANA_RELAY_HEAVENLY = registerBlockItemSupplier("mana_relay_heavenly", Services.ITEM_PROTOTYPES.manaRelay(BlocksPM.MANA_RELAY_HEAVENLY), () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ManaInjectorBlockItem> MANA_INJECTOR_BASIC = registerBlockItemSupplier("mana_injector_basic", Services.ITEM_PROTOTYPES.manaInjector(BlocksPM.MANA_INJECTOR_BASIC));
    public static final IRegistryItem<Item, ManaInjectorBlockItem> MANA_INJECTOR_ENCHANTED = registerBlockItemSupplier("mana_injector_enchanted", Services.ITEM_PROTOTYPES.manaInjector(BlocksPM.MANA_INJECTOR_ENCHANTED), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ManaInjectorBlockItem> MANA_INJECTOR_FORBIDDEN = registerBlockItemSupplier("mana_injector_forbidden", Services.ITEM_PROTOTYPES.manaInjector(BlocksPM.MANA_INJECTOR_FORBIDDEN), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ManaInjectorBlockItem> MANA_INJECTOR_HEAVENLY = registerBlockItemSupplier("mana_injector_heavenly", Services.ITEM_PROTOTYPES.manaInjector(BlocksPM.MANA_INJECTOR_HEAVENLY), () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, BlockItem> DESALINATOR = registerSimpleBlockItemSupplier("desalinator", BlocksPM.DESALINATOR);

    // Register emplacement items
    public static final IRegistryItem<Item, PixieHouseItem> PIXIE_HOUSE = registerSupplier("pixie_house", Services.ITEM_PROTOTYPES.pixieHouse(), () -> new Item.Properties().stacksTo(16));
    public static final IRegistryItem<Item, SpellPylonItem<EnchantedSpellPylonEntity>> ENCHANTED_SPELL_PYLON = registerSupplier("enchanted_spell_pylon", props -> new SpellPylonItem<>(EntityTypesPM.ENCHANTED_SPELL_PYLON.get(), props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).stacksTo(16).component(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.EMPTY));
    public static final IRegistryItem<Item, SpellPylonItem<ForbiddenSpellPylonEntity>> FORBIDDEN_SPELL_PYLON = registerSupplier("forbidden_spell_pylon", props -> new SpellPylonItem<>(EntityTypesPM.FORBIDDEN_SPELL_PYLON.get(), props), () -> new Item.Properties().rarity(Rarity.RARE).stacksTo(16).component(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.EMPTY));
    public static final IRegistryItem<Item, SpellPylonItem<HeavenlySpellPylonEntity>> HEAVENLY_SPELL_PYLON =  registerSupplier("heavenly_spell_pylon", props -> new SpellPylonItem<>(EntityTypesPM.HEAVENLY_SPELL_PYLON.get(), props), () -> new Item.Properties().rarity(Rarity.EPIC).stacksTo(16).component(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.EMPTY));

    // Register miscellaneous block items
    public static final IRegistryItem<Item, BlockItem> REFINED_SALT = registerSimpleBlockItemSupplier("refined_salt", BlocksPM.SALT_TRAIL, () -> new Item.Properties().useItemDescriptionPrefix());
    public static final IRegistryItem<Item, BlockItem> ROCK_SALT_ORE = registerSimpleBlockItemSupplier("rock_salt_ore", BlocksPM.ROCK_SALT_ORE);
    public static final IRegistryItem<Item, BlockItem> QUARTZ_ORE = registerSimpleBlockItemSupplier("quartz_ore", BlocksPM.QUARTZ_ORE);
    public static final IRegistryItem<Item, BlockItem> PRIMALITE_BLOCK = registerSimpleBlockItemSupplier("primalite_block", BlocksPM.PRIMALITE_BLOCK);
    public static final IRegistryItem<Item, BlockItem> HEXIUM_BLOCK = registerSimpleBlockItemSupplier("hexium_block", BlocksPM.HEXIUM_BLOCK);
    public static final IRegistryItem<Item, BlockItem> HALLOWSTEEL_BLOCK = registerSimpleBlockItemSupplier("hallowsteel_block", BlocksPM.HALLOWSTEEL_BLOCK);
    public static final IRegistryItem<Item, BurnableBlockItem> IGNYX_BLOCK = registerBlockItemSupplier("ignyx_block", Services.ITEM_PROTOTYPES.burnable(BlocksPM.IGNYX_BLOCK, 128000));
    public static final IRegistryItem<Item, BlockItem> SALT_BLOCK = registerSimpleBlockItemSupplier("salt_block", BlocksPM.SALT_BLOCK);
    public static final IRegistryItem<Item, BlockItem> TREEFOLK_SEED = registerSimpleBlockItemSupplier("treefolk_seed", BlocksPM.TREEFOLK_SPROUT, () -> new Item.Properties().useItemDescriptionPrefix());
    public static final IRegistryItem<Item, BlockItem> ENDERWARD = registerSimpleBlockItemSupplier("enderward", BlocksPM.ENDERWARD, () -> new Item.Properties().stacksTo(16));

    // Register salted food items
    public static final IRegistryItem<Item, Item> SALTED_BAKED_POTATO = registerSimpleItemSupplier("salted_baked_potato", () -> new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.72F).build()));
    public static final IRegistryItem<Item, Item> SALTED_COOKED_BEEF = registerSimpleItemSupplier("salted_cooked_beef", () -> new Item.Properties().food(new FoodProperties.Builder().nutrition(10).saturationModifier(0.96F).build()));
    public static final IRegistryItem<Item, Item> SALTED_COOKED_CHICKEN = registerSimpleItemSupplier("salted_cooked_chicken", () -> new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.72F).build()));
    public static final IRegistryItem<Item, Item> SALTED_COOKED_COD = registerSimpleItemSupplier("salted_cooked_cod", () -> new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.72F).build()));
    public static final IRegistryItem<Item, Item> SALTED_COOKED_MUTTON = registerSimpleItemSupplier("salted_cooked_mutton", () -> new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.96F).build()));
    public static final IRegistryItem<Item, Item> SALTED_COOKED_PORKCHOP = registerSimpleItemSupplier("salted_cooked_porkchop", () -> new Item.Properties().food(new FoodProperties.Builder().nutrition(10).saturationModifier(0.96F).build()));
    public static final IRegistryItem<Item, Item> SALTED_COOKED_RABBIT = registerSimpleItemSupplier("salted_cooked_rabbit", () -> new Item.Properties().food(new FoodProperties.Builder().nutrition(6).saturationModifier(0.72F).build()));
    public static final IRegistryItem<Item, Item> SALTED_COOKED_SALMON = registerSimpleItemSupplier("salted_cooked_salmon", () -> new Item.Properties().food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.96F).build()));
    public static final IRegistryItem<Item, Item> SALTED_BEETROOT_SOUP = registerSimpleItemSupplier("salted_beetroot_soup", () -> new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.72F).build()).usingConvertsTo(Items.BOWL));
    public static final IRegistryItem<Item, Item> SALTED_MUSHROOM_STEW = registerSimpleItemSupplier("salted_mushroom_stew", () -> new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(7).saturationModifier(0.72F).build()).usingConvertsTo(Items.BOWL));
    public static final IRegistryItem<Item, Item> SALTED_RABBIT_STEW = registerSimpleItemSupplier("salted_rabbit_stew", () -> new Item.Properties().stacksTo(1).food(new FoodProperties.Builder().nutrition(12).saturationModifier(0.72F).build()).usingConvertsTo(Items.BOWL));

    // Register mineral items
    public static final IRegistryItem<Item, Item> IRON_GRIT = registerSimpleItemSupplier("iron_grit");
    public static final IRegistryItem<Item, Item> GOLD_GRIT = registerSimpleItemSupplier("gold_grit");
    public static final IRegistryItem<Item, Item> COPPER_GRIT = registerSimpleItemSupplier("copper_grit");
    public static final IRegistryItem<Item, Item> SALT_PINCH = registerSimpleItemSupplier("salt_pinch");
    public static final IRegistryItem<Item, Item> PRIMALITE_INGOT = registerSimpleItemSupplier("primalite_ingot");
    public static final IRegistryItem<Item, Item> HEXIUM_INGOT = registerSimpleItemSupplier("hexium_ingot");
    public static final IRegistryItem<Item, Item> HALLOWSTEEL_INGOT = registerSimpleItemSupplier("hallowsteel_ingot");
    public static final IRegistryItem<Item, Item> PRIMALITE_NUGGET = registerSimpleItemSupplier("primalite_nugget");
    public static final IRegistryItem<Item, Item> HEXIUM_NUGGET = registerSimpleItemSupplier("hexium_nugget");
    public static final IRegistryItem<Item, Item> HALLOWSTEEL_NUGGET = registerSimpleItemSupplier("hallowsteel_nugget");
    public static final IRegistryItem<Item, Item> QUARTZ_NUGGET = registerSimpleItemSupplier("quartz_nugget");
    public static final IRegistryItem<Item, EnergizedGemItem> ENERGIZED_AMETHYST = registerSupplier("energized_amethyst", EnergizedGemItem::new);
    public static final IRegistryItem<Item, EnergizedGemItem> ENERGIZED_DIAMOND = registerSupplier("energized_diamond", EnergizedGemItem::new);
    public static final IRegistryItem<Item, EnergizedGemItem> ENERGIZED_EMERALD = registerSupplier("energized_emerald", EnergizedGemItem::new);
    public static final IRegistryItem<Item, EnergizedGemItem> ENERGIZED_QUARTZ = registerSupplier("energized_quartz", EnergizedGemItem::new);

    // Register tool items
    public static final IRegistryItem<Item, Item> PRIMALITE_SWORD = registerSimpleItemSupplier("primalite_sword", () -> new Item.Properties().rarity(Rarity.UNCOMMON).sword(ToolMaterialsPM.PRIMALITE, 3, -2.4F));
    public static final IRegistryItem<Item, PrimaliteTridentItem> PRIMALITE_TRIDENT = registerSupplier("primalite_trident", Services.ITEM_PROTOTYPES.primaliteTrident(), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, AbstractTieredBowItem> PRIMALITE_BOW = registerSupplier("primalite_bow", Services.ITEM_PROTOTYPES.tieredBow(ToolMaterialsPM.PRIMALITE), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, ShovelItem> PRIMALITE_SHOVEL = registerSupplier("primalite_shovel", props -> new ShovelItem(ToolMaterialsPM.PRIMALITE, 1.5F, -3.0F, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, Item> PRIMALITE_PICKAXE = registerSimpleItemSupplier("primalite_pickaxe", () -> new Item.Properties().rarity(Rarity.UNCOMMON).pickaxe(ToolMaterialsPM.PRIMALITE, 1.0F, -2.8F));
    public static final IRegistryItem<Item, AxeItem> PRIMALITE_AXE = registerSupplier("primalite_axe", props -> new AxeItem(ToolMaterialsPM.PRIMALITE, 5.5F, -3.0F, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, HoeItem> PRIMALITE_HOE = registerSupplier("primalite_hoe", props -> new HoeItem(ToolMaterialsPM.PRIMALITE, -2.0F, 0.0F, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, TieredFishingRodItem> PRIMALITE_FISHING_ROD = registerSupplier("primalite_fishing_rod", props -> new TieredFishingRodItem(ToolMaterialsPM.PRIMALITE, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, PrimaliteShieldItem> PRIMALITE_SHIELD = registerSupplier("primalite_shield", Services.ITEM_PROTOTYPES.primaliteShield(), () -> new Item.Properties().rarity(Rarity.UNCOMMON).component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY));
    public static final IRegistryItem<Item, Item> HEXIUM_SWORD = registerSimpleItemSupplier("hexium_sword", () -> new Item.Properties().rarity(Rarity.RARE).sword(ToolMaterialsPM.HEXIUM, 3, -2.4F));
    public static final IRegistryItem<Item, HexiumTridentItem> HEXIUM_TRIDENT = registerSupplier("hexium_trident", Services.ITEM_PROTOTYPES.hexiumTrident(), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, AbstractTieredBowItem> HEXIUM_BOW = registerSupplier("hexium_bow", Services.ITEM_PROTOTYPES.tieredBow(ToolMaterialsPM.HEXIUM), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ShovelItem> HEXIUM_SHOVEL = registerSupplier("hexium_shovel", props -> new ShovelItem(ToolMaterialsPM.HEXIUM, 1.5F, -3.0F, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, Item> HEXIUM_PICKAXE = registerSimpleItemSupplier("hexium_pickaxe", () -> new Item.Properties().rarity(Rarity.RARE).pickaxe(ToolMaterialsPM.HEXIUM, 1.0F, -2.8F));
    public static final IRegistryItem<Item, AxeItem> HEXIUM_AXE = registerSupplier("hexium_axe", props -> new AxeItem(ToolMaterialsPM.HEXIUM, 4.0F, -3.0F, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HoeItem> HEXIUM_HOE = registerSupplier("hexium_hoe", props -> new HoeItem(ToolMaterialsPM.HEXIUM, -4.0F, 0.0F, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, TieredFishingRodItem> HEXIUM_FISHING_ROD = registerSupplier("hexium_fishing_rod", props -> new TieredFishingRodItem(ToolMaterialsPM.HEXIUM, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HexiumShieldItem> HEXIUM_SHIELD = registerSupplier("hexium_shield", Services.ITEM_PROTOTYPES.hexiumShield(), () -> new Item.Properties().rarity(Rarity.RARE).component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY));
    public static final IRegistryItem<Item, Item> HALLOWSTEEL_SWORD = registerSimpleItemSupplier("hallowsteel_sword", () -> new Item.Properties().rarity(Rarity.EPIC).sword(ToolMaterialsPM.HALLOWSTEEL, 3, -2.4F));
    public static final IRegistryItem<Item, HallowsteelTridentItem> HALLOWSTEEL_TRIDENT = registerSupplier("hallowsteel_trident", Services.ITEM_PROTOTYPES.hallowsteelTrident(), () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, AbstractTieredBowItem> HALLOWSTEEL_BOW = registerSupplier("hallowsteel_bow", Services.ITEM_PROTOTYPES.tieredBow(ToolMaterialsPM.HALLOWSTEEL), () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, ShovelItem> HALLOWSTEEL_SHOVEL = registerSupplier("hallowsteel_shovel", props -> new ShovelItem(ToolMaterialsPM.HALLOWSTEEL, 1.5F, -3.0F, props), () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, Item> HALLOWSTEEL_PICKAXE = registerSimpleItemSupplier("hallowsteel_pickaxe", () -> new Item.Properties().rarity(Rarity.EPIC).pickaxe(ToolMaterialsPM.HALLOWSTEEL, 1.0F, -2.8F));
    public static final IRegistryItem<Item, AxeItem> HALLOWSTEEL_AXE = registerSupplier("hallowsteel_axe", props -> new AxeItem(ToolMaterialsPM.HALLOWSTEEL, 3.5F, -3.0F, props), () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, HoeItem> HALLOWSTEEL_HOE = registerSupplier("hallowsteel_hoe", props -> new HoeItem(ToolMaterialsPM.HALLOWSTEEL, -5.0F, 0.0F, props), () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, TieredFishingRodItem> HALLOWSTEEL_FISHING_ROD = registerSupplier("hallowsteel_fishing_rod", props -> new TieredFishingRodItem(ToolMaterialsPM.HALLOWSTEEL, props), () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, HallowsteelShieldItem> HALLOWSTEEL_SHIELD = registerSupplier("hallowsteel_shield", Services.ITEM_PROTOTYPES.hallowsteelShield(), () -> new Item.Properties().rarity(Rarity.EPIC).component(DataComponents.BANNER_PATTERNS, BannerPatternLayers.EMPTY));
    public static final IRegistryItem<Item, PrimalShovelItem> PRIMAL_SHOVEL = registerDefaultInstance("primal_shovel", props -> new PrimalShovelItem(ToolMaterialsPM.PRIMALITE, 1.5F, -3.0F, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, PrimalFishingRodItem> PRIMAL_FISHING_ROD = registerDefaultInstance("primal_fishing_rod", props -> new PrimalFishingRodItem(ToolMaterialsPM.PRIMALITE, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, PrimalAxeItem> PRIMAL_AXE = registerDefaultInstance("primal_axe", props -> new PrimalAxeItem(ToolMaterialsPM.PRIMALITE, 5.5F, -3.0F, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, PrimalHoeItem> PRIMAL_HOE = registerDefaultInstance("primal_hoe", props -> new PrimalHoeItem(ToolMaterialsPM.PRIMALITE, -2.0F, 0.0F, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, PrimalPickaxeItem> PRIMAL_PICKAXE = registerDefaultInstance("primal_pickaxe", PrimalPickaxeItem::new, () -> new Item.Properties().rarity(Rarity.UNCOMMON).pickaxe(ToolMaterialsPM.PRIMALITE, 1.0F, -2.8F));
    public static final IRegistryItem<Item, ForbiddenTridentItem> FORBIDDEN_TRIDENT = registerDefaultInstance("forbidden_trident", Services.ITEM_PROTOTYPES.forbiddenTrident(), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ForbiddenBowItem> FORBIDDEN_BOW = registerDefaultInstance("forbidden_bow", Services.ITEM_PROTOTYPES.forbiddenBow(), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, ForbiddenSwordItem> FORBIDDEN_SWORD = registerDefaultInstance("forbidden_sword", ForbiddenSwordItem::new, () -> new Item.Properties().rarity(Rarity.RARE).sword(ToolMaterialsPM.HEXIUM, 3, -2.4F));
    public static final IRegistryItem<Item, SacredShieldItem> SACRED_SHIELD = registerDefaultInstance("sacred_shield", SacredShieldItem::new, () -> new Item.Properties().rarity(Rarity.EPIC));
    public static final IRegistryItem<Item, SpelltomeItem> SPELLTOME_APPRENTICE = registerSupplier("spelltome_apprentice", Services.ITEM_PROTOTYPES.spelltome(DeviceTier.BASIC), () -> new Item.Properties().rarity(Rarity.COMMON).enchantable(13).stacksTo(1));
    public static final IRegistryItem<Item, SpelltomeItem> SPELLTOME_ADEPT = registerSupplier("spelltome_adept", Services.ITEM_PROTOTYPES.spelltome(DeviceTier.ENCHANTED), () -> new Item.Properties().rarity(Rarity.UNCOMMON).enchantable(18).stacksTo(1));
    public static final IRegistryItem<Item, SpelltomeItem> SPELLTOME_WIZARD = registerSupplier("spelltome_wizard", Services.ITEM_PROTOTYPES.spelltome(DeviceTier.FORBIDDEN), () -> new Item.Properties().rarity(Rarity.RARE).enchantable(23).stacksTo(1));
    public static final IRegistryItem<Item, SpelltomeItem> SPELLTOME_ARCHMAGE = registerSupplier("spelltome_archmage", Services.ITEM_PROTOTYPES.spelltome(DeviceTier.HEAVENLY), () -> new Item.Properties().rarity(Rarity.EPIC).enchantable(28).stacksTo(1));
    public static final IRegistryItem<Item, ManaOrbItem> MANA_ORB_APPRENTICE = registerSupplier("mana_orb_apprentice", Services.ITEM_PROTOTYPES.manaOrb(DeviceTier.BASIC), () -> new Item.Properties().rarity(Rarity.COMMON).enchantable(13).stacksTo(1));
    public static final IRegistryItem<Item, ManaOrbItem> MANA_ORB_ADEPT = registerSupplier("mana_orb_adept", Services.ITEM_PROTOTYPES.manaOrb(DeviceTier.ENCHANTED), () -> new Item.Properties().rarity(Rarity.UNCOMMON).enchantable(18).stacksTo(1));
    public static final IRegistryItem<Item, ManaOrbItem> MANA_ORB_WIZARD = registerSupplier("mana_orb_wizard", Services.ITEM_PROTOTYPES.manaOrb(DeviceTier.FORBIDDEN), () -> new Item.Properties().rarity(Rarity.RARE).enchantable(23).stacksTo(1));
    public static final IRegistryItem<Item, ManaOrbItem> MANA_ORB_ARCHMAGE = registerSupplier("mana_orb_archmage", Services.ITEM_PROTOTYPES.manaOrb(DeviceTier.HEAVENLY), () -> new Item.Properties().rarity(Rarity.EPIC).enchantable(28).stacksTo(1));

    // Register mana arrow items
    public static final IRegistryItem<Item, ManaArrowItem> MANA_ARROW_EARTH = registerSupplier("mana_arrow_earth", props -> new ManaArrowItem(Sources.EARTH, props));
    public static final IRegistryItem<Item, ManaArrowItem> MANA_ARROW_SEA = registerSupplier("mana_arrow_sea", props -> new ManaArrowItem(Sources.SEA, props));
    public static final IRegistryItem<Item, ManaArrowItem> MANA_ARROW_SKY = registerSupplier("mana_arrow_sky", props -> new ManaArrowItem(Sources.SKY, props));
    public static final IRegistryItem<Item, ManaArrowItem> MANA_ARROW_SUN = registerSupplier("mana_arrow_sun", props -> new ManaArrowItem(Sources.SUN, props));
    public static final IRegistryItem<Item, ManaArrowItem> MANA_ARROW_MOON = registerSupplier("mana_arrow_moon", props -> new ManaArrowItem(Sources.MOON, props));
    public static final IRegistryItem<Item, ManaArrowItem> MANA_ARROW_BLOOD = registerSupplier("mana_arrow_blood", props -> new ManaArrowItem(Sources.BLOOD, props));
    public static final IRegistryItem<Item, ManaArrowItem> MANA_ARROW_INFERNAL = registerSupplier("mana_arrow_infernal", props -> new ManaArrowItem(Sources.INFERNAL, props));
    public static final IRegistryItem<Item, ManaArrowItem> MANA_ARROW_VOID = registerSupplier("mana_arrow_void", props -> new ManaArrowItem(Sources.VOID, props));
    public static final IRegistryItem<Item, ManaArrowItem> MANA_ARROW_HALLOWED = registerSupplier("mana_arrow_hallowed", props -> new ManaArrowItem(Sources.HALLOWED, props));

    // Register armor items
    public static final IRegistryItem<Item, Item> IMBUED_WOOL_HEAD = registerSimpleItemSupplier("imbued_wool_head", () -> new Item.Properties().rarity(Rarity.COMMON).humanoidArmor(ArmorMaterialsPM.IMBUED_WOOL, ArmorType.HELMET).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(1)));
    public static final IRegistryItem<Item, Item> IMBUED_WOOL_CHEST = registerSimpleItemSupplier("imbued_wool_chest", () -> new Item.Properties().rarity(Rarity.COMMON).humanoidArmor(ArmorMaterialsPM.IMBUED_WOOL, ArmorType.CHESTPLATE).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(2)));
    public static final IRegistryItem<Item, Item> IMBUED_WOOL_LEGS = registerSimpleItemSupplier("imbued_wool_legs", () -> new Item.Properties().rarity(Rarity.COMMON).humanoidArmor(ArmorMaterialsPM.IMBUED_WOOL, ArmorType.LEGGINGS).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(1)));
    public static final IRegistryItem<Item, Item> IMBUED_WOOL_FEET = registerSimpleItemSupplier("imbued_wool_feet", () -> new Item.Properties().rarity(Rarity.COMMON).humanoidArmor(ArmorMaterialsPM.IMBUED_WOOL, ArmorType.BOOTS).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(1)));
    public static final IRegistryItem<Item, Item> SPELLCLOTH_HEAD = registerSimpleItemSupplier("spellcloth_head", () -> new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(ArmorMaterialsPM.SPELLCLOTH, ArmorType.HELMET).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(2)));
    public static final IRegistryItem<Item, Item> SPELLCLOTH_CHEST = registerSimpleItemSupplier("spellcloth_chest", () -> new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(ArmorMaterialsPM.SPELLCLOTH, ArmorType.CHESTPLATE).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(3)));
    public static final IRegistryItem<Item, Item> SPELLCLOTH_LEGS = registerSimpleItemSupplier("spellcloth_legs", () -> new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(ArmorMaterialsPM.SPELLCLOTH, ArmorType.LEGGINGS).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(3)));
    public static final IRegistryItem<Item, Item> SPELLCLOTH_FEET = registerSimpleItemSupplier("spellcloth_feet", () -> new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(ArmorMaterialsPM.SPELLCLOTH, ArmorType.BOOTS).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(2)));
    public static final IRegistryItem<Item, Item> HEXWEAVE_HEAD = registerSimpleItemSupplier("hexweave_head", () -> new Item.Properties().rarity(Rarity.RARE).humanoidArmor(ArmorMaterialsPM.HEXWEAVE, ArmorType.HELMET).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(3)));
    public static final IRegistryItem<Item, Item> HEXWEAVE_CHEST = registerSimpleItemSupplier("hexweave_chest", () -> new Item.Properties().rarity(Rarity.RARE).humanoidArmor(ArmorMaterialsPM.HEXWEAVE, ArmorType.CHESTPLATE).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(5)));
    public static final IRegistryItem<Item, Item> HEXWEAVE_LEGS = registerSimpleItemSupplier("hexweave_legs", () -> new Item.Properties().rarity(Rarity.RARE).humanoidArmor(ArmorMaterialsPM.HEXWEAVE, ArmorType.LEGGINGS).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(4)));
    public static final IRegistryItem<Item, Item> HEXWEAVE_FEET = registerSimpleItemSupplier("hexweave_feet", () -> new Item.Properties().rarity(Rarity.RARE).humanoidArmor(ArmorMaterialsPM.HEXWEAVE, ArmorType.BOOTS).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(3)));
    public static final IRegistryItem<Item, Item> SAINTSWOOL_HEAD = registerSimpleItemSupplier("saintswool_head", () -> new Item.Properties().rarity(Rarity.EPIC).humanoidArmor(ArmorMaterialsPM.SAINTSWOOL, ArmorType.HELMET).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(4)));
    public static final IRegistryItem<Item, Item> SAINTSWOOL_CHEST = registerSimpleItemSupplier("saintswool_chest", () -> new Item.Properties().rarity(Rarity.EPIC).humanoidArmor(ArmorMaterialsPM.SAINTSWOOL, ArmorType.CHESTPLATE).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(6)));
    public static final IRegistryItem<Item, Item> SAINTSWOOL_LEGS = registerSimpleItemSupplier("saintswool_legs", () -> new Item.Properties().rarity(Rarity.EPIC).humanoidArmor(ArmorMaterialsPM.SAINTSWOOL, ArmorType.LEGGINGS).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(6)));
    public static final IRegistryItem<Item, Item> SAINTSWOOL_FEET = registerSimpleItemSupplier("saintswool_feet", () -> new Item.Properties().rarity(Rarity.EPIC).humanoidArmor(ArmorMaterialsPM.SAINTSWOOL, ArmorType.BOOTS).component(DataComponentsPM.MANA_DISCOUNT.get(), new ManaDiscountDataComponent(4)));
    public static final IRegistryItem<Item, Item> PRIMALITE_HEAD = registerSimpleItemSupplier("primalite_head", () -> new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(ArmorMaterialsPM.PRIMALITE, ArmorType.HELMET));
    public static final IRegistryItem<Item, Item> PRIMALITE_CHEST = registerSimpleItemSupplier("primalite_chest", () -> new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(ArmorMaterialsPM.PRIMALITE, ArmorType.CHESTPLATE));
    public static final IRegistryItem<Item, Item> PRIMALITE_LEGS = registerSimpleItemSupplier("primalite_legs", () -> new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(ArmorMaterialsPM.PRIMALITE, ArmorType.LEGGINGS));
    public static final IRegistryItem<Item, Item> PRIMALITE_FEET = registerSimpleItemSupplier("primalite_feet", () -> new Item.Properties().rarity(Rarity.UNCOMMON).humanoidArmor(ArmorMaterialsPM.PRIMALITE, ArmorType.BOOTS));
    public static final IRegistryItem<Item, Item> HEXIUM_HEAD = registerSimpleItemSupplier("hexium_head", () -> new Item.Properties().rarity(Rarity.RARE).humanoidArmor(ArmorMaterialsPM.HEXIUM, ArmorType.HELMET));
    public static final IRegistryItem<Item, Item> HEXIUM_CHEST = registerSimpleItemSupplier("hexium_chest", () -> new Item.Properties().rarity(Rarity.RARE).humanoidArmor(ArmorMaterialsPM.HEXIUM, ArmorType.CHESTPLATE));
    public static final IRegistryItem<Item, Item> HEXIUM_LEGS = registerSimpleItemSupplier("hexium_legs", () -> new Item.Properties().rarity(Rarity.RARE).humanoidArmor(ArmorMaterialsPM.HEXIUM, ArmorType.LEGGINGS));
    public static final IRegistryItem<Item, Item> HEXIUM_FEET = registerSimpleItemSupplier("hexium_feet", () -> new Item.Properties().rarity(Rarity.RARE).humanoidArmor(ArmorMaterialsPM.HEXIUM, ArmorType.BOOTS));
    public static final IRegistryItem<Item, Item> HALLOWSTEEL_HEAD = registerSimpleItemSupplier("hallowsteel_head", () -> new Item.Properties().rarity(Rarity.EPIC).humanoidArmor(ArmorMaterialsPM.HALLOWSTEEL, ArmorType.HELMET));
    public static final IRegistryItem<Item, Item> HALLOWSTEEL_CHEST = registerSimpleItemSupplier("hallowsteel_chest", () -> new Item.Properties().rarity(Rarity.EPIC).humanoidArmor(ArmorMaterialsPM.HALLOWSTEEL, ArmorType.CHESTPLATE));
    public static final IRegistryItem<Item, Item> HALLOWSTEEL_LEGS = registerSimpleItemSupplier("hallowsteel_legs", () -> new Item.Properties().rarity(Rarity.EPIC).humanoidArmor(ArmorMaterialsPM.HALLOWSTEEL, ArmorType.LEGGINGS));
    public static final IRegistryItem<Item, Item> HALLOWSTEEL_FEET = registerSimpleItemSupplier("hallowsteel_feet", () -> new Item.Properties().rarity(Rarity.EPIC).humanoidArmor(ArmorMaterialsPM.HALLOWSTEEL, ArmorType.BOOTS));

    // Register miscellaneous items
    public static final IRegistryItem<Item, ArcanometerItem> ARCANOMETER = registerSupplier("arcanometer", Services.ITEM_PROTOTYPES.arcanometer(), () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, Item> MAGNIFYING_GLASS = registerSimpleItemSupplier("magnifying_glass");
    public static final IRegistryItem<Item, Item> ALCHEMICAL_WASTE = registerSimpleItemSupplier("alchemical_waste");
    public static final IRegistryItem<Item, Item> BLOODY_FLESH = registerSimpleItemSupplier("bloody_flesh", () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.BLOODY_FLESH).component(DataComponentsPM.RESEARCH_DISCOVERY.get(), new ResearchDiscoveryDataComponent(ResearchEntries.DISCOVER_BLOOD, Component.translatable("event.primalmagick.discover_source.blood").withStyle(ChatFormatting.GREEN), true)).component(DataComponentsPM.STYLED_ITEM_LORE.get(), new StyledItemLore(List.of(Component.translatable("item.primalmagick.bloody_flesh.tooltip.1"), Component.translatable("item.primalmagick.bloody_flesh.tooltip.2")), Style.EMPTY.withColor(Sources.BLOOD.getChatColor()).withItalic(true))));
    public static final IRegistryItem<Item, Item> HALLOWED_ORB = registerSimpleItemSupplier("hallowed_orb", () -> new Item.Properties().rarity(Rarity.RARE).component(DataComponentsPM.STYLED_ITEM_LORE.get(), new StyledItemLore(List.of(Component.translatable("item.primalmagick.hallowed_orb.tooltip.1"), Component.translatable("item.primalmagick.hallowed_orb.tooltip.2")), Style.EMPTY.withColor(ChatFormatting.WHITE).withItalic(true))));
    public static final IRegistryItem<Item, Item> HEARTWOOD = registerSimpleItemSupplier("heartwood");
    public static final IRegistryItem<Item, Item> ENCHANTED_INK = registerSimpleItemSupplier("enchanted_ink");
    public static final IRegistryItem<Item, Item> ENCHANTED_INK_AND_QUILL = registerSupplier("enchanted_ink_and_quill", EnchantedInkAndQuillItem::new, () -> new Item.Properties().durability(63));
    public static final IRegistryItem<Item, SeascribePenItem> SEASCRIBE_PEN = registerSupplier("seascribe_pen", SeascribePenItem::new);
    public static final IRegistryItem<Item, Item> ROCK_SALT = registerSimpleItemSupplier("rock_salt");
    public static final IRegistryItem<Item, Item> EARTHSHATTER_HAMMER = registerSupplier("earthshatter_hammer", Services.ITEM_PROTOTYPES.earthshatterHammer(), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, Item> MANA_PRISM = registerSimpleItemSupplier("mana_prism");
    public static final IRegistryItem<Item, Item> TALLOW = registerSimpleItemSupplier("tallow");
    public static final IRegistryItem<Item, Item> BEESWAX = registerSupplier("beeswax", HoneycombItem::new);
    public static final IRegistryItem<Item, Item> MANA_SALTS = registerSimpleItemSupplier("mana_salts");
    public static final IRegistryItem<Item, ManafruitItem> MANAFRUIT = registerSupplier("manafruit", props -> new ManafruitItem(0, props), () -> new Item.Properties().food(new FoodProperties.Builder().nutrition(8).saturationModifier(0.8F).build()));
    public static final IRegistryItem<Item, Item> INCENSE_STICK = registerSimpleItemSupplier("incense_stick");
    public static final IRegistryItem<Item, Item> SOUL_GEM = registerSimpleItemSupplier("soul_gem");
    public static final IRegistryItem<Item, Item> SOUL_GEM_SLIVER = registerSimpleItemSupplier("soul_gem_sliver");
    public static final IRegistryItem<Item, Item> SPELLCLOTH = registerSimpleItemSupplier("spellcloth");
    public static final IRegistryItem<Item, Item> HEXWEAVE = registerSimpleItemSupplier("hexweave");
    public static final IRegistryItem<Item, Item> SAINTSWOOL = registerSimpleItemSupplier("saintswool");
    public static final IRegistryItem<Item, Item> MAGITECH_PARTS_BASIC = registerSimpleItemSupplier("magitech_parts_basic");
    public static final IRegistryItem<Item, Item> MAGITECH_PARTS_ENCHANTED = registerSimpleItemSupplier("magitech_parts_enchanted");
    public static final IRegistryItem<Item, Item> MAGITECH_PARTS_FORBIDDEN = registerSimpleItemSupplier("magitech_parts_forbidden");
    public static final IRegistryItem<Item, Item> MAGITECH_PARTS_HEAVENLY = registerSimpleItemSupplier("magitech_parts_heavenly");
    public static final IRegistryItem<Item, FlyingCarpetItem> FLYING_CARPET = registerSupplier("flying_carpet", FlyingCarpetItem::new, () -> new Item.Properties().stacksTo(1).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DreamVisionTalismanItem> DREAM_VISION_TALISMAN = registerSupplier("dream_vision_talisman", DreamVisionTalismanItem::new, () -> new Item.Properties().durability(64));
    public static final IRegistryItem<Item, IgnyxItem> IGNYX = registerSupplier("ignyx", Services.ITEM_PROTOTYPES.ignyx());
    public static final IRegistryItem<Item, DowsingRodItem> DOWSING_ROD = registerSupplier("dowsing_rod", DowsingRodItem::new, () -> new Item.Properties().stacksTo(1).durability(63));
    public static final IRegistryItem<Item, Item> FOUR_LEAF_CLOVER = registerSimpleItemSupplier("four_leaf_clover");
    public static final IRegistryItem<Item, RecallStoneItem> RECALL_STONE = registerSupplier("recall_stone", RecallStoneItem::new);
    public static final IRegistryItem<Item, SmithingTemplateItem> RUNIC_ARMOR_TRIM_SMITHING_TEMPLATE = registerSupplier("runic_armor_trim_smithing_template", TrimPatternsPM::createRunicArmorTrimTemplate, () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, WardingModuleItem> BASIC_WARDING_MODULE = registerSupplier("warding_module_basic", props -> new WardingModuleItem(DeviceTier.ENCHANTED, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, WardingModuleItem> GREATER_WARDING_MODULE = registerSupplier("warding_module_greater", props -> new WardingModuleItem(DeviceTier.FORBIDDEN, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, WardingModuleItem> SUPREME_WARDING_MODULE = registerSupplier("warding_module_supreme", props -> new WardingModuleItem(DeviceTier.HEAVENLY, props), () -> new Item.Properties().rarity(Rarity.EPIC));

    // Register knowledge items
    public static final IRegistryItem<Item, Item> OBSERVATION_NOTES = registerSimpleItemSupplier("observation_notes", () -> new Item.Properties().component(DataComponentsPM.KNOWLEDGE_GAIN.get(), new KnowledgeGainDataComponent(KnowledgeType.OBSERVATION)).component(DataComponents.CONSUMABLE, ConsumablesPM.DEFAULT_TOME).component(DataComponentsPM.STYLED_ITEM_LORE.get(), new StyledItemLore(List.of(Component.translatable("item.primalmagick.observation_notes.tooltip")), Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))));
    public static final IRegistryItem<Item, Item> THEORY_NOTES = registerSimpleItemSupplier("theory_notes", () -> new Item.Properties().rarity(Rarity.UNCOMMON).component(DataComponentsPM.KNOWLEDGE_GAIN.get(), new KnowledgeGainDataComponent(KnowledgeType.THEORY)).component(DataComponents.CONSUMABLE, ConsumablesPM.DEFAULT_TOME).component(DataComponentsPM.STYLED_ITEM_LORE.get(), new StyledItemLore(List.of(Component.translatable("item.primalmagick.theory_notes.tooltip")), Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))));
    public static final IRegistryItem<Item, Item> MYSTICAL_RELIC = registerSimpleItemSupplier("mystical_relic", () -> new Item.Properties().rarity(Rarity.UNCOMMON).component(DataComponentsPM.KNOWLEDGE_GAIN.get(), new KnowledgeGainDataComponent(KnowledgeType.THEORY)).component(DataComponents.CONSUMABLE, ConsumablesPM.DEFAULT_TOME).component(DataComponentsPM.STYLED_ITEM_LORE.get(), new StyledItemLore(List.of(Component.translatable("item.primalmagick.mystical_relic.tooltip")), Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))));
    public static final IRegistryItem<Item, Item> MYSTICAL_RELIC_FRAGMENT = registerSimpleItemSupplier("mystical_relic_fragment");
    public static final IRegistryItem<Item, Item> BLOOD_NOTES = registerSimpleItemSupplier("blood_notes", () -> new Item.Properties().rarity(Rarity.UNCOMMON).component(DataComponentsPM.RESEARCH_DISCOVERY.get(), new ResearchDiscoveryDataComponent(Sources.BLOOD)).component(DataComponents.CONSUMABLE, ConsumablesPM.DEFAULT_TOME).component(DataComponentsPM.STYLED_ITEM_LORE.get(), new StyledItemLore(List.of(Component.translatable("item.primalmagick.blood_notes.tooltip")), Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))));
    public static final IRegistryItem<Item, Item> INFERNAL_NOTES = registerSimpleItemSupplier("infernal_notes", () -> new Item.Properties().rarity(Rarity.UNCOMMON).component(DataComponentsPM.RESEARCH_DISCOVERY.get(), new ResearchDiscoveryDataComponent(Sources.INFERNAL)).component(DataComponents.CONSUMABLE, ConsumablesPM.DEFAULT_TOME).component(DataComponentsPM.STYLED_ITEM_LORE.get(), new StyledItemLore(List.of(Component.translatable("item.primalmagick.infernal_notes.tooltip")), Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))));
    public static final IRegistryItem<Item, Item> VOID_NOTES = registerSimpleItemSupplier("void_notes", () -> new Item.Properties().rarity(Rarity.UNCOMMON).component(DataComponentsPM.RESEARCH_DISCOVERY.get(), new ResearchDiscoveryDataComponent(Sources.VOID)).component(DataComponents.CONSUMABLE, ConsumablesPM.DEFAULT_TOME).component(DataComponentsPM.STYLED_ITEM_LORE.get(), new StyledItemLore(List.of(Component.translatable("item.primalmagick.void_notes.tooltip")), Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))));
    public static final IRegistryItem<Item, Item> SHEEP_TOME = registerSimpleItemSupplier("sheep_tome", () -> new Item.Properties().rarity(Rarity.UNCOMMON).component(DataComponentsPM.RESEARCH_DISCOVERY.get(), new ResearchDiscoveryDataComponent(ResearchEntries.SPELL_PAYLOAD_POLYMORPH_SHEEP)).component(DataComponents.CONSUMABLE, ConsumablesPM.DEFAULT_TOME).component(DataComponentsPM.STYLED_ITEM_LORE.get(), new StyledItemLore(List.of(Component.translatable("tooltip.primalmagick.research_item")), Style.EMPTY.withColor(ChatFormatting.GRAY).withItalic(true))));
    public static final IRegistryItem<Item, WhiteboardItem> WHITEBOARD = registerSupplier("whiteboard", WhiteboardItem::new, () -> new Item.Properties().stacksTo(1).component(DataComponentsPM.WHITEBOARD.get(), WhiteboardDataComponent.EMPTY));

    // Register dust essence items
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_DUST_EARTH = registerSupplier("essence_dust_earth", props -> new EssenceItem(EssenceType.DUST, Sources.EARTH, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_DUST_SEA = registerSupplier("essence_dust_sea", props -> new EssenceItem(EssenceType.DUST, Sources.SEA, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_DUST_SKY = registerSupplier("essence_dust_sky", props -> new EssenceItem(EssenceType.DUST, Sources.SKY, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_DUST_SUN = registerSupplier("essence_dust_sun", props -> new EssenceItem(EssenceType.DUST, Sources.SUN, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_DUST_MOON = registerSupplier("essence_dust_moon", props -> new EssenceItem(EssenceType.DUST, Sources.MOON, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_DUST_BLOOD = registerSupplier("essence_dust_blood", props -> new EssenceItem(EssenceType.DUST, Sources.BLOOD, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_DUST_INFERNAL = registerSupplier("essence_dust_infernal", props -> new EssenceItem(EssenceType.DUST, Sources.INFERNAL, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_DUST_VOID = registerSupplier("essence_dust_void", props -> new EssenceItem(EssenceType.DUST, Sources.VOID, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_DUST_HALLOWED = registerSupplier("essence_dust_hallowed", props -> new EssenceItem(EssenceType.DUST, Sources.HALLOWED, props));

    // Register shard essence items
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_SHARD_EARTH = registerSupplier("essence_shard_earth", props -> new EssenceItem(EssenceType.SHARD, Sources.EARTH, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_SHARD_SEA = registerSupplier("essence_shard_sea", props -> new EssenceItem(EssenceType.SHARD, Sources.SEA, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_SHARD_SKY = registerSupplier("essence_shard_sky", props -> new EssenceItem(EssenceType.SHARD, Sources.SKY, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_SHARD_SUN = registerSupplier("essence_shard_sun", props -> new EssenceItem(EssenceType.SHARD, Sources.SUN, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_SHARD_MOON = registerSupplier("essence_shard_moon", props -> new EssenceItem(EssenceType.SHARD, Sources.MOON, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_SHARD_BLOOD = registerSupplier("essence_shard_blood", props -> new EssenceItem(EssenceType.SHARD, Sources.BLOOD, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_SHARD_INFERNAL = registerSupplier("essence_shard_infernal", props -> new EssenceItem(EssenceType.SHARD, Sources.INFERNAL, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_SHARD_VOID = registerSupplier("essence_shard_void", props -> new EssenceItem(EssenceType.SHARD, Sources.VOID, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_SHARD_HALLOWED = registerSupplier("essence_shard_hallowed", props -> new EssenceItem(EssenceType.SHARD, Sources.HALLOWED, props));

    // Register crystal essence items
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CRYSTAL_EARTH = registerSupplier("essence_crystal_earth", props -> new EssenceItem(EssenceType.CRYSTAL, Sources.EARTH, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CRYSTAL_SEA = registerSupplier("essence_crystal_sea", props -> new EssenceItem(EssenceType.CRYSTAL, Sources.SEA, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CRYSTAL_SKY = registerSupplier("essence_crystal_sky", props -> new EssenceItem(EssenceType.CRYSTAL, Sources.SKY, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CRYSTAL_SUN = registerSupplier("essence_crystal_sun", props -> new EssenceItem(EssenceType.CRYSTAL, Sources.SUN, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CRYSTAL_MOON = registerSupplier("essence_crystal_moon", props -> new EssenceItem(EssenceType.CRYSTAL, Sources.MOON, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CRYSTAL_BLOOD = registerSupplier("essence_crystal_blood", props -> new EssenceItem(EssenceType.CRYSTAL, Sources.BLOOD, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CRYSTAL_INFERNAL = registerSupplier("essence_crystal_infernal", props -> new EssenceItem(EssenceType.CRYSTAL, Sources.INFERNAL, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CRYSTAL_VOID = registerSupplier("essence_crystal_void", props -> new EssenceItem(EssenceType.CRYSTAL, Sources.VOID, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CRYSTAL_HALLOWED = registerSupplier("essence_crystal_hallowed", props -> new EssenceItem(EssenceType.CRYSTAL, Sources.HALLOWED, props));

    // Register cluster essence items
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CLUSTER_EARTH = registerSupplier("essence_cluster_earth", props -> new EssenceItem(EssenceType.CLUSTER, Sources.EARTH, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CLUSTER_SEA = registerSupplier("essence_cluster_sea", props -> new EssenceItem(EssenceType.CLUSTER, Sources.SEA, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CLUSTER_SKY = registerSupplier("essence_cluster_sky", props -> new EssenceItem(EssenceType.CLUSTER, Sources.SKY, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CLUSTER_SUN = registerSupplier("essence_cluster_sun", props -> new EssenceItem(EssenceType.CLUSTER, Sources.SUN, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CLUSTER_MOON = registerSupplier("essence_cluster_moon", props -> new EssenceItem(EssenceType.CLUSTER, Sources.MOON, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CLUSTER_BLOOD = registerSupplier("essence_cluster_blood", props -> new EssenceItem(EssenceType.CLUSTER, Sources.BLOOD, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CLUSTER_INFERNAL = registerSupplier("essence_cluster_infernal", props -> new EssenceItem(EssenceType.CLUSTER, Sources.INFERNAL, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CLUSTER_VOID = registerSupplier("essence_cluster_void", props -> new EssenceItem(EssenceType.CLUSTER, Sources.VOID, props));
    public static final IRegistryItem<Item, EssenceItem> ESSENCE_CLUSTER_HALLOWED = registerSupplier("essence_cluster_hallowed", props -> new EssenceItem(EssenceType.CLUSTER, Sources.HALLOWED, props));

    // Register rune items
    public static final IRegistryItem<Item, Item> RUNE_UNATTUNED = registerSimpleItemSupplier("rune_unattuned");
    public static final IRegistryItem<Item, RuneItem> RUNE_EARTH = registerSupplier("rune_earth", props -> new RuneItem(Rune.EARTH, props), () -> new Item.Properties().trimMaterial(TrimMaterialsPM.RUNE_EARTH));
    public static final IRegistryItem<Item, RuneItem> RUNE_SEA = registerSupplier("rune_sea", props -> new RuneItem(Rune.SEA, props), () -> new Item.Properties().trimMaterial(TrimMaterialsPM.RUNE_SEA));
    public static final IRegistryItem<Item, RuneItem> RUNE_SKY = registerSupplier("rune_sky", props -> new RuneItem(Rune.SKY, props), () -> new Item.Properties().trimMaterial(TrimMaterialsPM.RUNE_SKY));
    public static final IRegistryItem<Item, RuneItem> RUNE_SUN = registerSupplier("rune_sun", props -> new RuneItem(Rune.SUN, props), () -> new Item.Properties().trimMaterial(TrimMaterialsPM.RUNE_SUN));
    public static final IRegistryItem<Item, RuneItem> RUNE_MOON = registerSupplier("rune_moon", props -> new RuneItem(Rune.MOON, props), () -> new Item.Properties().trimMaterial(TrimMaterialsPM.RUNE_MOON));
    public static final IRegistryItem<Item, RuneItem> RUNE_BLOOD = registerSupplier("rune_blood", props -> new RuneItem(Rune.BLOOD, props), () -> new Item.Properties().trimMaterial(TrimMaterialsPM.RUNE_BLOOD));
    public static final IRegistryItem<Item, RuneItem> RUNE_INFERNAL = registerSupplier("rune_infernal", props -> new RuneItem(Rune.INFERNAL, props), () -> new Item.Properties().trimMaterial(TrimMaterialsPM.RUNE_INFERNAL));
    public static final IRegistryItem<Item, RuneItem> RUNE_VOID = registerSupplier("rune_void", props -> new RuneItem(Rune.VOID, props), () -> new Item.Properties().trimMaterial(TrimMaterialsPM.RUNE_VOID));
    public static final IRegistryItem<Item, RuneItem> RUNE_HALLOWED = registerSupplier("rune_hallowed", props -> new RuneItem(Rune.HALLOWED, props), () -> new Item.Properties().trimMaterial(TrimMaterialsPM.RUNE_HALLOWED));
    public static final IRegistryItem<Item, RuneItem> RUNE_ABSORB = registerSupplier("rune_absorb", props -> new RuneItem(Rune.ABSORB, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_DISPEL = registerSupplier("rune_dispel", props -> new RuneItem(Rune.DISPEL, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_PROJECT = registerSupplier("rune_project", props -> new RuneItem(Rune.PROJECT, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_PROTECT = registerSupplier("rune_protect", props -> new RuneItem(Rune.PROTECT, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_SUMMON = registerSupplier("rune_summon", props -> new RuneItem(Rune.SUMMON, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_AREA = registerSupplier("rune_area", props -> new RuneItem(Rune.AREA, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_CREATURE = registerSupplier("rune_creature", props -> new RuneItem(Rune.CREATURE, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_ITEM = registerSupplier("rune_item", props -> new RuneItem(Rune.ITEM, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_SELF = registerSupplier("rune_self", props -> new RuneItem(Rune.SELF, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_INSIGHT = registerSupplier("rune_insight", props -> new RuneItem(Rune.INSIGHT, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_POWER = registerSupplier("rune_power", props -> new RuneItem(Rune.POWER, props));
    public static final IRegistryItem<Item, RuneItem> RUNE_GRACE = registerSupplier("rune_grace", props -> new RuneItem(Rune.GRACE, props));

    // Register ambrosia items
    public static final IRegistryItem<Item, AmbrosiaItem> BASIC_EARTH_AMBROSIA = registerSupplier("ambrosia_basic_earth", props -> new AmbrosiaItem(Sources.EARTH, AmbrosiaItem.Type.BASIC, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> BASIC_SEA_AMBROSIA = registerSupplier("ambrosia_basic_sea", props -> new AmbrosiaItem(Sources.SEA, AmbrosiaItem.Type.BASIC, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> BASIC_SKY_AMBROSIA = registerSupplier("ambrosia_basic_sky", props -> new AmbrosiaItem(Sources.SKY, AmbrosiaItem.Type.BASIC, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> BASIC_SUN_AMBROSIA = registerSupplier("ambrosia_basic_sun", props -> new AmbrosiaItem(Sources.SUN, AmbrosiaItem.Type.BASIC, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> BASIC_MOON_AMBROSIA = registerSupplier("ambrosia_basic_moon", props -> new AmbrosiaItem(Sources.MOON, AmbrosiaItem.Type.BASIC, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> BASIC_BLOOD_AMBROSIA = registerSupplier("ambrosia_basic_blood", props -> new AmbrosiaItem(Sources.BLOOD, AmbrosiaItem.Type.BASIC, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> BASIC_INFERNAL_AMBROSIA = registerSupplier("ambrosia_basic_infernal", props -> new AmbrosiaItem(Sources.INFERNAL, AmbrosiaItem.Type.BASIC, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> BASIC_VOID_AMBROSIA = registerSupplier("ambrosia_basic_void", props -> new AmbrosiaItem(Sources.VOID, AmbrosiaItem.Type.BASIC, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> BASIC_HALLOWED_AMBROSIA = registerSupplier("ambrosia_basic_hallowed", props -> new AmbrosiaItem(Sources.HALLOWED, AmbrosiaItem.Type.BASIC, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> GREATER_EARTH_AMBROSIA = registerSupplier("ambrosia_greater_earth", props -> new AmbrosiaItem(Sources.EARTH, AmbrosiaItem.Type.GREATER, props), () -> new Item.Properties().rarity(Rarity.RARE).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> GREATER_SEA_AMBROSIA = registerSupplier("ambrosia_greater_sea", props -> new AmbrosiaItem(Sources.SEA, AmbrosiaItem.Type.GREATER, props), () -> new Item.Properties().rarity(Rarity.RARE).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> GREATER_SKY_AMBROSIA = registerSupplier("ambrosia_greater_sky", props -> new AmbrosiaItem(Sources.SKY, AmbrosiaItem.Type.GREATER, props), () -> new Item.Properties().rarity(Rarity.RARE).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> GREATER_SUN_AMBROSIA = registerSupplier("ambrosia_greater_sun", props -> new AmbrosiaItem(Sources.SUN, AmbrosiaItem.Type.GREATER, props), () -> new Item.Properties().rarity(Rarity.RARE).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> GREATER_MOON_AMBROSIA = registerSupplier("ambrosia_greater_moon", props -> new AmbrosiaItem(Sources.MOON, AmbrosiaItem.Type.GREATER, props), () -> new Item.Properties().rarity(Rarity.RARE).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> GREATER_BLOOD_AMBROSIA = registerSupplier("ambrosia_greater_blood", props -> new AmbrosiaItem(Sources.BLOOD, AmbrosiaItem.Type.GREATER, props), () -> new Item.Properties().rarity(Rarity.RARE).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> GREATER_INFERNAL_AMBROSIA = registerSupplier("ambrosia_greater_infernal", props -> new AmbrosiaItem(Sources.INFERNAL, AmbrosiaItem.Type.GREATER, props), () -> new Item.Properties().rarity(Rarity.RARE).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> GREATER_VOID_AMBROSIA = registerSupplier("ambrosia_greater_void", props -> new AmbrosiaItem(Sources.VOID, AmbrosiaItem.Type.GREATER, props), () -> new Item.Properties().rarity(Rarity.RARE).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> GREATER_HALLOWED_AMBROSIA = registerSupplier("ambrosia_greater_hallowed", props -> new AmbrosiaItem(Sources.HALLOWED, AmbrosiaItem.Type.GREATER, props), () -> new Item.Properties().rarity(Rarity.RARE).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> SUPREME_EARTH_AMBROSIA = registerSupplier("ambrosia_supreme_earth", props -> new AmbrosiaItem(Sources.EARTH, AmbrosiaItem.Type.SUPREME, props), () -> new Item.Properties().rarity(Rarity.EPIC).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> SUPREME_SEA_AMBROSIA = registerSupplier("ambrosia_supreme_sea", props -> new AmbrosiaItem(Sources.SEA, AmbrosiaItem.Type.SUPREME, props), () -> new Item.Properties().rarity(Rarity.EPIC).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> SUPREME_SKY_AMBROSIA = registerSupplier("ambrosia_supreme_sky", props -> new AmbrosiaItem(Sources.SKY, AmbrosiaItem.Type.SUPREME, props), () -> new Item.Properties().rarity(Rarity.EPIC).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> SUPREME_SUN_AMBROSIA = registerSupplier("ambrosia_supreme_sun", props -> new AmbrosiaItem(Sources.SUN, AmbrosiaItem.Type.SUPREME, props), () -> new Item.Properties().rarity(Rarity.EPIC).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> SUPREME_MOON_AMBROSIA = registerSupplier("ambrosia_supreme_moon", props -> new AmbrosiaItem(Sources.MOON, AmbrosiaItem.Type.SUPREME, props), () -> new Item.Properties().rarity(Rarity.EPIC).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> SUPREME_BLOOD_AMBROSIA = registerSupplier("ambrosia_supreme_blood", props -> new AmbrosiaItem(Sources.BLOOD, AmbrosiaItem.Type.SUPREME, props), () -> new Item.Properties().rarity(Rarity.EPIC).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> SUPREME_INFERNAL_AMBROSIA = registerSupplier("ambrosia_supreme_infernal", props -> new AmbrosiaItem(Sources.INFERNAL, AmbrosiaItem.Type.SUPREME, props), () -> new Item.Properties().rarity(Rarity.EPIC).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> SUPREME_VOID_AMBROSIA = registerSupplier("ambrosia_supreme_void", props -> new AmbrosiaItem(Sources.VOID, AmbrosiaItem.Type.SUPREME, props), () -> new Item.Properties().rarity(Rarity.EPIC).food(FoodsPM.AMBROSIA));
    public static final IRegistryItem<Item, AmbrosiaItem> SUPREME_HALLOWED_AMBROSIA = registerSupplier("ambrosia_supreme_hallowed", props -> new AmbrosiaItem(Sources.HALLOWED, AmbrosiaItem.Type.SUPREME, props), () -> new Item.Properties().rarity(Rarity.EPIC).food(FoodsPM.AMBROSIA));

    // Register attunement shackle items
    public static final IRegistryItem<Item, AttunementShacklesItem> ATTUNEMENT_SHACKLES_EARTH = registerSupplier("attunement_shackles_earth", props -> new AttunementShacklesItem(Sources.EARTH, props));
    public static final IRegistryItem<Item, AttunementShacklesItem> ATTUNEMENT_SHACKLES_SEA = registerSupplier("attunement_shackles_sea", props -> new AttunementShacklesItem(Sources.SEA, props));
    public static final IRegistryItem<Item, AttunementShacklesItem> ATTUNEMENT_SHACKLES_SKY = registerSupplier("attunement_shackles_sky", props -> new AttunementShacklesItem(Sources.SKY, props));
    public static final IRegistryItem<Item, AttunementShacklesItem> ATTUNEMENT_SHACKLES_SUN = registerSupplier("attunement_shackles_sun", props -> new AttunementShacklesItem(Sources.SUN, props));
    public static final IRegistryItem<Item, AttunementShacklesItem> ATTUNEMENT_SHACKLES_MOON = registerSupplier("attunement_shackles_moon", props -> new AttunementShacklesItem(Sources.MOON, props));
    public static final IRegistryItem<Item, AttunementShacklesItem> ATTUNEMENT_SHACKLES_BLOOD = registerSupplier("attunement_shackles_blood", props -> new AttunementShacklesItem(Sources.BLOOD, props));
    public static final IRegistryItem<Item, AttunementShacklesItem> ATTUNEMENT_SHACKLES_INFERNAL = registerSupplier("attunement_shackles_infernal", props -> new AttunementShacklesItem(Sources.INFERNAL, props));
    public static final IRegistryItem<Item, AttunementShacklesItem> ATTUNEMENT_SHACKLES_VOID = registerSupplier("attunement_shackles_void", props -> new AttunementShacklesItem(Sources.VOID, props));
    public static final IRegistryItem<Item, AttunementShacklesItem> ATTUNEMENT_SHACKLES_HALLOWED = registerSupplier("attunement_shackles_hallowed", props -> new AttunementShacklesItem(Sources.HALLOWED, props));

    // Register humming artifact items
    public static final IRegistryItem<Item, Item> HUMMING_ARTIFACT_UNATTUNED = registerSimpleItemSupplier("humming_artifact_unattuned", () -> new Item.Properties().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, HummingArtifactItem> HUMMING_ARTIFACT_EARTH = registerSupplier("humming_artifact_earth", props -> new HummingArtifactItem(Sources.EARTH, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HummingArtifactItem> HUMMING_ARTIFACT_SEA = registerSupplier("humming_artifact_sea", props -> new HummingArtifactItem(Sources.SEA, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HummingArtifactItem> HUMMING_ARTIFACT_SKY = registerSupplier("humming_artifact_sky", props -> new HummingArtifactItem(Sources.SKY, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HummingArtifactItem> HUMMING_ARTIFACT_SUN = registerSupplier("humming_artifact_sun", props -> new HummingArtifactItem(Sources.SUN, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HummingArtifactItem> HUMMING_ARTIFACT_MOON = registerSupplier("humming_artifact_moon", props -> new HummingArtifactItem(Sources.MOON, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HummingArtifactItem> HUMMING_ARTIFACT_BLOOD = registerSupplier("humming_artifact_blood", props -> new HummingArtifactItem(Sources.BLOOD, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HummingArtifactItem> HUMMING_ARTIFACT_INFERNAL = registerSupplier("humming_artifact_infernal", props -> new HummingArtifactItem(Sources.INFERNAL, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HummingArtifactItem> HUMMING_ARTIFACT_VOID = registerSupplier("humming_artifact_void", props -> new HummingArtifactItem(Sources.VOID, props), () -> new Item.Properties().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, HummingArtifactItem> HUMMING_ARTIFACT_HALLOWED = registerSupplier("humming_artifact_hallowed", props -> new HummingArtifactItem(Sources.HALLOWED, props), () -> new Item.Properties().rarity(Rarity.RARE));

    // Register sanguine core items
    public static final IRegistryItem<Item, Item> SANGUINE_CORE_BLANK = registerSimpleItemSupplier("sanguine_core_blank");
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ALLAY = registerSupplier("sanguine_core_allay", props -> new SanguineCoreItem(() -> EntityType.ALLAY, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ARMADILLO = registerSupplier("sanguine_core_armadillo", props -> new SanguineCoreItem(() -> EntityType.ARMADILLO, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_AXOLOTL = registerSupplier("sanguine_core_axolotl", props -> new SanguineCoreItem(() -> EntityType.AXOLOTL, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_BAT = registerSupplier("sanguine_core_bat", props -> new SanguineCoreItem(() -> EntityType.BAT, 1, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(63));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_BEE = registerSupplier("sanguine_core_bee", props -> new SanguineCoreItem(() -> EntityType.BEE, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_BLAZE = registerSupplier("sanguine_core_blaze", props -> new SanguineCoreItem(() -> EntityType.BLAZE, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_BOGGED = registerSupplier("sanguine_core_bogged", props -> new SanguineCoreItem(() -> EntityType.BOGGED, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_BREEZE = registerSupplier("sanguine_core_breeze", props -> new SanguineCoreItem(() -> EntityType.BREEZE, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_CAMEL = registerSupplier("sanguine_core_camel", props -> new SanguineCoreItem(() -> EntityType.CAMEL, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_CAT = registerSupplier("sanguine_core_cat", props -> new SanguineCoreItem(() -> EntityType.CAT, 1, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(63));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_CAVE_SPIDER = registerSupplier("sanguine_core_cave_spider", props -> new SanguineCoreItem(() -> EntityType.CAVE_SPIDER, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_CHICKEN = registerSupplier("sanguine_core_chicken", props -> new SanguineCoreItem(() -> EntityType.CHICKEN, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_COD = registerSupplier("sanguine_core_cod", props -> new SanguineCoreItem(() -> EntityType.COD, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_COW = registerSupplier("sanguine_core_cow", props -> new SanguineCoreItem(() -> EntityType.COW, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_CREEPER = registerSupplier("sanguine_core_creeper", props -> new SanguineCoreItem(() -> EntityType.CREEPER, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_DOLPHIN = registerSupplier("sanguine_core_dolphin", props -> new SanguineCoreItem(() -> EntityType.DOLPHIN, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_DONKEY = registerSupplier("sanguine_core_donkey", props -> new SanguineCoreItem(() -> EntityType.DONKEY, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_DROWNED = registerSupplier("sanguine_core_drowned", props -> new SanguineCoreItem(() -> EntityType.DROWNED, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ELDER_GUARDIAN = registerSupplier("sanguine_core_elder_guardian", props -> new SanguineCoreItem(() -> EntityType.ELDER_GUARDIAN, 16, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(3));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ENDERMAN = registerSupplier("sanguine_core_enderman", props -> new SanguineCoreItem(() -> EntityType.ENDERMAN, 8, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(7));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ENDERMITE = registerSupplier("sanguine_core_endermite", props -> new SanguineCoreItem(() -> EntityType.ENDERMITE, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_EVOKER = registerSupplier("sanguine_core_evoker", props -> new SanguineCoreItem(() -> EntityType.EVOKER, 16, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(3));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_FOX = registerSupplier("sanguine_core_fox", props -> new SanguineCoreItem(() -> EntityType.FOX, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_FROG = registerSupplier("sanguine_core_frog", props -> new SanguineCoreItem(() -> EntityType.FROG, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_GHAST = registerSupplier("sanguine_core_ghast", props -> new SanguineCoreItem(() -> EntityType.GHAST, 8, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(7));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_GLOW_SQUID = registerSupplier("sanguine_core_glow_squid", props -> new SanguineCoreItem(() -> EntityType.GLOW_SQUID, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_GOAT = registerSupplier("sanguine_core_goat", props -> new SanguineCoreItem(() -> EntityType.GOAT, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_GUARDIAN = registerSupplier("sanguine_core_guardian", props -> new SanguineCoreItem(() -> EntityType.GUARDIAN, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_HOGLIN = registerSupplier("sanguine_core_hoglin", props -> new SanguineCoreItem(() -> EntityType.HOGLIN, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_HORSE = registerSupplier("sanguine_core_horse", props -> new SanguineCoreItem(() -> EntityType.HORSE, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_HUSK = registerSupplier("sanguine_core_husk", props -> new SanguineCoreItem(() -> EntityType.HUSK, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_LLAMA = registerSupplier("sanguine_core_llama", props -> new SanguineCoreItem(() -> EntityType.LLAMA, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_MAGMA_CUBE = registerSupplier("sanguine_core_magma_cube", props -> new SanguineCoreItem(() -> EntityType.MAGMA_CUBE, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_MOOSHROOM = registerSupplier("sanguine_core_mooshroom", props -> new SanguineCoreItem(() -> EntityType.MOOSHROOM, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_OCELOT = registerSupplier("sanguine_core_ocelot", props -> new SanguineCoreItem(() -> EntityType.OCELOT, 1, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(63));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_PANDA = registerSupplier("sanguine_core_panda", props -> new SanguineCoreItem(() -> EntityType.PANDA, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_PARROT = registerSupplier("sanguine_core_parrot", props -> new SanguineCoreItem(() -> EntityType.PARROT, 1, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(63));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_PHANTOM = registerSupplier("sanguine_core_phantom", props -> new SanguineCoreItem(() -> EntityType.PHANTOM, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_PIG = registerSupplier("sanguine_core_pig", props -> new SanguineCoreItem(() -> EntityType.PIG, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_PIGLIN = registerSupplier("sanguine_core_piglin", props -> new SanguineCoreItem(() -> EntityType.PIGLIN, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_PIGLIN_BRUTE = registerSupplier("sanguine_core_piglin_brute", props -> new SanguineCoreItem(() -> EntityType.PIGLIN_BRUTE, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_PILLAGER = registerSupplier("sanguine_core_pillager", props -> new SanguineCoreItem(() -> EntityType.PILLAGER, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_POLAR_BEAR = registerSupplier("sanguine_core_polar_bear", props -> new SanguineCoreItem(() -> EntityType.POLAR_BEAR, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_PUFFERFISH = registerSupplier("sanguine_core_pufferfish", props -> new SanguineCoreItem(() -> EntityType.PUFFERFISH, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_RABBIT = registerSupplier("sanguine_core_rabbit", props -> new SanguineCoreItem(() -> EntityType.RABBIT, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_RAVAGER = registerSupplier("sanguine_core_ravager", props -> new SanguineCoreItem(() -> EntityType.RAVAGER, 8, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(7));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SALMON = registerSupplier("sanguine_core_salmon", props -> new SanguineCoreItem(() -> EntityType.SALMON, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SHEEP = registerSupplier("sanguine_core_sheep", props -> new SanguineCoreItem(() -> EntityType.SHEEP, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SHULKER = registerSupplier("sanguine_core_shulker", props -> new SanguineCoreItem(() -> EntityType.SHULKER, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SILVERFISH = registerSupplier("sanguine_core_silverfish", props -> new SanguineCoreItem(() -> EntityType.SILVERFISH, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SKELETON = registerSupplier("sanguine_core_skeleton", props -> new SanguineCoreItem(() -> EntityType.SKELETON, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SKELETON_HORSE = registerSupplier("sanguine_core_skeleton_horse", props -> new SanguineCoreItem(() -> EntityType.SKELETON_HORSE, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SLIME = registerSupplier("sanguine_core_slime", props -> new SanguineCoreItem(() -> EntityType.SLIME, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SNIFFER = registerSupplier("sanguine_core_sniffer", props -> new SanguineCoreItem(() -> EntityType.SNIFFER, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SPIDER = registerSupplier("sanguine_core_spider", props -> new SanguineCoreItem(() -> EntityType.SPIDER, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_SQUID = registerSupplier("sanguine_core_squid", props -> new SanguineCoreItem(() -> EntityType.SQUID, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_STRAY = registerSupplier("sanguine_core_stray", props -> new SanguineCoreItem(() -> EntityType.STRAY, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_STRIDER = registerSupplier("sanguine_core_strider", props -> new SanguineCoreItem(() -> EntityType.STRIDER, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_TROPICAL_FISH = registerSupplier("sanguine_core_tropical_fish", props -> new SanguineCoreItem(() -> EntityType.TROPICAL_FISH, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_TURTLE = registerSupplier("sanguine_core_turtle", props -> new SanguineCoreItem(() -> EntityType.TURTLE, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_VEX = registerSupplier("sanguine_core_vex", props -> new SanguineCoreItem(() -> EntityType.VEX, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_VILLAGER = registerSupplier("sanguine_core_villager", props -> new SanguineCoreItem(() -> EntityType.VILLAGER, 8, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(7));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_VINDICATOR = registerSupplier("sanguine_core_vindicator", props -> new SanguineCoreItem(() -> EntityType.VINDICATOR, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_WITCH = registerSupplier("sanguine_core_witch", props -> new SanguineCoreItem(() -> EntityType.WITCH, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_WITHER_SKELETON = registerSupplier("sanguine_core_wither_skeleton", props -> new SanguineCoreItem(() -> EntityType.WITHER_SKELETON, 8, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(7));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_WOLF = registerSupplier("sanguine_core_wolf", props -> new SanguineCoreItem(() -> EntityType.WOLF, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ZOGLIN = registerSupplier("sanguine_core_zoglin", props -> new SanguineCoreItem(() -> EntityType.ZOGLIN, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ZOMBIE = registerSupplier("sanguine_core_zombie", props -> new SanguineCoreItem(() -> EntityType.ZOMBIE, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ZOMBIE_HORSE = registerSupplier("sanguine_core_zombie_horse", props -> new SanguineCoreItem(() -> EntityType.ZOMBIE_HORSE, 2, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(31));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ZOMBIE_VILLAGER = registerSupplier("sanguine_core_zombie_villager", props -> new SanguineCoreItem(() -> EntityType.ZOMBIE_VILLAGER, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_ZOMBIFIED_PIGLIN = registerSupplier("sanguine_core_zombified_piglin", props -> new SanguineCoreItem(() -> EntityType.ZOMBIFIED_PIGLIN, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_TREEFOLK = registerSupplier("sanguine_core_treefolk", props -> new SanguineCoreItem(EntityTypesPM.TREEFOLK::get, 4, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(15));
    public static final IRegistryItem<Item, SanguineCoreItem> SANGUINE_CORE_INNER_DEMON = registerSupplier("sanguine_core_inner_demon", props -> new SanguineCoreItem(EntityTypesPM.INNER_DEMON::get, 64, props), () -> new Item.Properties().rarity(Rarity.UNCOMMON).durability(0).stacksTo(1));

    // Register concoction items
    public static final IRegistryItem<Item, SkyglassFlaskItem> SKYGLASS_FLASK = registerSupplier("skyglass_flask", SkyglassFlaskItem::new);
    public static final IRegistryItem<Item, ConcoctionItem> CONCOCTION = registerCustom("concoction", ConcoctionItem::registerCreativeTabItems, ConcoctionItem::new, () -> new Item.Properties().craftRemainder(SKYGLASS_FLASK.get()).usingConvertsTo(SKYGLASS_FLASK.get()).stacksTo(1));
    public static final IRegistryItem<Item, BombCasingItem> BOMB_CASING = registerSupplier("bomb_casing", BombCasingItem::new);
    public static final IRegistryItem<Item, AlchemicalBombItem> ALCHEMICAL_BOMB = registerCustom("alchemical_bomb", AlchemicalBombItem::registerCreativeTabItems, AlchemicalBombItem::new, () -> new Item.Properties().stacksTo(1));

    // Register caster/wand items
    public static final IRegistryItem<Item, Item> SPELL_SCROLL_BLANK = registerSimpleItemSupplier("spell_scroll_blank");
    public static final IRegistryItem<Item, SpellScrollItem> SPELL_SCROLL_FILLED = registerWithoutTab("spell_scroll_filled", SpellScrollItem::new);
    public static final IRegistryItem<Item, MundaneWandItem> MUNDANE_WAND = registerSupplier("mundane_wand", Services.ITEM_PROTOTYPES.mundaneWand(), () -> new Item.Properties().stacksTo(1).enchantable(1).component(DataComponentsPM.MANA_STORAGE.get(), ManaStorageDataComponent.emptyWand(MundaneWandItem.MAX_MANA)).component(DataComponentsPM.MORE_INFO.get(), MoreInfoDataComponent.INSTANCE));
    public static final IRegistryItem<Item, ModularWandItem> MODULAR_WAND = registerCustom("modular_wand", ModularWandItem::registerCreativeTabItems, Services.ITEM_PROTOTYPES.modularWand(), () -> new Item.Properties().stacksTo(1).component(DataComponentsPM.MORE_INFO.get(), MoreInfoDataComponent.INSTANCE));
    public static final IRegistryItem<Item, ModularStaffItem> MODULAR_STAFF = registerCustom("modular_staff", ModularWandItem::registerCreativeTabItems, Services.ITEM_PROTOTYPES.modularStaff(), () -> new Item.Properties().stacksTo(1).component(DataComponentsPM.MORE_INFO.get(), MoreInfoDataComponent.INSTANCE));
    public static final IRegistryItem<Item, WandCoreItem> HEARTWOOD_WAND_CORE_ITEM = registerSupplier("heartwood_wand_core_item", props -> new WandCoreItem(WandCore.HEARTWOOD, props));
    public static final IRegistryItem<Item, WandCoreItem> OBSIDIAN_WAND_CORE_ITEM = registerSupplier("obsidian_wand_core_item", props -> new WandCoreItem(WandCore.OBSIDIAN, props));
    public static final IRegistryItem<Item, WandCoreItem> CORAL_WAND_CORE_ITEM = registerSupplier("coral_wand_core_item", props -> new WandCoreItem(WandCore.CORAL, props));
    public static final IRegistryItem<Item, WandCoreItem> BAMBOO_WAND_CORE_ITEM = registerSupplier("bamboo_wand_core_item", props -> new WandCoreItem(WandCore.BAMBOO, props));
    public static final IRegistryItem<Item, WandCoreItem> SUNWOOD_WAND_CORE_ITEM = registerSupplier("sunwood_wand_core_item", props -> new WandCoreItem(WandCore.SUNWOOD, props));
    public static final IRegistryItem<Item, WandCoreItem> MOONWOOD_WAND_CORE_ITEM = registerSupplier("moonwood_wand_core_item", props -> new WandCoreItem(WandCore.MOONWOOD, props));
    public static final IRegistryItem<Item, WandCoreItem> BONE_WAND_CORE_ITEM = registerSupplier("bone_wand_core_item", props -> new WandCoreItem(WandCore.BONE, props));
    public static final IRegistryItem<Item, WandCoreItem> BLAZE_ROD_WAND_CORE_ITEM = registerSupplier("blaze_rod_wand_core_item", props -> new WandCoreItem(WandCore.BLAZE_ROD, props));
    public static final IRegistryItem<Item, WandCoreItem> PURPUR_WAND_CORE_ITEM = registerSupplier("purpur_wand_core_item", props -> new WandCoreItem(WandCore.PURPUR, props));
    public static final IRegistryItem<Item, WandCoreItem> PRIMAL_WAND_CORE_ITEM = registerSupplier("primal_wand_core_item", props -> new WandCoreItem(WandCore.PRIMAL, props));
    public static final IRegistryItem<Item, WandCoreItem> DARK_PRIMAL_WAND_CORE_ITEM = registerSupplier("dark_primal_wand_core_item", props -> new WandCoreItem(WandCore.DARK_PRIMAL, props));
    public static final IRegistryItem<Item, WandCoreItem> PURE_PRIMAL_WAND_CORE_ITEM = registerSupplier("pure_primal_wand_core_item", props -> new WandCoreItem(WandCore.PURE_PRIMAL, props));
    public static final IRegistryItem<Item, WandCapItem> IRON_WAND_CAP_ITEM = registerSupplier("iron_wand_cap_item", props -> new WandCapItem(WandCap.IRON, props));
    public static final IRegistryItem<Item, WandCapItem> GOLD_WAND_CAP_ITEM = registerSupplier("gold_wand_cap_item", props -> new WandCapItem(WandCap.GOLD, props));
    public static final IRegistryItem<Item, WandCapItem> PRIMALITE_WAND_CAP_ITEM = registerSupplier("primalite_wand_cap_item", props -> new WandCapItem(WandCap.PRIMALITE, props));
    public static final IRegistryItem<Item, WandCapItem> HEXIUM_WAND_CAP_ITEM = registerSupplier("hexium_wand_cap_item", props -> new WandCapItem(WandCap.HEXIUM, props));
    public static final IRegistryItem<Item, WandCapItem> HALLOWSTEEL_WAND_CAP_ITEM = registerSupplier("hallowsteel_wand_cap_item", props -> new WandCapItem(WandCap.HALLOWSTEEL, props));
    public static final IRegistryItem<Item, WandGemItem> APPRENTICE_WAND_GEM_ITEM = registerSupplier("apprentice_wand_gem_item", props -> new WandGemItem(WandGem.APPRENTICE, props));
    public static final IRegistryItem<Item, WandGemItem> ADEPT_WAND_GEM_ITEM = registerSupplier("adept_wand_gem_item", props -> new WandGemItem(WandGem.ADEPT, props));
    public static final IRegistryItem<Item, WandGemItem> WIZARD_WAND_GEM_ITEM = registerSupplier("wizard_wand_gem_item", props -> new WandGemItem(WandGem.WIZARD, props));
    public static final IRegistryItem<Item, WandGemItem> ARCHMAGE_WAND_GEM_ITEM = registerSupplier("archmage_wand_gem_item", props -> new WandGemItem(WandGem.ARCHMAGE, props));
    public static final IRegistryItem<Item, WandGemItem> CREATIVE_WAND_GEM_ITEM = registerSupplier("creative_wand_gem_item", props -> new WandGemItem(WandGem.CREATIVE, props));
    public static final IRegistryItem<Item, StaffCoreItem> HEARTWOOD_STAFF_CORE_ITEM = registerSupplier("heartwood_staff_core_item", props -> new StaffCoreItem(WandCore.HEARTWOOD, props));
    public static final IRegistryItem<Item, StaffCoreItem> OBSIDIAN_STAFF_CORE_ITEM = registerSupplier("obsidian_staff_core_item", props -> new StaffCoreItem(WandCore.OBSIDIAN, props));
    public static final IRegistryItem<Item, StaffCoreItem> CORAL_STAFF_CORE_ITEM = registerSupplier("coral_staff_core_item", props -> new StaffCoreItem(WandCore.CORAL, props));
    public static final IRegistryItem<Item, StaffCoreItem> BAMBOO_STAFF_CORE_ITEM = registerSupplier("bamboo_staff_core_item", props -> new StaffCoreItem(WandCore.BAMBOO, props));
    public static final IRegistryItem<Item, StaffCoreItem> SUNWOOD_STAFF_CORE_ITEM = registerSupplier("sunwood_staff_core_item", props -> new StaffCoreItem(WandCore.SUNWOOD, props));
    public static final IRegistryItem<Item, StaffCoreItem> MOONWOOD_STAFF_CORE_ITEM = registerSupplier("moonwood_staff_core_item", props -> new StaffCoreItem(WandCore.MOONWOOD, props));
    public static final IRegistryItem<Item, StaffCoreItem> BONE_STAFF_CORE_ITEM = registerSupplier("bone_staff_core_item", props -> new StaffCoreItem(WandCore.BONE, props));
    public static final IRegistryItem<Item, StaffCoreItem> BLAZE_ROD_STAFF_CORE_ITEM = registerSupplier("blaze_rod_staff_core_item", props -> new StaffCoreItem(WandCore.BLAZE_ROD, props));
    public static final IRegistryItem<Item, StaffCoreItem> PURPUR_STAFF_CORE_ITEM = registerSupplier("purpur_staff_core_item", props -> new StaffCoreItem(WandCore.PURPUR, props));
    public static final IRegistryItem<Item, StaffCoreItem> PRIMAL_STAFF_CORE_ITEM = registerSupplier("primal_staff_core_item", props -> new StaffCoreItem(WandCore.PRIMAL, props));
    public static final IRegistryItem<Item, StaffCoreItem> DARK_PRIMAL_STAFF_CORE_ITEM = registerSupplier("dark_primal_staff_core_item", props -> new StaffCoreItem(WandCore.DARK_PRIMAL, props));
    public static final IRegistryItem<Item, StaffCoreItem> PURE_PRIMAL_STAFF_CORE_ITEM = registerSupplier("pure_primal_staff_core_item", props -> new StaffCoreItem(WandCore.PURE_PRIMAL, props));

    // Register spawn egg items
    public static final IRegistryItem<Item, SpawnEggItem> TREEFOLK_SPAWN_EGG = registerSupplier("treefolk_spawn_egg", SpawnEggItem::new, () -> new Item.Properties().spawnEgg(EntityTypesPM.TREEFOLK.get()));
    public static final IRegistryItem<Item, SpawnEggItem> PRIMALITE_GOLEM_SPAWN_EGG = registerSupplier("primalite_golem_spawn_egg", SpawnEggItem::new, () -> new Item.Properties().spawnEgg(EntityTypesPM.PRIMALITE_GOLEM.get()));
    public static final IRegistryItem<Item, SpawnEggItem> HEXIUM_GOLEM_SPAWN_EGG = registerSupplier("hexium_golem_spawn_egg", SpawnEggItem::new, () -> new Item.Properties().spawnEgg(EntityTypesPM.HEXIUM_GOLEM.get()));
    public static final IRegistryItem<Item, SpawnEggItem> HALLOWSTEEL_GOLEM_SPAWN_EGG = registerSupplier("hallowsteel_golem_spawn_egg", SpawnEggItem::new, () -> new Item.Properties().spawnEgg(EntityTypesPM.HALLOWSTEEL_GOLEM.get()));
    public static final IRegistryItem<Item, SpawnEggItem> BASIC_EARTH_PIXIE = registerSupplier("pixie_basic_earth", props -> new PixieItem(EntityTypesPM.BASIC_EARTH_PIXIE.get(), PixieRank.BASIC, Sources.EARTH, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, SpawnEggItem> GRAND_EARTH_PIXIE = registerSupplier("pixie_grand_earth", props -> new PixieItem(EntityTypesPM.GRAND_EARTH_PIXIE.get(), PixieRank.GRAND, Sources.EARTH, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, SpawnEggItem> MAJESTIC_EARTH_PIXIE = registerSupplier("pixie_majestic_earth", props -> new PixieItem(EntityTypesPM.MAJESTIC_EARTH_PIXIE.get(), PixieRank.MAJESTIC, Sources.EARTH, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, SpawnEggItem> BASIC_SEA_PIXIE = registerSupplier("pixie_basic_sea", props -> new PixieItem(EntityTypesPM.BASIC_SEA_PIXIE.get(), PixieRank.BASIC, Sources.SEA, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, SpawnEggItem> GRAND_SEA_PIXIE = registerSupplier("pixie_grand_sea", props -> new PixieItem(EntityTypesPM.GRAND_SEA_PIXIE.get(), PixieRank.GRAND, Sources.SEA, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, SpawnEggItem> MAJESTIC_SEA_PIXIE = registerSupplier("pixie_majestic_sea", props -> new PixieItem(EntityTypesPM.MAJESTIC_SEA_PIXIE.get(), PixieRank.MAJESTIC, Sources.SEA, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, SpawnEggItem> BASIC_SKY_PIXIE = registerSupplier("pixie_basic_sky", props -> new PixieItem(EntityTypesPM.BASIC_SKY_PIXIE.get(), PixieRank.BASIC, Sources.SKY, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, SpawnEggItem> GRAND_SKY_PIXIE = registerSupplier("pixie_grand_sky", props -> new PixieItem(EntityTypesPM.GRAND_SKY_PIXIE.get(), PixieRank.GRAND, Sources.SKY, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, SpawnEggItem> MAJESTIC_SKY_PIXIE = registerSupplier("pixie_majestic_sky", props -> new PixieItem(EntityTypesPM.MAJESTIC_SKY_PIXIE.get(), PixieRank.MAJESTIC, Sources.SKY, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, SpawnEggItem> BASIC_SUN_PIXIE = registerSupplier("pixie_basic_sun", props -> new PixieItem(EntityTypesPM.BASIC_SUN_PIXIE.get(), PixieRank.BASIC, Sources.SUN, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, SpawnEggItem> GRAND_SUN_PIXIE = registerSupplier("pixie_grand_sun", props -> new PixieItem(EntityTypesPM.GRAND_SUN_PIXIE.get(), PixieRank.GRAND, Sources.SUN, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, SpawnEggItem> MAJESTIC_SUN_PIXIE = registerSupplier("pixie_majestic_sun", props -> new PixieItem(EntityTypesPM.MAJESTIC_SUN_PIXIE.get(), PixieRank.MAJESTIC, Sources.SUN, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, SpawnEggItem> BASIC_MOON_PIXIE = registerSupplier("pixie_basic_moon", props -> new PixieItem(EntityTypesPM.BASIC_MOON_PIXIE.get(), PixieRank.BASIC, Sources.MOON, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, SpawnEggItem> GRAND_MOON_PIXIE = registerSupplier("pixie_grand_moon", props -> new PixieItem(EntityTypesPM.GRAND_MOON_PIXIE.get(), PixieRank.GRAND, Sources.MOON, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, SpawnEggItem> MAJESTIC_MOON_PIXIE = registerSupplier("pixie_majestic_moon", props -> new PixieItem(EntityTypesPM.MAJESTIC_MOON_PIXIE.get(), PixieRank.MAJESTIC, Sources.MOON, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, SpawnEggItem> BASIC_BLOOD_PIXIE = registerSupplier("pixie_basic_blood", props -> new PixieItem(EntityTypesPM.BASIC_BLOOD_PIXIE.get(), PixieRank.BASIC, Sources.BLOOD, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, SpawnEggItem> GRAND_BLOOD_PIXIE = registerSupplier("pixie_grand_blood", props -> new PixieItem(EntityTypesPM.GRAND_BLOOD_PIXIE.get(), PixieRank.GRAND, Sources.BLOOD, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, SpawnEggItem> MAJESTIC_BLOOD_PIXIE = registerSupplier("pixie_majestic_blood", props -> new PixieItem(EntityTypesPM.MAJESTIC_BLOOD_PIXIE.get(), PixieRank.MAJESTIC, Sources.BLOOD, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, SpawnEggItem> BASIC_INFERNAL_PIXIE = registerSupplier("pixie_basic_infernal", props -> new PixieItem(EntityTypesPM.BASIC_INFERNAL_PIXIE.get(), PixieRank.BASIC, Sources.INFERNAL, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, SpawnEggItem> GRAND_INFERNAL_PIXIE = registerSupplier("pixie_grand_infernal", props -> new PixieItem(EntityTypesPM.GRAND_INFERNAL_PIXIE.get(), PixieRank.GRAND, Sources.INFERNAL, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, SpawnEggItem> MAJESTIC_INFERNAL_PIXIE = registerSupplier("pixie_majestic_infernal", props -> new PixieItem(EntityTypesPM.MAJESTIC_INFERNAL_PIXIE.get(), PixieRank.MAJESTIC, Sources.INFERNAL, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, SpawnEggItem> BASIC_VOID_PIXIE = registerSupplier("pixie_basic_void", props -> new PixieItem(EntityTypesPM.BASIC_VOID_PIXIE.get(), PixieRank.BASIC, Sources.VOID, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, SpawnEggItem> GRAND_VOID_PIXIE = registerSupplier("pixie_grand_void", props -> new PixieItem(EntityTypesPM.GRAND_VOID_PIXIE.get(), PixieRank.GRAND, Sources.VOID, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, SpawnEggItem> MAJESTIC_VOID_PIXIE = registerSupplier("pixie_majestic_void", props -> new PixieItem(EntityTypesPM.MAJESTIC_VOID_PIXIE.get(), PixieRank.MAJESTIC, Sources.VOID, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, SpawnEggItem> BASIC_HALLOWED_PIXIE = registerSupplier("pixie_basic_hallowed", props -> new PixieItem(EntityTypesPM.BASIC_HALLOWED_PIXIE.get(), PixieRank.BASIC, Sources.HALLOWED, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, SpawnEggItem> GRAND_HALLOWED_PIXIE = registerSupplier("pixie_grand_hallowed", props -> new PixieItem(EntityTypesPM.GRAND_HALLOWED_PIXIE.get(), PixieRank.GRAND, Sources.HALLOWED, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, SpawnEggItem> MAJESTIC_HALLOWED_PIXIE = registerSupplier("pixie_majestic_hallowed", props -> new PixieItem(EntityTypesPM.MAJESTIC_HALLOWED_PIXIE.get(), PixieRank.MAJESTIC, Sources.HALLOWED, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));

    // Register drained pixie items
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_BASIC_EARTH_PIXIE = registerWithoutTab("drained_pixie_basic_earth", props -> new DrainedPixieItem(PixieRank.BASIC, Sources.EARTH, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_GRAND_EARTH_PIXIE = registerWithoutTab("drained_pixie_grand_earth", props -> new DrainedPixieItem(PixieRank.GRAND, Sources.EARTH, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_MAJESTIC_EARTH_PIXIE = registerWithoutTab("drained_pixie_majestic_earth", props -> new DrainedPixieItem(PixieRank.MAJESTIC, Sources.EARTH, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_BASIC_SEA_PIXIE = registerWithoutTab("drained_pixie_basic_sea", props -> new DrainedPixieItem(PixieRank.BASIC, Sources.SEA, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_GRAND_SEA_PIXIE = registerWithoutTab("drained_pixie_grand_sea", props -> new DrainedPixieItem(PixieRank.GRAND, Sources.SEA, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_MAJESTIC_SEA_PIXIE = registerWithoutTab("drained_pixie_majestic_sea", props -> new DrainedPixieItem(PixieRank.MAJESTIC, Sources.SEA, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_BASIC_SKY_PIXIE = registerWithoutTab("drained_pixie_basic_sky", props -> new DrainedPixieItem(PixieRank.BASIC, Sources.SKY, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_GRAND_SKY_PIXIE = registerWithoutTab("drained_pixie_grand_sky", props -> new DrainedPixieItem(PixieRank.GRAND, Sources.SKY, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_MAJESTIC_SKY_PIXIE = registerWithoutTab("drained_pixie_majestic_sky", props -> new DrainedPixieItem(PixieRank.MAJESTIC, Sources.SKY, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_BASIC_SUN_PIXIE = registerWithoutTab("drained_pixie_basic_sun", props -> new DrainedPixieItem(PixieRank.BASIC, Sources.SUN, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_GRAND_SUN_PIXIE = registerWithoutTab("drained_pixie_grand_sun", props -> new DrainedPixieItem(PixieRank.GRAND, Sources.SUN, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_MAJESTIC_SUN_PIXIE = registerWithoutTab("drained_pixie_majestic_sun", props -> new DrainedPixieItem(PixieRank.MAJESTIC, Sources.SUN, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_BASIC_MOON_PIXIE = registerWithoutTab("drained_pixie_basic_moon", props -> new DrainedPixieItem(PixieRank.BASIC, Sources.MOON, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_GRAND_MOON_PIXIE = registerWithoutTab("drained_pixie_grand_moon", props -> new DrainedPixieItem(PixieRank.GRAND, Sources.MOON, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_MAJESTIC_MOON_PIXIE = registerWithoutTab("drained_pixie_majestic_moon", props -> new DrainedPixieItem(PixieRank.MAJESTIC, Sources.MOON, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_BASIC_BLOOD_PIXIE = registerWithoutTab("drained_pixie_basic_blood", props -> new DrainedPixieItem(PixieRank.BASIC, Sources.BLOOD, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_GRAND_BLOOD_PIXIE = registerWithoutTab("drained_pixie_grand_blood", props -> new DrainedPixieItem(PixieRank.GRAND, Sources.BLOOD, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_MAJESTIC_BLOOD_PIXIE = registerWithoutTab("drained_pixie_majestic_blood", props -> new DrainedPixieItem(PixieRank.MAJESTIC, Sources.BLOOD, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_BASIC_INFERNAL_PIXIE = registerWithoutTab("drained_pixie_basic_infernal", props -> new DrainedPixieItem(PixieRank.BASIC, Sources.INFERNAL, props), () -> new Item.Properties().stacksTo(16).fireResistant().rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_GRAND_INFERNAL_PIXIE = registerWithoutTab("drained_pixie_grand_infernal", props -> new DrainedPixieItem(PixieRank.GRAND, Sources.INFERNAL, props), () -> new Item.Properties().stacksTo(16).fireResistant().rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_MAJESTIC_INFERNAL_PIXIE = registerWithoutTab("drained_pixie_majestic_infernal", props -> new DrainedPixieItem(PixieRank.MAJESTIC, Sources.INFERNAL, props), () -> new Item.Properties().stacksTo(16).fireResistant().rarity(Rarity.RARE));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_BASIC_VOID_PIXIE = registerWithoutTab("drained_pixie_basic_void", props -> new DrainedPixieItem(PixieRank.BASIC, Sources.VOID, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_GRAND_VOID_PIXIE = registerWithoutTab("drained_pixie_grand_void", props -> new DrainedPixieItem(PixieRank.GRAND, Sources.VOID, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_MAJESTIC_VOID_PIXIE = registerWithoutTab("drained_pixie_majestic_void", props -> new DrainedPixieItem(PixieRank.MAJESTIC, Sources.VOID, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_BASIC_HALLOWED_PIXIE = registerWithoutTab("drained_pixie_basic_hallowed", props -> new DrainedPixieItem(PixieRank.BASIC, Sources.HALLOWED, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.COMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_GRAND_HALLOWED_PIXIE = registerWithoutTab("drained_pixie_grand_hallowed", props -> new DrainedPixieItem(PixieRank.GRAND, Sources.HALLOWED, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.UNCOMMON));
    public static final IRegistryItem<Item, DrainedPixieItem> DRAINED_MAJESTIC_HALLOWED_PIXIE = registerWithoutTab("drained_pixie_majestic_hallowed", props -> new DrainedPixieItem(PixieRank.MAJESTIC, Sources.HALLOWED, props), () -> new Item.Properties().stacksTo(16).rarity(Rarity.RARE));

    // Register book items
    public static final IRegistryItem<Item, StaticBookItem> STATIC_BOOK = registerWithoutTab("static_book", props -> new StaticBookItem(BookType.BOOK, props), () -> new Item.Properties().stacksTo(16));
    public static final IRegistryItem<Item, StaticBookItem> STATIC_BOOK_UNCOMMON = registerWithoutTab("static_book_uncommon", props -> new StaticBookItem(BookType.BOOK, props), () -> new Item.Properties().stacksTo(16));  // Deliberately not setting rarity here
    public static final IRegistryItem<Item, StaticBookItem> STATIC_BOOK_RARE = registerWithoutTab("static_book_rare", props -> new StaticBookItem(BookType.BOOK, props), () -> new Item.Properties().stacksTo(16));  // Deliberately not setting rarity here
    public static final IRegistryItem<Item, StaticBookItem> STATIC_TABLET = registerWithoutTab("static_tablet", props -> new StaticBookItem(BookType.TABLET, props), () -> new Item.Properties().stacksTo(16));
    public static final IRegistryItem<Item, Item> LORE_TABLET_FRAGMENT = registerSimpleItemSupplier("lore_tablet_fragment");
    public static final IRegistryItem<Item, LootGeneratorItem> LORE_TABLET_DIRTY = registerSupplier("lore_tablet_dirty", props -> new LootGeneratorItem(LootTablesPM.LIBRARY_ARCHAEOLOGY, props));

    // Register debug items
    public static final IRegistryItem<Item, TickStickItem> TICK_STICK = registerWithoutTab("tick_stick", TickStickItem::new, () -> new Item.Properties().stacksTo(1).rarity(Rarity.EPIC));
}
