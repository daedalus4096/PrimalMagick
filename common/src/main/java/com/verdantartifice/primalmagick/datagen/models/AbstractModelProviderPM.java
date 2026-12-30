package com.verdantartifice.primalmagick.datagen.models;

import com.google.common.collect.ImmutableList;
import com.mojang.datafixers.util.Pair;
import com.verdantartifice.primalmagick.client.color.item.SourceTint;
import com.verdantartifice.primalmagick.client.item.properties.StackDyeColor;
import com.verdantartifice.primalmagick.client.renderers.itemstack.AbstractSpellPylonSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ArcanometerSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.EnchantedSpellPylonSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ForbiddenSpellPylonSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ForbiddenTridentSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.HallowsteelShieldSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.HallowsteelTridentSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.HeavenlySpellPylonSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.HexiumShieldSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.HexiumTridentSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ManaFontSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ManaInjectorSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ManaOrbSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ManaRelaySpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ModularWandSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.MundaneWandSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.PixieHouseSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.PrimaliteShieldSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.PrimaliteTridentSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ScanStateItemProperty;
import com.verdantartifice.primalmagick.client.renderers.itemstack.SpellcraftingAltarSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.SpelltomeSpecialRenderer;
import com.verdantartifice.primalmagick.common.armortrim.MaterialAssetGroupsPM;
import com.verdantartifice.primalmagick.common.armortrim.TrimMaterialsPM;
import com.verdantartifice.primalmagick.common.blocks.BlocksPM;
import com.verdantartifice.primalmagick.common.blocks.crafting.ConcocterBlock;
import com.verdantartifice.primalmagick.common.blocks.devices.SunlampBlock;
import com.verdantartifice.primalmagick.common.blocks.mana.ManaFontBlock;
import com.verdantartifice.primalmagick.common.blocks.misc.PillarBlock;
import com.verdantartifice.primalmagick.common.blocks.misc.StainedSkyglassBlock;
import com.verdantartifice.primalmagick.common.blocks.misc.StainedSkyglassPaneBlock;
import com.verdantartifice.primalmagick.common.blocks.rituals.BloodletterBlock;
import com.verdantartifice.primalmagick.common.blocks.rituals.RitualCandleBlock;
import com.verdantartifice.primalmagick.common.blocks.rituals.SaltTrailBlock;
import com.verdantartifice.primalmagick.common.blocks.rituals.SoulAnvilBlock;
import com.verdantartifice.primalmagick.common.blocks.trees.IPhasingBlock;
import com.verdantartifice.primalmagick.common.blockstates.properties.SaltSide;
import com.verdantartifice.primalmagick.common.blockstates.properties.TimePhase;
import com.verdantartifice.primalmagick.common.items.EquipmentAssetsPM;
import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.items.entities.ManaArrowItem;
import com.verdantartifice.primalmagick.common.items.essence.EssenceItem;
import com.verdantartifice.primalmagick.common.items.food.AmbrosiaItem;
import com.verdantartifice.primalmagick.common.items.misc.AttunementShacklesItem;
import com.verdantartifice.primalmagick.common.items.misc.DrainedPixieItem;
import com.verdantartifice.primalmagick.common.items.misc.HummingArtifactItem;
import com.verdantartifice.primalmagick.common.items.misc.PixieItem;
import com.verdantartifice.primalmagick.common.items.misc.RuneItem;
import com.verdantartifice.primalmagick.common.items.misc.SanguineCoreItem;
import com.verdantartifice.primalmagick.common.items.wands.StaffCoreItem;
import com.verdantartifice.primalmagick.common.items.wands.WandCapItem;
import com.verdantartifice.primalmagick.common.items.wands.WandCoreItem;
import com.verdantartifice.primalmagick.common.items.wands.WandGemItem;
import com.verdantartifice.primalmagick.common.misc.DeviceTier;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import com.verdantartifice.primalmagick.common.wands.WandCap;
import com.verdantartifice.primalmagick.common.wands.WandCore;
import com.verdantartifice.primalmagick.common.wands.WandGem;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.client.color.item.Constant;
import net.minecraft.client.color.item.Dye;
import net.minecraft.client.data.models.BlockModelGenerators;
import net.minecraft.client.data.models.ItemModelGenerators;
import net.minecraft.client.data.models.ModelProvider;
import net.minecraft.client.data.models.MultiVariant;
import net.minecraft.client.data.models.blockstates.MultiPartGenerator;
import net.minecraft.client.data.models.blockstates.MultiVariantGenerator;
import net.minecraft.client.data.models.blockstates.PropertyDispatch;
import net.minecraft.client.data.models.model.ItemModelUtils;
import net.minecraft.client.data.models.model.ModelLocationUtils;
import net.minecraft.client.data.models.model.ModelTemplate;
import net.minecraft.client.data.models.model.ModelTemplates;
import net.minecraft.client.data.models.model.TextureMapping;
import net.minecraft.client.data.models.model.TextureSlot;
import net.minecraft.client.data.models.model.TexturedModel;
import net.minecraft.client.renderer.block.dispatch.VariantMutator;
import net.minecraft.client.renderer.block.dispatch.multipart.CombinedCondition;
import net.minecraft.client.renderer.block.dispatch.multipart.Condition;
import net.minecraft.client.renderer.item.ItemModel;
import net.minecraft.client.renderer.item.RangeSelectItemModel;
import net.minecraft.client.renderer.item.SelectItemModel;
import net.minecraft.client.renderer.item.properties.select.DisplayContext;
import net.minecraft.client.renderer.item.properties.select.TrimMaterialProperty;
import net.minecraft.client.renderer.special.NoDataSpecialModelRenderer;
import net.minecraft.client.renderer.special.ShieldSpecialRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.TridentSpecialRenderer;
import net.minecraft.client.resources.model.UnbakedModel;
import net.minecraft.client.resources.model.sprite.Material;
import net.minecraft.core.Direction;
import net.minecraft.data.BlockFamily;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.world.item.equipment.trim.TrimMaterial;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.properties.AttachFace;
import net.minecraft.world.level.block.state.properties.BellAttachType;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.EnumProperty;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

public abstract class AbstractModelProviderPM extends ModelProvider {
    private static final Identifier TRIM_PREFIX_ROBE_HELMET = prefixForModSlotTrim("robe_head");
    private static final Identifier TRIM_PREFIX_ROBE_CHESTPLATE = prefixForModSlotTrim("robe_chest");
    private static final Identifier TRIM_PREFIX_ROBE_LEGGINGS = prefixForModSlotTrim("robe_legs");
    private static final Identifier TRIM_PREFIX_ROBE_BOOTS = prefixForModSlotTrim("robe_feet");

    private static final List<ItemModelGenerators.TrimMaterialData> ROBE_TRIM_MATERIAL_MODELS = ImmutableList.<ItemModelGenerators.TrimMaterialData>builder()
            .addAll(ItemModelGenerators.TRIM_MATERIAL_MODELS)
            .add(new ItemModelGenerators.TrimMaterialData(MaterialAssetGroupsPM.RUNE_EARTH, TrimMaterialsPM.RUNE_EARTH))
            .add(new ItemModelGenerators.TrimMaterialData(MaterialAssetGroupsPM.RUNE_SEA, TrimMaterialsPM.RUNE_SEA))
            .add(new ItemModelGenerators.TrimMaterialData(MaterialAssetGroupsPM.RUNE_SKY, TrimMaterialsPM.RUNE_SKY))
            .add(new ItemModelGenerators.TrimMaterialData(MaterialAssetGroupsPM.RUNE_SUN, TrimMaterialsPM.RUNE_SUN))
            .add(new ItemModelGenerators.TrimMaterialData(MaterialAssetGroupsPM.RUNE_MOON, TrimMaterialsPM.RUNE_MOON))
            .add(new ItemModelGenerators.TrimMaterialData(MaterialAssetGroupsPM.RUNE_BLOOD, TrimMaterialsPM.RUNE_BLOOD))
            .add(new ItemModelGenerators.TrimMaterialData(MaterialAssetGroupsPM.RUNE_INFERNAL, TrimMaterialsPM.RUNE_INFERNAL))
            .add(new ItemModelGenerators.TrimMaterialData(MaterialAssetGroupsPM.RUNE_VOID, TrimMaterialsPM.RUNE_VOID))
            .add(new ItemModelGenerators.TrimMaterialData(MaterialAssetGroupsPM.RUNE_HALLOWED, TrimMaterialsPM.RUNE_HALLOWED))
            .build();

    public AbstractModelProviderPM(PackOutput output) {
        super(output);
    }

    protected void executeBlockModelGenerators(BlockModelGenerators blockModels) {
        // Generate models for defined block families
        BlockFamiliesPM.getStandardFamilies().filter(BlockFamily::shouldGenerateModel).forEach(family -> blockModels.family(family.getBaseBlock()).generateFor(family));
        BlockFamiliesPM.getPhasingFamilies().filter(BlockFamily::shouldGenerateModel).forEach(family -> this.phasingFamily(family.getBaseBlock(), PhasingTextureMapping::cube, blockModels).generateFor(family));

        // Generate non-family marble blocks
        this.generatePillarBlock(BlocksPM.MARBLE_PILLAR.get(), blockModels);
        blockModels.createTrivialBlock(BlocksPM.MARBLE_RUNED.get(), TexturedModel.COLUMN);
        blockModels.createTrivialCube(BlocksPM.MARBLE_TILES.get());
        this.createCarvedBookshelf(BlocksPM.MARBLE_BOOKSHELF.get(), blockModels);

        // Generate enchanted marble blocks
        this.generatePillarBlock(BlocksPM.MARBLE_ENCHANTED_PILLAR.get(), blockModels);
        blockModels.createTrivialBlock(BlocksPM.MARBLE_ENCHANTED_RUNED.get(), TexturedModel.COLUMN);
        this.createCarvedBookshelf(BlocksPM.MARBLE_ENCHANTED_BOOKSHELF.get(), blockModels);

        // Generate smoked marble blocks
        this.generatePillarBlock(BlocksPM.MARBLE_SMOKED_PILLAR.get(), blockModels);
        blockModels.createTrivialBlock(BlocksPM.MARBLE_SMOKED_RUNED.get(), TexturedModel.COLUMN);
        this.createCarvedBookshelf(BlocksPM.MARBLE_SMOKED_BOOKSHELF.get(), blockModels);

        // Generate hallowed marble blocks
        this.generatePillarBlock(BlocksPM.MARBLE_HALLOWED_PILLAR.get(), blockModels);
        blockModels.createTrivialBlock(BlocksPM.MARBLE_HALLOWED_RUNED.get(), TexturedModel.COLUMN);
        this.createCarvedBookshelf(BlocksPM.MARBLE_HALLOWED_BOOKSHELF.get(), blockModels);

        // Generate sunwood blocks
        this.phasingWoodProvider(BlocksPM.SUNWOOD_LOG.get(), blockModels).logWithHorizontal(BlocksPM.SUNWOOD_LOG.get()).wood(BlocksPM.SUNWOOD_WOOD.get());
        this.phasingWoodProvider(BlocksPM.STRIPPED_SUNWOOD_LOG.get(), blockModels).logWithHorizontal(BlocksPM.STRIPPED_SUNWOOD_LOG.get()).wood(BlocksPM.STRIPPED_SUNWOOD_WOOD.get());
        this.createPhasingLeaves(BlocksPM.SUNWOOD_LEAVES.get(), blockModels);
        blockModels.createPlantWithDefaultItem(BlocksPM.SUNWOOD_SAPLING.get(), BlocksPM.POTTED_SUNWOOD_SAPLING.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        this.createPhasingPillarBlock(BlocksPM.SUNWOOD_PILLAR.get(), blockModels);

        // Generate moonwood blocks
        this.phasingWoodProvider(BlocksPM.MOONWOOD_LOG.get(), blockModels).logWithHorizontal(BlocksPM.MOONWOOD_LOG.get()).wood(BlocksPM.MOONWOOD_WOOD.get());
        this.phasingWoodProvider(BlocksPM.STRIPPED_MOONWOOD_LOG.get(), blockModels).logWithHorizontal(BlocksPM.STRIPPED_MOONWOOD_LOG.get()).wood(BlocksPM.STRIPPED_MOONWOOD_WOOD.get());
        this.createPhasingLeaves(BlocksPM.MOONWOOD_LEAVES.get(), blockModels);
        blockModels.createPlantWithDefaultItem(BlocksPM.MOONWOOD_SAPLING.get(), BlocksPM.POTTED_MOONWOOD_SAPLING.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        this.createPhasingPillarBlock(BlocksPM.MOONWOOD_PILLAR.get(), blockModels);

        // Generate hallowood blocks
        blockModels.woodProvider(BlocksPM.HALLOWOOD_LOG.get()).logWithHorizontal(BlocksPM.HALLOWOOD_LOG.get()).wood(BlocksPM.HALLOWOOD_WOOD.get());
        blockModels.woodProvider(BlocksPM.STRIPPED_HALLOWOOD_LOG.get()).logWithHorizontal(BlocksPM.STRIPPED_HALLOWOOD_LOG.get()).wood(BlocksPM.STRIPPED_HALLOWOOD_WOOD.get());
        blockModels.createTrivialBlock(BlocksPM.HALLOWOOD_LEAVES.get(), TexturedModel.LEAVES);
        blockModels.createPlantWithDefaultItem(BlocksPM.HALLOWOOD_SAPLING.get(), BlocksPM.POTTED_HALLOWOOD_SAPLING.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        this.generatePillarBlock(BlocksPM.HALLOWOOD_PILLAR.get(), blockModels);

        // Generate crop blocks
        blockModels.createTrivialBlock(BlocksPM.HYDROMELON.get(), TexturedModel.COLUMN);
        blockModels.createStems(BlocksPM.HYDROMELON_STEM.get(), BlocksPM.ATTACHED_HYDROMELON_STEM.get());
        blockModels.createDoublePlantWithDefaultItem(BlocksPM.BLOOD_ROSE.get(), BlockModelGenerators.PlantType.NOT_TINTED);
        this.createEmberflowerBlock(blockModels);

        // Generate infused stone blocks
        blockModels.createTrivialCube(BlocksPM.INFUSED_STONE_EARTH.get());
        blockModels.createTrivialCube(BlocksPM.INFUSED_STONE_SEA.get());
        blockModels.createTrivialCube(BlocksPM.INFUSED_STONE_SKY.get());
        blockModels.createTrivialCube(BlocksPM.INFUSED_STONE_SUN.get());
        blockModels.createTrivialCube(BlocksPM.INFUSED_STONE_MOON.get());

        // Generate budding gem blocks
        blockModels.createAmethystCluster(BlocksPM.SYNTHETIC_AMETHYST_CLUSTER.get());
        blockModels.createAmethystCluster(BlocksPM.LARGE_SYNTHETIC_AMETHYST_BUD.get());
        blockModels.createAmethystCluster(BlocksPM.MEDIUM_SYNTHETIC_AMETHYST_BUD.get());
        blockModels.createAmethystCluster(BlocksPM.SMALL_SYNTHETIC_AMETHYST_BUD.get());
        blockModels.createTrivialCube(BlocksPM.DAMAGED_BUDDING_AMETHYST_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.CHIPPED_BUDDING_AMETHYST_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.FLAWED_BUDDING_AMETHYST_BLOCK.get());
        blockModels.createAmethystCluster(BlocksPM.SYNTHETIC_DIAMOND_CLUSTER.get());
        blockModels.createAmethystCluster(BlocksPM.LARGE_SYNTHETIC_DIAMOND_BUD.get());
        blockModels.createAmethystCluster(BlocksPM.MEDIUM_SYNTHETIC_DIAMOND_BUD.get());
        blockModels.createAmethystCluster(BlocksPM.SMALL_SYNTHETIC_DIAMOND_BUD.get());
        blockModels.createTrivialCube(BlocksPM.DAMAGED_BUDDING_DIAMOND_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.CHIPPED_BUDDING_DIAMOND_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.FLAWED_BUDDING_DIAMOND_BLOCK.get());
        blockModels.createAmethystCluster(BlocksPM.SYNTHETIC_EMERALD_CLUSTER.get());
        blockModels.createAmethystCluster(BlocksPM.LARGE_SYNTHETIC_EMERALD_BUD.get());
        blockModels.createAmethystCluster(BlocksPM.MEDIUM_SYNTHETIC_EMERALD_BUD.get());
        blockModels.createAmethystCluster(BlocksPM.SMALL_SYNTHETIC_EMERALD_BUD.get());
        blockModels.createTrivialCube(BlocksPM.DAMAGED_BUDDING_EMERALD_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.CHIPPED_BUDDING_EMERALD_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.FLAWED_BUDDING_EMERALD_BLOCK.get());
        blockModels.createAmethystCluster(BlocksPM.SYNTHETIC_QUARTZ_CLUSTER.get());
        blockModels.createAmethystCluster(BlocksPM.LARGE_SYNTHETIC_QUARTZ_BUD.get());
        blockModels.createAmethystCluster(BlocksPM.MEDIUM_SYNTHETIC_QUARTZ_BUD.get());
        blockModels.createAmethystCluster(BlocksPM.SMALL_SYNTHETIC_QUARTZ_BUD.get());
        blockModels.createTrivialBlock(BlocksPM.DAMAGED_BUDDING_QUARTZ_BLOCK.get(), TexturedModel.COLUMN);
        blockModels.createTrivialBlock(BlocksPM.CHIPPED_BUDDING_QUARTZ_BLOCK.get(), TexturedModel.COLUMN);
        blockModels.createTrivialBlock(BlocksPM.FLAWED_BUDDING_QUARTZ_BLOCK.get(), TexturedModel.COLUMN);

        // Generate skyglass full and pane blocks
        this.createSkyglassBlocks(BlocksPM.SKYGLASS.get(), BlocksPM.SKYGLASS_PANE.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_BLACK.get(), BlocksPM.STAINED_SKYGLASS_PANE_BLACK.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_BLUE.get(), BlocksPM.STAINED_SKYGLASS_PANE_BLUE.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_BROWN.get(), BlocksPM.STAINED_SKYGLASS_PANE_BROWN.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_CYAN.get(), BlocksPM.STAINED_SKYGLASS_PANE_CYAN.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_GRAY.get(), BlocksPM.STAINED_SKYGLASS_PANE_GRAY.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_GREEN.get(), BlocksPM.STAINED_SKYGLASS_PANE_GREEN.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_LIGHT_BLUE.get(), BlocksPM.STAINED_SKYGLASS_PANE_LIGHT_BLUE.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_LIGHT_GRAY.get(), BlocksPM.STAINED_SKYGLASS_PANE_LIGHT_GRAY.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_LIME.get(), BlocksPM.STAINED_SKYGLASS_PANE_LIME.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_MAGENTA.get(), BlocksPM.STAINED_SKYGLASS_PANE_MAGENTA.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_ORANGE.get(), BlocksPM.STAINED_SKYGLASS_PANE_ORANGE.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_PINK.get(), BlocksPM.STAINED_SKYGLASS_PANE_PINK.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_PURPLE.get(), BlocksPM.STAINED_SKYGLASS_PANE_PURPLE.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_RED.get(), BlocksPM.STAINED_SKYGLASS_PANE_RED.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_WHITE.get(), BlocksPM.STAINED_SKYGLASS_PANE_WHITE.get(), blockModels);
        this.createStainedSkyglassBlocks(BlocksPM.STAINED_SKYGLASS_YELLOW.get(), BlocksPM.STAINED_SKYGLASS_PANE_YELLOW.get(), blockModels);

        // Generate ritual candle blocks
        RitualCandleBlock.getAllCandles().forEach(block -> this.createRitualCandleBlock(block, blockModels));

        // Generate mana font blocks
        ManaFontBlock.getAllManaFontsForTier(DeviceTier.BASIC).forEach(block -> this.createManaFontBlock(block, blockModels, BlocksPM.MARBLE.get()));
        ManaFontBlock.getAllManaFontsForTier(DeviceTier.ENCHANTED).forEach(block -> this.createManaFontBlock(block, blockModels, BlocksPM.MARBLE_ENCHANTED.get()));
        ManaFontBlock.getAllManaFontsForTier(DeviceTier.FORBIDDEN).forEach(block -> this.createManaFontBlock(block, blockModels, BlocksPM.MARBLE_SMOKED.get()));
        ManaFontBlock.getAllManaFontsForTier(DeviceTier.HEAVENLY).forEach(block -> this.createManaFontBlock(block, blockModels, BlocksPM.MARBLE_HALLOWED.get()));

        // Generate device blocks
        this.createSimpleExistingBlock(BlocksPM.ARCANE_WORKBENCH.get(), blockModels);
        this.createHorizontalExistingBlock(BlocksPM.WAND_ASSEMBLY_TABLE.get(), blockModels);
        this.createSimpleExistingBlock(BlocksPM.WOOD_TABLE.get(), blockModels);
        this.createHorizontalExistingBlockWithRightHandAdjustments(BlocksPM.ANALYSIS_TABLE.get(), blockModels);
        this.createEssenceFurnaceBlock(BlocksPM.ESSENCE_FURNACE.get(), blockModels);
        this.createCalcinatorBlock(BlocksPM.CALCINATOR_BASIC.get(), blockModels, TexturedModel.ORIENTABLE);
        this.createCalcinatorBlock(BlocksPM.CALCINATOR_ENCHANTED.get(), blockModels, TexturedModel.ORIENTABLE);
        this.createCalcinatorBlock(BlocksPM.CALCINATOR_FORBIDDEN.get(), blockModels, TexturedModel.ORIENTABLE);
        this.createCalcinatorBlock(BlocksPM.CALCINATOR_HEAVENLY.get(), blockModels, TexturedModel.ORIENTABLE);
        this.createHorizontalExistingBlockWithRightHandAdjustments(BlocksPM.WAND_INSCRIPTION_TABLE.get(), blockModels);
        this.createSpellcraftingAltarBlock(BlocksPM.SPELLCRAFTING_ALTAR.get(), blockModels);
        this.createSimpleExistingBlock(BlocksPM.WAND_CHARGER.get(), blockModels);
        this.createHorizontalExistingBlockWithRightHandAdjustments(BlocksPM.RESEARCH_TABLE.get(), blockModels);
        this.createLanternBlock(BlocksPM.SUNLAMP.get(), blockModels);
        this.createLanternBlock(BlocksPM.SPIRIT_LANTERN.get(), blockModels);
        this.createSimpleExistingBlock(BlocksPM.RITUAL_ALTAR.get(), blockModels);
        this.createSimpleExistingBlock(BlocksPM.OFFERING_PEDESTAL.get(), blockModels);
        this.createHorizontalExistingBlock(BlocksPM.RITUAL_LECTERN.get(), blockModels);
        this.createLitBlock(BlocksPM.INCENSE_BRAZIER.get(), blockModels);
        this.createBellBlock(BlocksPM.RITUAL_BELL.get(), blockModels);
        this.createFilledBlock(BlocksPM.BLOODLETTER.get(), blockModels);
        this.createSoulAnvilBlock(BlocksPM.SOUL_ANVIL.get(), blockModels);
        this.createRunescribingAltarBlock(BlocksPM.RUNESCRIBING_ALTAR_BASIC.get(), blockModels, BlocksPM.MARBLE.get());
        this.createRunescribingAltarBlock(BlocksPM.RUNESCRIBING_ALTAR_ENCHANTED.get(), blockModels, BlocksPM.MARBLE_ENCHANTED.get());
        this.createRunescribingAltarBlock(BlocksPM.RUNESCRIBING_ALTAR_FORBIDDEN.get(), blockModels, BlocksPM.MARBLE_SMOKED.get());
        this.createRunescribingAltarBlock(BlocksPM.RUNESCRIBING_ALTAR_HEAVENLY.get(), blockModels, BlocksPM.MARBLE_HALLOWED.get());
        this.createHorizontalExistingBlockWithRightHandAdjustments(BlocksPM.RUNECARVING_TABLE.get(), blockModels);
        this.createGrindstoneBlock(BlocksPM.RUNIC_GRINDSTONE.get(), blockModels);
        this.createHorizontalExistingBlock(BlocksPM.HONEY_EXTRACTOR.get(), blockModels);
        this.createGolemControllerBlock(BlocksPM.PRIMALITE_GOLEM_CONTROLLER.get(), blockModels, BlocksPM.PRIMALITE_BLOCK.get());
        this.createGolemControllerBlock(BlocksPM.HEXIUM_GOLEM_CONTROLLER.get(), blockModels, BlocksPM.HEXIUM_BLOCK.get());
        this.createGolemControllerBlock(BlocksPM.HALLOWSTEEL_GOLEM_CONTROLLER.get(), blockModels, BlocksPM.HALLOWSTEEL_BLOCK.get());
        this.createConcocterBlock(BlocksPM.CONCOCTER.get(), blockModels);
        this.createSanguineCrucibleBlock(BlocksPM.SANGUINE_CRUCIBLE.get(), blockModels);
        this.createHorizontalExistingBlock(BlocksPM.CELESTIAL_HARP.get(), blockModels);
        this.createHorizontalExistingBlock(BlocksPM.ENTROPY_SINK.get(), blockModels);
        this.createSimpleExistingBlock(BlocksPM.AUTO_CHARGER.get(), blockModels);
        this.createHorizontalExistingBlock(BlocksPM.ESSENCE_TRANSMUTER.get(), blockModels);
        this.createHorizontalExistingBlock(BlocksPM.DISSOLUTION_CHAMBER.get(), blockModels);
        this.createDirectionalExistingBlock(BlocksPM.ZEPHYR_ENGINE.get(), blockModels);
        this.createDirectionalExistingBlock(BlocksPM.VOID_TURBINE.get(), blockModels);
        this.createEssenceCaskBlock(BlocksPM.ESSENCE_CASK_ENCHANTED.get(), blockModels);
        this.createEssenceCaskBlock(BlocksPM.ESSENCE_CASK_FORBIDDEN.get(), blockModels);
        this.createEssenceCaskBlock(BlocksPM.ESSENCE_CASK_HEAVENLY.get(), blockModels);
        this.createHorizontalExistingBlock(BlocksPM.WAND_GLAMOUR_TABLE.get(), blockModels);
        this.createInfernalFurnaceBlock(BlocksPM.INFERNAL_FURNACE.get(), blockModels);
        this.createSimpleExistingBlock(BlocksPM.MANA_NEXUS.get(), blockModels);
        this.createSimpleExistingBlock(BlocksPM.MANA_SINGULARITY.get(), blockModels);
        this.createSimpleExistingBlock(BlocksPM.MANA_SINGULARITY_CREATIVE.get(), blockModels);
        this.createHorizontalExistingBlockWithRightHandAdjustments(BlocksPM.SCRIBE_TABLE.get(), blockModels);
        this.createManaConnectorBlock(BlocksPM.MANA_RELAY_BASIC.get(), blockModels);
        this.createManaConnectorBlock(BlocksPM.MANA_RELAY_ENCHANTED.get(), blockModels);
        this.createManaConnectorBlock(BlocksPM.MANA_RELAY_FORBIDDEN.get(), blockModels);
        this.createManaConnectorBlock(BlocksPM.MANA_RELAY_HEAVENLY.get(), blockModels);
        this.createManaConnectorBlock(BlocksPM.MANA_INJECTOR_BASIC.get(), blockModels);
        this.createManaConnectorBlock(BlocksPM.MANA_INJECTOR_ENCHANTED.get(), blockModels);
        this.createManaConnectorBlock(BlocksPM.MANA_INJECTOR_FORBIDDEN.get(), blockModels);
        this.createManaConnectorBlock(BlocksPM.MANA_INJECTOR_HEAVENLY.get(), blockModels);
        this.createHorizontalExistingBlock(BlocksPM.DESALINATOR.get(), blockModels);

        // Generate misc blocks
        this.createEmptyBlock(BlocksPM.CONSECRATION_FIELD.get(), blockModels);
        this.createEmptyBlock(BlocksPM.GLOW_FIELD.get(), blockModels);
        this.createEmptyBlock(BlocksPM.SOUL_GLOW_FIELD.get(), blockModels);
        this.createSaltWireBlock(BlocksPM.SALT_TRAIL.get(), blockModels, ItemsPM.REFINED_SALT.get());
        blockModels.createTrivialCube(BlocksPM.ROCK_SALT_ORE.get());
        blockModels.createTrivialCube(BlocksPM.QUARTZ_ORE.get());
        blockModels.createTrivialCube(BlocksPM.PRIMALITE_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.HEXIUM_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.HALLOWSTEEL_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.IGNYX_BLOCK.get());
        blockModels.createTrivialCube(BlocksPM.SALT_BLOCK.get());
        this.createCropCrossBlock(BlocksPM.TREEFOLK_SPROUT.get(), blockModels, BlockModelGenerators.PlantType.NOT_TINTED, ItemsPM.TREEFOLK_SEED.get());
        this.createHorizontalExistingBlockWithFlatItem(BlocksPM.ENDERWARD.get(), blockModels);

        // TODO Generate arcanometer blockstates
    }

    protected void executeItemModelGenerators(ItemModelGenerators itemModels) {
        // Generate crop items
        itemModels.generateFlatItem(ItemsPM.HYDROMELON_SLICE.get(), ModelTemplates.FLAT_ITEM);

        // Generate salted food items
        itemModels.generateFlatItem(ItemsPM.SALTED_BAKED_POTATO.get(), Items.BAKED_POTATO, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_COOKED_BEEF.get(), Items.COOKED_BEEF, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_COOKED_CHICKEN.get(), Items.COOKED_CHICKEN, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_COOKED_COD.get(), Items.COOKED_COD,ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_COOKED_MUTTON.get(), Items.COOKED_MUTTON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_COOKED_PORKCHOP.get(), Items.COOKED_PORKCHOP, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_COOKED_RABBIT.get(), Items.COOKED_RABBIT, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_COOKED_SALMON.get(), Items.COOKED_SALMON, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_BEETROOT_SOUP.get(), Items.BEETROOT_SOUP, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_MUSHROOM_STEW.get(), Items.MUSHROOM_STEW, ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALTED_RABBIT_STEW.get(), Items.RABBIT_STEW, ModelTemplates.FLAT_ITEM);

        // Generate mineral items
        itemModels.generateFlatItem(ItemsPM.IRON_GRIT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.GOLD_GRIT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.COPPER_GRIT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SALT_PINCH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.PRIMALITE_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.HEXIUM_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.HALLOWSTEEL_INGOT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.PRIMALITE_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.HEXIUM_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.HALLOWSTEEL_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.QUARTZ_NUGGET.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.ENERGIZED_AMETHYST.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.ENERGIZED_DIAMOND.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.ENERGIZED_EMERALD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.ENERGIZED_QUARTZ.get(), ModelTemplates.FLAT_ITEM);

        // Generate tool items
        itemModels.generateFlatItem(ItemsPM.PRIMALITE_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        this.generateTrident(ItemsPM.PRIMALITE_TRIDENT.get(), PrimaliteTridentSpecialRenderer.Unbaked.INSTANCE, itemModels);
        this.generateBow(ItemsPM.PRIMALITE_BOW.get(), itemModels);
        itemModels.generateFlatItem(ItemsPM.PRIMALITE_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.PRIMALITE_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.PRIMALITE_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.PRIMALITE_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFishingRod(ItemsPM.PRIMALITE_FISHING_ROD.get());
        this.generateShield(ItemsPM.PRIMALITE_SHIELD.get(), PrimaliteShieldSpecialRenderer.Unbaked.INSTANCE, itemModels);
        itemModels.generateFlatItem(ItemsPM.HEXIUM_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        this.generateTrident(ItemsPM.HEXIUM_TRIDENT.get(), HexiumTridentSpecialRenderer.Unbaked.INSTANCE, itemModels);
        this.generateBow(ItemsPM.HEXIUM_BOW.get(), itemModels);
        itemModels.generateFlatItem(ItemsPM.HEXIUM_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.HEXIUM_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.HEXIUM_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.HEXIUM_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFishingRod(ItemsPM.HEXIUM_FISHING_ROD.get());
        this.generateShield(ItemsPM.HEXIUM_SHIELD.get(), HexiumShieldSpecialRenderer.Unbaked.INSTANCE, itemModels);
        itemModels.generateFlatItem(ItemsPM.HALLOWSTEEL_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        this.generateTrident(ItemsPM.HALLOWSTEEL_TRIDENT.get(), HallowsteelTridentSpecialRenderer.Unbaked.INSTANCE, itemModels);
        this.generateBow(ItemsPM.HALLOWSTEEL_BOW.get(), itemModels);
        itemModels.generateFlatItem(ItemsPM.HALLOWSTEEL_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.HALLOWSTEEL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.HALLOWSTEEL_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.HALLOWSTEEL_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFishingRod(ItemsPM.HALLOWSTEEL_FISHING_ROD.get());
        this.generateShield(ItemsPM.HALLOWSTEEL_SHIELD.get(), HallowsteelShieldSpecialRenderer.Unbaked.INSTANCE, itemModels);
        itemModels.generateFlatItem(ItemsPM.FORBIDDEN_SWORD.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        this.generateTrident(ItemsPM.FORBIDDEN_TRIDENT.get(), ForbiddenTridentSpecialRenderer.Unbaked.INSTANCE, itemModels);
        this.generateBow(ItemsPM.FORBIDDEN_BOW.get(), itemModels);
        itemModels.generateFlatItem(ItemsPM.PRIMAL_SHOVEL.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.PRIMAL_PICKAXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.PRIMAL_AXE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFlatItem(ItemsPM.PRIMAL_HOE.get(), ModelTemplates.FLAT_HANDHELD_ITEM);
        itemModels.generateFishingRod(ItemsPM.PRIMAL_FISHING_ROD.get());
        itemModels.itemModelOutput.accept(ItemsPM.SACRED_SHIELD.get(), ItemModelUtils.conditional(ItemModelUtils.isUsingItem(),
                ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ItemsPM.SACRED_SHIELD.get(), "_blocking")),
                ItemModelUtils.plainModel(ModelLocationUtils.getModelLocation(ItemsPM.SACRED_SHIELD.get()))));
        this.generateSpelltomeItem(itemModels, ItemsPM.SPELLTOME_APPRENTICE.get(), ItemsPM.STATIC_BOOK.get());
        this.generateSpelltomeItem(itemModels, ItemsPM.SPELLTOME_ADEPT.get(), ItemsPM.STATIC_BOOK_UNCOMMON.get());
        this.generateSpelltomeItem(itemModels, ItemsPM.SPELLTOME_WIZARD.get(), ItemsPM.STATIC_BOOK_RARE.get());
        this.generateSpelltomeItem(itemModels, ItemsPM.SPELLTOME_ARCHMAGE.get(), ItemsPM.GRIMOIRE.get());
        this.generateManaOrbItem(itemModels, ItemsPM.MANA_ORB_APPRENTICE.get(), ItemsPM.APPRENTICE_WAND_GEM_ITEM.get());
        this.generateManaOrbItem(itemModels, ItemsPM.MANA_ORB_ADEPT.get(), ItemsPM.ADEPT_WAND_GEM_ITEM.get());
        this.generateManaOrbItem(itemModels, ItemsPM.MANA_ORB_WIZARD.get(), ItemsPM.WIZARD_WAND_GEM_ITEM.get());
        this.generateManaOrbItem(itemModels, ItemsPM.MANA_ORB_ARCHMAGE.get(), ItemsPM.ARCHMAGE_WAND_GEM_ITEM.get());

        // Generate client item definitions for the device blocks drawn by special renderers
        ManaFontBlock.getAll().forEach(block -> this.generateManaFontItem(itemModels, block));
        this.generateDeviceItem(itemModels, BlocksPM.MANA_RELAY_BASIC.get(), ManaRelaySpecialRenderer.Unbaked.INSTANCE);
        this.generateDeviceItem(itemModels, BlocksPM.MANA_RELAY_ENCHANTED.get(), ManaRelaySpecialRenderer.Unbaked.INSTANCE);
        this.generateDeviceItem(itemModels, BlocksPM.MANA_RELAY_FORBIDDEN.get(), ManaRelaySpecialRenderer.Unbaked.INSTANCE);
        this.generateDeviceItem(itemModels, BlocksPM.MANA_RELAY_HEAVENLY.get(), ManaRelaySpecialRenderer.Unbaked.INSTANCE);
        this.generateDeviceItem(itemModels, BlocksPM.MANA_INJECTOR_BASIC.get(), new ManaInjectorSpecialRenderer.Unbaked(MANA_INJECTOR_CYCLE_TIME));
        this.generateDeviceItem(itemModels, BlocksPM.MANA_INJECTOR_ENCHANTED.get(), new ManaInjectorSpecialRenderer.Unbaked(MANA_INJECTOR_CYCLE_TIME));
        this.generateDeviceItem(itemModels, BlocksPM.MANA_INJECTOR_FORBIDDEN.get(), new ManaInjectorSpecialRenderer.Unbaked(MANA_INJECTOR_CYCLE_TIME));
        this.generateDeviceItem(itemModels, BlocksPM.MANA_INJECTOR_HEAVENLY.get(), new ManaInjectorSpecialRenderer.Unbaked(MANA_INJECTOR_CYCLE_TIME));
        Identifier altarModelLoc = ModelLocationUtils.getModelLocation(BlocksPM.SPELLCRAFTING_ALTAR.get());
        itemModels.itemModelOutput.accept(BlocksPM.SPELLCRAFTING_ALTAR.get().asItem(), ItemModelUtils.composite(
                ItemModelUtils.plainModel(altarModelLoc),
                ItemModelUtils.specialModel(altarModelLoc, SpellcraftingAltarSpecialRenderer.Unbaked.INSTANCE)));

        // Generate mana arrow items
        ManaArrowItem.getManaArrows().forEach(item ->
                this.generateSourceTintedLayeredItem(itemModels, item, ResourceUtils.loc("mana_arrow_head").withPrefix("item/"), ResourceUtils.loc("mana_arrow_base").withPrefix("item/")));

        // Generate armor items
        this.generateTrimmableRobeItem(itemModels, ItemsPM.IMBUED_WOOL_HEAD.get(), EquipmentAssetsPM.IMBUED_WOOL, TRIM_PREFIX_ROBE_HELMET, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.IMBUED_WOOL_CHEST.get(), EquipmentAssetsPM.IMBUED_WOOL, TRIM_PREFIX_ROBE_CHESTPLATE, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.IMBUED_WOOL_LEGS.get(), EquipmentAssetsPM.IMBUED_WOOL, TRIM_PREFIX_ROBE_LEGGINGS, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.IMBUED_WOOL_FEET.get(), EquipmentAssetsPM.IMBUED_WOOL, TRIM_PREFIX_ROBE_BOOTS, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.SPELLCLOTH_HEAD.get(), EquipmentAssetsPM.SPELLCLOTH, TRIM_PREFIX_ROBE_HELMET, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.SPELLCLOTH_CHEST.get(), EquipmentAssetsPM.SPELLCLOTH, TRIM_PREFIX_ROBE_CHESTPLATE, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.SPELLCLOTH_LEGS.get(), EquipmentAssetsPM.SPELLCLOTH, TRIM_PREFIX_ROBE_LEGGINGS, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.SPELLCLOTH_FEET.get(), EquipmentAssetsPM.SPELLCLOTH, TRIM_PREFIX_ROBE_BOOTS, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.HEXWEAVE_HEAD.get(), EquipmentAssetsPM.HEXWEAVE, TRIM_PREFIX_ROBE_HELMET, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.HEXWEAVE_CHEST.get(), EquipmentAssetsPM.HEXWEAVE, TRIM_PREFIX_ROBE_CHESTPLATE, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.HEXWEAVE_LEGS.get(), EquipmentAssetsPM.HEXWEAVE, TRIM_PREFIX_ROBE_LEGGINGS, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.HEXWEAVE_FEET.get(), EquipmentAssetsPM.HEXWEAVE, TRIM_PREFIX_ROBE_BOOTS, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.SAINTSWOOL_HEAD.get(), EquipmentAssetsPM.SAINTSWOOL, TRIM_PREFIX_ROBE_HELMET, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.SAINTSWOOL_CHEST.get(), EquipmentAssetsPM.SAINTSWOOL, TRIM_PREFIX_ROBE_CHESTPLATE, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.SAINTSWOOL_LEGS.get(), EquipmentAssetsPM.SAINTSWOOL, TRIM_PREFIX_ROBE_LEGGINGS, false);
        this.generateTrimmableRobeItem(itemModels, ItemsPM.SAINTSWOOL_FEET.get(), EquipmentAssetsPM.SAINTSWOOL, TRIM_PREFIX_ROBE_BOOTS, false);
        itemModels.generateTrimmableItem(ItemsPM.PRIMALITE_HEAD.get(), EquipmentAssetsPM.PRIMALITE, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ItemsPM.PRIMALITE_CHEST.get(), EquipmentAssetsPM.PRIMALITE, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ItemsPM.PRIMALITE_LEGS.get(), EquipmentAssetsPM.PRIMALITE, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ItemsPM.PRIMALITE_FEET.get(), EquipmentAssetsPM.PRIMALITE, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
        itemModels.generateTrimmableItem(ItemsPM.HEXIUM_HEAD.get(), EquipmentAssetsPM.HEXIUM, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ItemsPM.HEXIUM_CHEST.get(), EquipmentAssetsPM.HEXIUM, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ItemsPM.HEXIUM_LEGS.get(), EquipmentAssetsPM.HEXIUM, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ItemsPM.HEXIUM_FEET.get(), EquipmentAssetsPM.HEXIUM, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);
        itemModels.generateTrimmableItem(ItemsPM.HALLOWSTEEL_HEAD.get(), EquipmentAssetsPM.HALLOWSTEEL, ItemModelGenerators.TRIM_PREFIX_HELMET, false);
        itemModels.generateTrimmableItem(ItemsPM.HALLOWSTEEL_CHEST.get(), EquipmentAssetsPM.HALLOWSTEEL, ItemModelGenerators.TRIM_PREFIX_CHESTPLATE, false);
        itemModels.generateTrimmableItem(ItemsPM.HALLOWSTEEL_LEGS.get(), EquipmentAssetsPM.HALLOWSTEEL, ItemModelGenerators.TRIM_PREFIX_LEGGINGS, false);
        itemModels.generateTrimmableItem(ItemsPM.HALLOWSTEEL_FEET.get(), EquipmentAssetsPM.HALLOWSTEEL, ItemModelGenerators.TRIM_PREFIX_BOOTS, false);

        // Generate miscellaneous items
        itemModels.generateFlatItem(ItemsPM.GRIMOIRE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.CREATIVE_GRIMOIRE.get(), ModelTemplates.FLAT_ITEM);
        var arcanometerBase = ItemModelUtils.rangeSelect(new ScanStateItemProperty(),
                ItemModelUtils.plainModel(ResourceUtils.loc("item/arcanometer_0")),
                new RangeSelectItemModel.Entry(0.0625F, ItemModelUtils.plainModel(ResourceUtils.loc("item/arcanometer_1"))),
                new RangeSelectItemModel.Entry(0.3125F, ItemModelUtils.plainModel(ResourceUtils.loc("item/arcanometer_2"))),
                new RangeSelectItemModel.Entry(0.5625F, ItemModelUtils.plainModel(ResourceUtils.loc("item/arcanometer_3"))),
                new RangeSelectItemModel.Entry(0.8125F, ItemModelUtils.plainModel(ResourceUtils.loc("item/arcanometer_4"))));
        itemModels.itemModelOutput.accept(ItemsPM.ARCANOMETER.get(), ItemModelUtils.composite(arcanometerBase,
                ItemModelUtils.specialModel(ModelLocationUtils.getModelLocation(ItemsPM.ARCANOMETER.get()), ArcanometerSpecialRenderer.Unbaked.INSTANCE)));
        itemModels.generateFlatItem(ItemsPM.MAGNIFYING_GLASS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.ALCHEMICAL_WASTE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.BLOODY_FLESH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.HALLOWED_ORB.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.HEARTWOOD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.ENCHANTED_INK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.ENCHANTED_INK_AND_QUILL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SEASCRIBE_PEN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.ROCK_SALT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.EARTHSHATTER_HAMMER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.MANA_PRISM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.TALLOW.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.BEESWAX.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.MANA_SALTS.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.MANAFRUIT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.INCENSE_STICK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SOUL_GEM.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SOUL_GEM_SLIVER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SPELLCLOTH.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.HEXWEAVE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SAINTSWOOL.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.MAGITECH_PARTS_BASIC.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.MAGITECH_PARTS_ENCHANTED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.MAGITECH_PARTS_FORBIDDEN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.MAGITECH_PARTS_HEAVENLY.get(), ModelTemplates.FLAT_ITEM);
        this.generateColorSelectItem(itemModels, ItemsPM.FLYING_CARPET.get(), DyeColor.WHITE);
        itemModels.generateFlatItem(ItemsPM.DREAM_VISION_TALISMAN.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.IGNYX.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.DOWSING_ROD.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.FOUR_LEAF_CLOVER.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.RECALL_STONE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.RUNIC_ARMOR_TRIM_SMITHING_TEMPLATE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.BASIC_WARDING_MODULE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.GREATER_WARDING_MODULE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SUPREME_WARDING_MODULE.get(), ModelTemplates.FLAT_ITEM);
        this.generatePixieHouseItem(itemModels, ItemsPM.PIXIE_HOUSE.get());
        this.generateSpellPylonItem(itemModels, EnchantedSpellPylonSpecialRenderer.Unbaked.INSTANCE, ItemsPM.ENCHANTED_SPELL_PYLON.get());
        this.generateSpellPylonItem(itemModels, ForbiddenSpellPylonSpecialRenderer.Unbaked.INSTANCE, ItemsPM.FORBIDDEN_SPELL_PYLON.get());
        this.generateSpellPylonItem(itemModels, HeavenlySpellPylonSpecialRenderer.Unbaked.INSTANCE, ItemsPM.HEAVENLY_SPELL_PYLON.get());

        // Generate knowledge items
        itemModels.generateFlatItem(ItemsPM.OBSERVATION_NOTES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.THEORY_NOTES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.MYSTICAL_RELIC.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.MYSTICAL_RELIC_FRAGMENT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.BLOOD_NOTES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.INFERNAL_NOTES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.VOID_NOTES.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SHEEP_TOME.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.WHITEBOARD.get(), ModelTemplates.FLAT_ITEM);

        // Generate essence items
        EssenceItem.getAllEssences().forEach(item -> itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM));

        // Generate rune items
        itemModels.generateFlatItem(ItemsPM.RUNE_UNATTUNED.get(), ModelTemplates.FLAT_ITEM);
        RuneItem.getAllRunes().forEach(item -> itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM));

        // Generate ambrosia items
        AmbrosiaItem.getAllAmbrosiasOfType(AmbrosiaItem.Type.BASIC).forEach(item ->
                this.generateSourceTintedLayeredItem(itemModels, item, ResourceUtils.loc("ambrosia_overlay").withPrefix("item/"), ResourceUtils.loc("ambrosia").withPrefix("item/")));
        AmbrosiaItem.getAllAmbrosiasOfType(AmbrosiaItem.Type.GREATER).forEach(item ->
                this.generateSourceTintedLayeredItem(itemModels, item, ResourceUtils.loc("ambrosia_overlay").withPrefix("item/"), ResourceUtils.loc("ambrosia_greater").withPrefix("item/")));
        AmbrosiaItem.getAllAmbrosiasOfType(AmbrosiaItem.Type.SUPREME).forEach(item ->
                this.generateSourceTintedLayeredItem(itemModels, item, ResourceUtils.loc("ambrosia_overlay").withPrefix("item/"), ResourceUtils.loc("ambrosia_supreme").withPrefix("item/")));

        // Generate attunement shackles items
        AttunementShacklesItem.getAllShackles().forEach(item ->
                this.generateSourceTintedLayeredItem(itemModels, item, ResourceUtils.loc("attunement_shackles_overlay").withPrefix("item/"), ResourceUtils.loc("attunement_shackles").withPrefix("item/")));

        // Generate humming artifact items
        itemModels.generateFlatItem(ItemsPM.HUMMING_ARTIFACT_UNATTUNED.get(), ModelTemplates.FLAT_ITEM);
        HummingArtifactItem.getAllHummingArtifacts().forEach(item ->
                this.generateSourceTintedLayeredItem(itemModels, item, ResourceUtils.loc("humming_artifact_glow").withPrefix("item/"), ResourceUtils.loc("humming_artifact_case").withPrefix("item/")));

        // Generate sanguine core items
        itemModels.generateFlatItem(ItemsPM.SANGUINE_CORE_BLANK.get(), ModelTemplates.FLAT_ITEM);
        SanguineCoreItem.getAllCores().forEach(item -> itemModels.generateFlatItem(item, ItemsPM.SANGUINE_CORE_BLANK.get(), ModelTemplates.FLAT_ITEM));

        // Generate concoction items
        itemModels.generateFlatItem(ItemsPM.SKYGLASS_FLASK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.BOMB_CASING.get(), ModelTemplates.FLAT_ITEM);
        this.generateConcoctionItem(itemModels, ItemsPM.CONCOCTION.get());
        this.generateConcoctionItem(itemModels, ItemsPM.ALCHEMICAL_BOMB.get());

        // Generate caster items
        itemModels.generateFlatItem(ItemsPM.SPELL_SCROLL_BLANK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.SPELL_SCROLL_FILLED.get(), ModelTemplates.FLAT_ITEM);
        itemModels.itemModelOutput.accept(ItemsPM.MUNDANE_WAND.get(), ItemModelUtils.specialModel(
                ModelLocationUtils.getModelLocation(ItemsPM.MUNDANE_WAND.get()), MundaneWandSpecialRenderer.Unbaked.INSTANCE));
        itemModels.itemModelOutput.accept(ItemsPM.MODULAR_WAND.get(), ItemModelUtils.specialModel(
                ModelLocationUtils.getModelLocation(ItemsPM.MODULAR_WAND.get()), ModularWandSpecialRenderer.Unbaked.INSTANCE));
        itemModels.itemModelOutput.accept(ItemsPM.MODULAR_STAFF.get(), ItemModelUtils.specialModel(
                ModelLocationUtils.getModelLocation(ItemsPM.MODULAR_STAFF.get()), ModularWandSpecialRenderer.Unbaked.INSTANCE));

        // Generate client item definitions for the component models drawn by the wand special renderers
        this.registerPartClientItem(itemModels, ResourceUtils.loc("mundane_wand_core"));
        WandCore.getAllWandCores().forEach(core -> {
            this.registerPartClientItem(itemModels, core.getWandModelResourceLocationNamespace());
            this.registerPartClientItem(itemModels, core.getStaffModelResourceLocationNamespace());
        });
        WandCap.getAllWandCaps().forEach(cap -> {
            this.registerPartClientItem(itemModels, cap.getWandModelResourceLocationNamespace());
            this.registerPartClientItem(itemModels, cap.getStaffModelResourceLocationNamespace());
        });
        WandGem.getAllWandGems().forEach(gem -> this.registerPartClientItem(itemModels, gem.getModelResourceLocationNamespace()));

        // Generate wand component items
        WandCoreItem.getAllCores().forEach(item -> itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM));
        StaffCoreItem.getAllCores().forEach(item -> itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM));
        WandCapItem.getAllCaps().forEach(item -> itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM));
        WandGemItem.getAllGems().forEach(item -> itemModels.generateFlatItem(item, ModelTemplates.FLAT_ITEM));

        // Generate spawn items
        this.generateSpawnItem(itemModels, ItemsPM.TREEFOLK_SPAWN_EGG.get(), 0x76440F, 0x007302);
        this.generateSpawnItem(itemModels, ItemsPM.PRIMALITE_GOLEM_SPAWN_EGG.get(), 0x27E1C7, 0x026278);
        this.generateSpawnItem(itemModels, ItemsPM.HEXIUM_GOLEM_SPAWN_EGG.get(), 0x791E29, 0x100736);
        this.generateSpawnItem(itemModels, ItemsPM.HALLOWSTEEL_GOLEM_SPAWN_EGG.get(), 0xFDFFE0, 0xEDE1A2);

        // Generate pixie and drained pixie items
        PixieItem.getAllPixies().forEach(item ->
                this.generateSourceTintedLayeredItem(itemModels, item, ResourceUtils.loc("pixie_overlay").withPrefix("item/"), ResourceUtils.loc("pixie").withPrefix("item/")));
        DrainedPixieItem.getAllDrainedPixies().forEach(item -> this.generateDrainedPixieItem(itemModels, item));

        // Generate book items
        itemModels.generateFlatItem(ItemsPM.STATIC_BOOK.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.STATIC_BOOK_UNCOMMON.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.STATIC_BOOK_RARE.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.STATIC_TABLET.get(), ItemsPM.MYSTICAL_RELIC.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.LORE_TABLET_FRAGMENT.get(), ItemsPM.MYSTICAL_RELIC_FRAGMENT.get(), ModelTemplates.FLAT_ITEM);
        itemModels.generateFlatItem(ItemsPM.LORE_TABLET_DIRTY.get(), ItemsPM.MYSTICAL_RELIC.get(), ModelTemplates.FLAT_ITEM);

        // Generate debug items
        itemModels.generateFlatItem(ItemsPM.TICK_STICK.get(), Items.STICK, ModelTemplates.FLAT_ITEM);
    }

    public static Identifier prefixForModSlotTrim(String slotName) {
        return ResourceUtils.loc("trims/items/" + slotName + "_trim");
    }

    public void generateTrimmableRobeItem(ItemModelGenerators itemModels, Item armor, ResourceKey<EquipmentAsset> equipmentAssetId, Identifier slotTrimPrefix, boolean hasDyedLayer) {
        Identifier modelLocation = ModelLocationUtils.getModelLocation(armor);
        Material itemTexture = TextureMapping.getItemTexture(armor);
        Material overlayTexture = TextureMapping.getItemTexture(armor, "_overlay");
        List<SelectItemModel.SwitchCase<ResourceKey<TrimMaterial>>> cases = new ArrayList<>(ROBE_TRIM_MATERIAL_MODELS.size());

        for (ItemModelGenerators.TrimMaterialData material : ROBE_TRIM_MATERIAL_MODELS) {
            Identifier trimModelLocation = modelLocation.withSuffix("_" + material.assets().base().suffix() + "_trim");
            Material trimOverlayTexture = new Material(slotTrimPrefix.withSuffix("_" + material.assets().assetId(equipmentAssetId).suffix()));
            ItemModel.Unbaked trimModel;
            if (hasDyedLayer) {
                itemModels.generateLayeredItem(trimModelLocation, itemTexture, overlayTexture, trimOverlayTexture);
                trimModel = ItemModelUtils.tintedModel(trimModelLocation, new Dye(-6265536));
            } else {
                itemModels.generateLayeredItem(trimModelLocation, itemTexture, trimOverlayTexture);
                trimModel = ItemModelUtils.plainModel(trimModelLocation);
            }

            cases.add(ItemModelUtils.when(material.materialKey(), trimModel));
        }

        ItemModel.Unbaked untrimmedModel;
        if (hasDyedLayer) {
            ModelTemplates.TWO_LAYERED_ITEM.create(modelLocation, TextureMapping.layered(itemTexture, overlayTexture), itemModels.modelOutput);
            untrimmedModel = ItemModelUtils.tintedModel(modelLocation, new Dye(-6265536));
        } else {
            ModelTemplates.FLAT_ITEM.create(modelLocation, TextureMapping.layer0(itemTexture), itemModels.modelOutput);
            untrimmedModel = ItemModelUtils.plainModel(modelLocation);
        }

        itemModels.itemModelOutput.accept(armor, ItemModelUtils.select(new TrimMaterialProperty(), untrimmedModel, cases));
    }

    private void generateSourceTintedLayeredItem(ItemModelGenerators itemModels, Item item, Identifier overlayModel, Identifier baseModel) {
        Identifier modelLoc = itemModels.generateLayeredItem(item, new Material(overlayModel), new Material(baseModel));
        itemModels.itemModelOutput.accept(item, ItemModelUtils.tintedModel(modelLoc, new SourceTint()));
    }

    private void generateConcoctionItem(ItemModelGenerators itemModels, Item item) {
        Identifier modelLoc = itemModels.generateLayeredItem(item, new Material(ModelLocationUtils.getModelLocation(item, "_overlay")), new Material(ModelLocationUtils.getModelLocation(item)));
        itemModels.addPotionTint(item, modelLoc);
    }

    private void generateSpawnItem(ItemModelGenerators itemModels, Item item, int baseColor, int overlayColor) {
        Identifier spawnEggLoc = ResourceUtils.loc("spawn_egg").withPrefix("item/");
        Identifier modelLoc = itemModels.generateLayeredItem(item, new Material(spawnEggLoc), new Material(spawnEggLoc.withSuffix("_overlay")));
        itemModels.itemModelOutput.accept(item, ItemModelUtils.tintedModel(modelLoc, new Constant(baseColor), new Constant(overlayColor)));
    }

    private void generateDrainedPixieItem(ItemModelGenerators itemModels, Item item) {
        Identifier modelLoc = ModelTemplates.FLAT_ITEM.create(ModelLocationUtils.getModelLocation(item), TextureMapping.layer0(new Material(ResourceUtils.loc("drained_pixie").withPrefix("item/"))), itemModels.modelOutput);
        itemModels.itemModelOutput.accept(item, ItemModelUtils.plainModel(modelLoc));
    }

    private void generateColorSelectItem(ItemModelGenerators itemModels, Item item, DyeColor defaultColor) {
        ItemModel.Unbaked defaultModel = null;
        Map<DyeColor, SelectItemModel.SwitchCase<DyeColor>> cases = new HashMap<>();
        for (DyeColor color : DyeColor.values()) {
            var wrapper = ItemModelUtils.plainModel(itemModels.createFlatItemModel(item, "_" + color.getName(), ModelTemplates.FLAT_ITEM));
            cases.put(color, new SelectItemModel.SwitchCase<>(List.of(color), wrapper));
            if (color.equals(defaultColor)) {
                defaultModel = wrapper;
            }
        }
        itemModels.itemModelOutput.accept(item, new SelectItemModel.Unbaked(
                Optional.empty(),
                new SelectItemModel.UnbakedSwitch<>(new StackDyeColor(), cases.entrySet().stream().sorted(Map.Entry.comparingByKey()).map(Map.Entry::getValue).toList()),
                Optional.ofNullable(defaultModel)));
    }

    private void generateBow(Item item, ItemModelGenerators itemModels) {
        // The vanilla method doesn't create a base flat model for some reason, just the pulling overrides
        itemModels.createFlatItemModel(item, ModelTemplates.BOW);
        itemModels.generateBow(item);
    }

    private void generateTrident(Item item, SpecialModelRenderer.Unbaked<?> specialModel, ItemModelGenerators itemModels) {
        ItemModel.Unbaked flatModel = ItemModelUtils.plainModel(itemModels.createFlatItemModel(item, ModelTemplates.FLAT_ITEM));
        Identifier inHandNormalModelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                .guiLight(UnbakedModel.GuiLight.FRONT)
                .transform(ItemDisplayContext.GUI, transform -> transform.translation(2, 3, 0).leftRotation(15, -25, -5).scale(0.65F))
                .transform(ItemDisplayContext.GROUND, transform -> transform.translation(4, 4, 2).leftRotation(0, 0, 0).scale(0.25F))
                .transform(ItemDisplayContext.FIXED, transform -> transform.translation(-2, 4, -5).leftRotation(0, 180, 0).scale(0.5F))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform.translation(13, 17, 1).leftRotation(0, 90, -25).scale(1F))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform.translation(3, 17, 12).leftRotation(0, 60, 0).scale(1F))
                // FIXME Should these transforms use rightRotation instead of leftRotation?
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.translation(-3, 17, 1).leftRotation(0, -90, 25).scale(1F))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.translation(11, 17, -2).leftRotation(0, 60, 0).scale(1F))
                .createWithSuffix(item, "_in_hand", TextureMapping.particle(TextureMapping.getItemTexture(item)), itemModels.modelOutput);
        ItemModel.Unbaked inHandNormalModel = ItemModelUtils.specialModel(inHandNormalModelLoc, specialModel);
        Identifier inHandThrowingModelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                .guiLight(UnbakedModel.GuiLight.FRONT)
                .transform(ItemDisplayContext.GUI, transform -> transform.translation(2, 3, 0).leftRotation(15, -25, -5).scale(0.65F))
                .transform(ItemDisplayContext.GROUND, transform -> transform.translation(4, 4, 2).leftRotation(0, 0, 0).scale(0.25F))
                .transform(ItemDisplayContext.FIXED, transform -> transform.translation(-2, 4, -5).leftRotation(0, 180, 0).scale(0.5F))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform.translation(13, 17, 1).leftRotation(0, 90, -25).scale(1F))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform.translation(8, -17, -7).leftRotation(0, 90, 180).scale(1F))
                // FIXME Should these transforms use rightRotation instead of leftRotation?
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.translation(-3, 17, 1).leftRotation(0, -90, 25).scale(1F))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.translation(8, -17, 9).leftRotation(0, 90, 180).scale(1F))
                .createWithSuffix(item, "_throwing", TextureMapping.particle(TextureMapping.getItemTexture(item)), itemModels.modelOutput);
        ItemModel.Unbaked inHandThrowingModel = ItemModelUtils.specialModel(inHandThrowingModelLoc, specialModel);
        ItemModel.Unbaked inHandModel = ItemModelUtils.conditional(TridentSpecialRenderer.DEFAULT_TRANSFORMATION, ItemModelUtils.isUsingItem(), inHandThrowingModel, inHandNormalModel);
        itemModels.itemModelOutput.accept(item, ItemModelGenerators.createFlatModelDispatch(flatModel, inHandModel));
    }

    private void generateShield(Item item, SpecialModelRenderer.Unbaked<?> specialModel, ItemModelGenerators itemModels) {
        Identifier normalModelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                .parent(Identifier.withDefaultNamespace("builtin/entity"))
                .guiLight(UnbakedModel.GuiLight.FRONT)
                .transform(ItemDisplayContext.GUI, transform -> transform.translation(2, 3, 0).leftRotation(15, -25, -5).scale(0.65F))
                .transform(ItemDisplayContext.GROUND, transform -> transform.translation(4, 4, 2).scale(0.25F))
                .transform(ItemDisplayContext.FIXED, transform -> transform.translation(-2, 4, -5).leftRotation(0, 180, 0).scale(0.5F))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform.translation(10, 0, -10).leftRotation(0, 180, 5).scale(1.25F))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform.translation(10, 6, 12).leftRotation(0, 90, 180))
                // FIXME Should these transforms use rightRotation instead of leftRotation?
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.translation(-10, 2, -10).leftRotation(0, 180, 5).scale(1.25F))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.translation(10, 6, -4).leftRotation(0, 90, 180))
                .create(item, TextureMapping.particle(TextureMapping.getItemTexture(item)), itemModels.modelOutput);
        ItemModel.Unbaked normal = ItemModelUtils.specialModel(normalModelLoc, specialModel);
        Identifier blockingModelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                .parent(Identifier.withDefaultNamespace("builtin/entity"))
                .guiLight(UnbakedModel.GuiLight.FRONT)
                .transform(ItemDisplayContext.GUI, transform -> transform.translation(2, 3, 0).leftRotation(15, -25, -5).scale(0.65F))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform.translation(5, 5, -11).leftRotation(0, 180, -5).scale(1.25F))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform.translation(13.51F, 3, 5).leftRotation(45, 135, 0))
                // FIXME Should these transforms use rightRotation instead of leftRotation?
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.translation(-15, 5, -11).leftRotation(0, 180, -5).scale(1.25F))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.translation(3.51F, 11, -2).leftRotation(45, 135, 0))
                .createWithSuffix(item, "_blocking", TextureMapping.particle(TextureMapping.getItemTexture(item)), itemModels.modelOutput);
        ItemModel.Unbaked blocking = ItemModelUtils.specialModel(blockingModelLoc, specialModel);
        itemModels.itemModelOutput.accept(item, ItemModelUtils.conditional(ShieldSpecialRenderer.DEFAULT_TRANSFORMATION, ItemModelUtils.isUsingItem(), blocking, normal));
    }

    /** Book openness (in degrees) that the old spelltome renderer used while the tome was held in first person */
    private static final float SPELLTOME_OPEN_DEGREES = 71.62F;
    /** Length in ticks of the mana injector's bob animation, matching ManaInjectorTER.CYCLE_DURATION */
    private static final double MANA_INJECTOR_CYCLE_TIME = 40D;

    /**
     * Register a client item definition under an arbitrary identifier, rather than for a registered item.
     * Used for the wand component models resolved by id at render time. Platform-specific because the
     * vanilla ItemModelOutput is keyed by item; NeoForge patches in an identifier-keyed overload.
     */
    protected abstract void registerClientItem(ItemModelGenerators itemModels, Identifier id, ItemModel.Unbaked model);

    private void registerPartClientItem(ItemModelGenerators itemModels, Identifier modelId) {
        this.registerClientItem(itemModels, modelId, ItemModelUtils.plainModel(modelId));
    }

    private void generateDeviceItem(ItemModelGenerators itemModels, Block block, SpecialModelRenderer.Unbaked<?> unbaked) {
        itemModels.itemModelOutput.accept(block.asItem(), ItemModelUtils.specialModel(ModelLocationUtils.getModelLocation(block), unbaked));
    }

    private void generateManaFontItem(ItemModelGenerators itemModels, Block block) {
        Identifier itemModelLoc = this.deviceTransforms(Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                        .parent(ModelLocationUtils.getModelLocation(block)))
                .createWithSuffix(block, "_item", TextureMappingsPM::empty, itemModels.modelOutput);
        itemModels.itemModelOutput.accept(block.asItem(), ItemModelUtils.composite(
                ItemModelUtils.plainModel(itemModelLoc),
                ItemModelUtils.specialModel(itemModelLoc, ManaFontSpecialRenderer.Unbaked.INSTANCE)));
    }

    private IModelTemplateExtender deviceTransforms(IModelTemplateExtender extender) {
        return extender
                .transform(ItemDisplayContext.GUI, transform -> transform.leftRotation(30, 225, 0).translation(0, 0, 0).scale(0.625F))
                .transform(ItemDisplayContext.GROUND, transform -> transform.leftRotation(0, 0, 0).translation(0, 3F, 0).scale(0.25F))
                .transform(ItemDisplayContext.FIXED, transform -> transform.leftRotation(0, 0, 0).translation(0, 0, 0).scale(0.5F))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform.leftRotation(0, 225, 0).translation(0, 0, 0).scale(0.40F))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.leftRotation(0, 45, 0).translation(0, 0, 0).scale(0.40F))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.leftRotation(75, 45, 0).translation(0, 2.5F, 0).scale(0.375F));
    }

    private void generatePixieHouseItem(ItemModelGenerators itemModels, Item item) {
        Identifier itemModelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                .parent(Identifier.withDefaultNamespace("builtin/entity"))
                .guiLight(UnbakedModel.GuiLight.FRONT)
                .transform(ItemDisplayContext.GUI, transform -> transform.translation(2, 3, 0).leftRotation(15, -25, -5).scale(0.65F))
                .transform(ItemDisplayContext.GROUND, transform -> transform.translation(4, 4, 2).leftRotation(0, 0, 0).scale(0.25F))
                .transform(ItemDisplayContext.FIXED, transform -> transform.translation(-2, 4, -5).leftRotation(0, 180, 0).scale(0.5F))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform.translation(-2, 7, 0).leftRotation(0, 0, 5).scale(0.7F))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform.translation(6, 12, 5.75F).leftRotation(0, 90, 0).scale(0.7F))
                // FIXME Should these transforms use rightRotation instead of leftRotation?
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.translation(7, 7, 0).leftRotation(0, 0, 5).scale(0.7F))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.translation(6, 12, -3.75F).leftRotation(0, 90, 0).scale(0.7F))
                .create(item, TextureMapping.particle(Blocks.OAK_LOG), itemModels.modelOutput);
        itemModels.itemModelOutput.accept(item, ItemModelUtils.specialModel(
                itemModelLoc, PixieHouseSpecialRenderer.DEFAULT_TRANSFORMATION, PixieHouseSpecialRenderer.Unbaked.INSTANCE));
    }

    private void generateSpellPylonItem(ItemModelGenerators itemModels, NoDataSpecialModelRenderer.Unbaked specialModel, Item item) {
        Identifier itemModelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                .parent(Identifier.withDefaultNamespace("builtin/entity"))
                .guiLight(UnbakedModel.GuiLight.FRONT)
                .transform(ItemDisplayContext.GUI, transform -> transform.translation(2, 3, 0).leftRotation(15, -25, -5).scale(0.65F))
                .transform(ItemDisplayContext.GROUND, transform -> transform.translation(4, 4, 2).leftRotation(0, 0, 0).scale(0.25F))
                .transform(ItemDisplayContext.FIXED, transform -> transform.translation(-2, 4, -5).leftRotation(0, 180, 0).scale(0.5F))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform.translation(-2, 7, 0).leftRotation(0, 0, 5).scale(0.7F))
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND, transform -> transform.translation(6, 12, 5.75F).leftRotation(0, 90, 0).scale(0.7F))
                // FIXME Should these transforms use rightRotation instead of leftRotation?
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.translation(7, 7, 0).leftRotation(0, 0, 5).scale(0.7F))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.translation(6, 12, -3.75F).leftRotation(0, 90, 0).scale(0.7F))
                .create(item, TextureMapping.particle(Blocks.DIAMOND_BLOCK), itemModels.modelOutput);
        itemModels.itemModelOutput.accept(item, ItemModelUtils.specialModel(
                itemModelLoc, AbstractSpellPylonSpecialRenderer.DEFAULT_TRANSFORMATION, specialModel));
    }

    private void generateManaOrbItem(ItemModelGenerators itemModels, Item item, Item particleItem) {
        Identifier modelLoc = ModelTemplatesPM.MANA_ORB.create(item, TextureMapping.particleFromItem(particleItem), itemModels.modelOutput);
        itemModels.itemModelOutput.accept(item, ItemModelUtils.specialModel(modelLoc, new ManaOrbSpecialRenderer.Unbaked(true)));
    }

    private void generateSpelltomeItem(ItemModelGenerators itemModels, Item item, Item particleItem) {
        Identifier modelLoc = ModelTemplatesPM.SPELLTOME.create(item, TextureMapping.particleFromItem(particleItem), itemModels.modelOutput);
        // The tome sits open in a reader's hands but rests closed everywhere else, as under the old renderer
        var openTome = ItemModelUtils.specialModel(modelLoc, new SpelltomeSpecialRenderer.Unbaked(SPELLTOME_OPEN_DEGREES, 0.1F, 0.9F));
        var closedTome = ItemModelUtils.specialModel(modelLoc, new SpelltomeSpecialRenderer.Unbaked(0F, 0.1F, 0.9F));
        itemModels.itemModelOutput.accept(item, ItemModelUtils.select(new DisplayContext(), closedTome,
                ItemModelUtils.when(List.of(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, ItemDisplayContext.FIRST_PERSON_RIGHT_HAND), openTome)));
    }

    private void createEmptyBlock(Block block, BlockModelGenerators blockModels) {
        this.createSimpleExistingBlock(block, blockModels, ResourceUtils.loc("block/empty"));
    }

    private void createSimpleExistingBlock(Block block, BlockModelGenerators blockModels, Identifier modelLoc) {
        MultiVariant variant = BlockModelGenerators.plainVariant(modelLoc);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, variant));
    }

    private void createSimpleExistingBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = ModelLocationUtils.getModelLocation(block);
        this.createSimpleExistingBlock(block, blockModels, modelLoc);
    }

    private void createHorizontalExistingBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = ModelLocationUtils.getModelLocation(block);
        MultiVariant variant = BlockModelGenerators.plainVariant(modelLoc);
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, variant).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    private void createHorizontalExistingBlockWithFlatItem(Block block, BlockModelGenerators blockModels) {
        blockModels.registerSimpleFlatItemModel(block.asItem());
        this.createHorizontalExistingBlock(block, blockModels);
    }

    private void createHorizontalExistingBlockWithRightHandAdjustments(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                .parent(ModelLocationUtils.getModelLocation(block, "_base"))
                // FIXME Should these transforms use rightRotation instead of leftRotation?
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.translation(0, 2.5F, 0).leftRotation(75, 135, 0).scale(0.375F))
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.translation(0, 0, 0).leftRotation(0, 135, 0).scale(0.4F))
                .create(block, TextureMappingsPM::empty, blockModels.modelOutput);
        MultiVariant variant = BlockModelGenerators.plainVariant(modelLoc);
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, variant).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    private void createDirectionalExistingBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = ModelLocationUtils.getModelLocation(block);
        MultiVariant variant = BlockModelGenerators.plainVariant(modelLoc);
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, variant).with(BlockModelGenerators.ROTATIONS_COLUMN_WITH_FACING));
    }

    private void generatePillarBlock(Block block, BlockModelGenerators blockModels) {
        MultiVariant baseMultiVariant = BlockModelGenerators.plainVariant(TexturedModelsPM.PILLAR.create(block, blockModels.modelOutput));
        MultiVariant bottomMultiVariant = BlockModelGenerators.plainVariant(TexturedModelsPM.PILLAR_BOTTOM.createWithSuffix(block, "_bottom", blockModels.modelOutput));
        MultiVariant topMultiVariant = BlockModelGenerators.plainVariant(TexturedModelsPM.PILLAR_TOP.createWithSuffix(block, "_top", blockModels.modelOutput));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(PillarBlock.PROPERTY_TYPE)
                        .select(PillarBlock.Type.BASE, baseMultiVariant)
                        .select(PillarBlock.Type.BOTTOM, bottomMultiVariant)
                        .select(PillarBlock.Type.TOP, topMultiVariant)));
    }

    private void createCarvedBookshelf(Block block, BlockModelGenerators blockModels) {
        MultiVariant multivariant = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(block));
        MultiPartGenerator multipartgenerator = MultiPartGenerator.multiPart(block);
        List.of(Pair.of(Direction.NORTH, BlockModelGenerators.NOP), Pair.of(Direction.EAST, BlockModelGenerators.Y_ROT_90), Pair.of(Direction.SOUTH, BlockModelGenerators.Y_ROT_180), Pair.of(Direction.WEST, BlockModelGenerators.Y_ROT_270)).forEach((pair) -> {
            Direction direction = pair.getFirst();
            VariantMutator variantmutator = pair.getSecond();
            Condition condition = BlockModelGenerators.condition().term(BlockStateProperties.HORIZONTAL_FACING, direction).build();
            multipartgenerator.with(condition, multivariant.with(variantmutator).with(BlockModelGenerators.UV_LOCK));
            this.addSlotStateAndRotationVariants(block, blockModels, multipartgenerator, condition, variantmutator);
        });
        blockModels.blockStateOutput.accept(multipartgenerator);
        TexturedModelsPM.CARVED_BOOKSHELF.create(block, blockModels.modelOutput);
        blockModels.registerSimpleItemModel(block, TexturedModelsPM.CARVED_BOOKSHELF_INVENTORY.createWithSuffix(block, "_inventory", blockModels.modelOutput));
        BlockModelGenerators.CHISELED_BOOKSHELF_SLOT_MODEL_CACHE.clear();
    }

    private void addSlotStateAndRotationVariants(Block block, BlockModelGenerators blockModels, MultiPartGenerator generator, Condition condition, VariantMutator rotation) {
        List.of(Pair.of(BlockStateProperties.SLOT_0_OCCUPIED, ModelTemplates.CHISELED_BOOKSHELF_SLOT_TOP_LEFT), Pair.of(BlockStateProperties.SLOT_1_OCCUPIED, ModelTemplates.CHISELED_BOOKSHELF_SLOT_TOP_MID), Pair.of(BlockStateProperties.SLOT_2_OCCUPIED, ModelTemplates.CHISELED_BOOKSHELF_SLOT_TOP_RIGHT), Pair.of(BlockStateProperties.SLOT_3_OCCUPIED, ModelTemplates.CHISELED_BOOKSHELF_SLOT_BOTTOM_LEFT), Pair.of(BlockStateProperties.SLOT_4_OCCUPIED, ModelTemplates.CHISELED_BOOKSHELF_SLOT_BOTTOM_MID), Pair.of(BlockStateProperties.SLOT_5_OCCUPIED, ModelTemplates.CHISELED_BOOKSHELF_SLOT_BOTTOM_RIGHT)).forEach((pair) -> {
            BooleanProperty booleanproperty = pair.getFirst();
            ModelTemplate modeltemplate = pair.getSecond();
            this.addBookSlotModel(block, blockModels, generator, condition, rotation, booleanproperty, modeltemplate, true);
            this.addBookSlotModel(block, blockModels, generator, condition, rotation, booleanproperty, modeltemplate, false);
        });
    }

    private void addBookSlotModel(Block block, BlockModelGenerators blockModels, MultiPartGenerator generator, Condition condition, VariantMutator rotation, BooleanProperty hasBookProperty, ModelTemplate template, boolean hasBook) {
        String suffix = hasBook ? "_occupied" : "_empty";
        TextureMapping texturemapping = new TextureMapping().put(TextureSlot.TEXTURE, TextureMapping.getBlockTexture(block, suffix));
        BlockModelGenerators.BookSlotModelCacheKey blockmodelgenerators$bookslotmodelcachekey = new BlockModelGenerators.BookSlotModelCacheKey(template, suffix);
        MultiVariant multivariant = BlockModelGenerators.plainVariant(BlockModelGenerators.CHISELED_BOOKSHELF_SLOT_MODEL_CACHE.computeIfAbsent(blockmodelgenerators$bookslotmodelcachekey, _ -> template.createWithSuffix(block, suffix, texturemapping, blockModels.modelOutput)));
        generator.with(new CombinedCondition(CombinedCondition.Operation.AND, List.of(condition, BlockModelGenerators.condition().term(hasBookProperty, hasBook).build())), multivariant.with(rotation));
    }

    private PhasingWoodProvider phasingWoodProvider(Block block, BlockModelGenerators blockModels) {
        return new PhasingWoodProvider(PhasingTextureMapping.logColumn(block), blockModels);
    }

    private PhasingBlockFamilyProvider phasingFamily(Block block, Function<Block, PhasingTextureMapping> textureMapping, BlockModelGenerators blockModels) {
        return new PhasingBlockFamilyProvider(textureMapping.apply(block), blockModels).fullBlock(block, ModelTemplates.CUBE_COLUMN);
    }

    private void createPhasingLeaves(Block block, BlockModelGenerators blockModels) {
        var propertyDispatch = PropertyDispatch.initial(IPhasingBlock.PHASE);
        PhasingTextureMapping leavesMapping = PhasingTextureMapping.leaves(block);
        Arrays.stream(TimePhase.values()).forEach(phase -> {
            Identifier modelId = Services.MODEL_TEMPLATES.extend(ModelTemplates.LEAVES)
                    .createWithSuffix(block, "_" + phase, leavesMapping.resolve(phase), blockModels.modelOutput);
            propertyDispatch.select(phase, BlockModelGenerators.plainVariant(modelId));
            if (phase == TimePhase.FULL) {
                blockModels.registerSimpleItemModel(block, modelId);
            }
        });
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(propertyDispatch));
    }

    private void createPhasingPillarBlock(Block block, BlockModelGenerators blockModels) {
        var dispatch = PropertyDispatch.initial(IPhasingBlock.PHASE, PillarBlock.PROPERTY_TYPE);
        Arrays.stream(TimePhase.values()).forEach(phase -> {
            Arrays.stream(PillarBlock.Type.values()).forEach(type -> {
                PhasingTextureMapping pillarMapping = PhasingTextureMapping.pillar(block, type);
                Identifier modelId = Services.MODEL_TEMPLATES.extend(this.getPillarModelTemplate(type))
                        .createWithSuffix(block, "_" + (type == PillarBlock.Type.BASE ? "" : (type + "_")) + phase, pillarMapping.resolve(phase), blockModels.modelOutput);
                dispatch.select(phase, type, BlockModelGenerators.plainVariant(modelId));
                if (phase == TimePhase.FULL && type == PillarBlock.Type.BASE) {
                    blockModels.registerSimpleItemModel(block, modelId);
                }
            });
        });
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block).with(dispatch));
    }

    private ModelTemplate getPillarModelTemplate(PillarBlock.Type type) {
        return switch (type) {
            case BASE -> ModelTemplatesPM.PILLAR;
            case TOP -> ModelTemplatesPM.PILLAR_TOP;
            case BOTTOM -> ModelTemplatesPM.PILLAR_BOTTOM;
        };
    }

    private void createEmberflowerBlock(BlockModelGenerators blockModels) {
        blockModels.registerSimpleFlatItemModel(BlocksPM.EMBERFLOWER.get(), "_front");
        MultiVariant topModel = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(BlocksPM.EMBERFLOWER.get(), "_top"));
        MultiVariant bottomModel = BlockModelGenerators.plainVariant(
                blockModels.createSuffixedVariant(BlocksPM.EMBERFLOWER.get(), "_bottom", BlockModelGenerators.PlantType.NOT_TINTED.getCross(), TextureMapping::cross)
        );
        blockModels.createDoubleBlock(BlocksPM.EMBERFLOWER.get(), topModel, bottomModel);
    }

    private void createSkyglassBlocks(Block glassBlock, Block paneBlock, BlockModelGenerators blockModels) {
        // Define block models and states for full glass block
        Map<ModelConnection, Identifier> glassModelIds = ModelConnectionSets.CUBE.modelConnections().stream().collect(Collectors.toMap(
                modelConnection -> modelConnection,
                modelConnection -> modelConnection.extendModel(ResourceUtils.loc("block/skyglass"))
                        .createWithSuffix(glassBlock, modelConnection.suffix(), TextureMappingsPM.connected(glassBlock, modelConnection).forceAllTranslucent(), blockModels.modelOutput)));
        Identifier variantZeroLoc = glassModelIds.get(ModelConnections.ZERO);
        Map<ModelConnection, MultiVariant> glassVariants = glassModelIds.entrySet().stream().collect(Collectors.toMap(
                Map.Entry::getKey,
                entry -> BlockModelGenerators.plainVariant(entry.getValue())
        ));
        blockModels.blockStateOutput.accept(ModelConnectionSets.CUBE.generatorFactory().apply(glassBlock, glassVariants));
        blockModels.registerSimpleItemModel(glassBlock, variantZeroLoc);

        // Define block states and models for pane
        Map<ModelConnection, MultiVariant> paneVariants = ModelConnectionSets.PANE.modelConnections().stream().collect(Collectors.toMap(
                modelConnection -> modelConnection,
                modelConnection -> BlockModelGenerators.plainVariant(
                        modelConnection.extendModel(ResourceUtils.loc("block/skyglass_pane"))
                            .createWithSuffix(paneBlock, modelConnection.suffix(), TextureMappingsPM.connected(paneBlock, modelConnection).forceAllTranslucent(), blockModels.modelOutput))));
        blockModels.blockStateOutput.accept(ModelConnectionSets.PANE.generatorFactory().apply(paneBlock, paneVariants));
        blockModels.registerSimpleItemModel(paneBlock.asItem(), blockModels.createFlatItemModelWithBlockTexture(paneBlock.asItem(), glassBlock));
    }

    private void createStainedSkyglassBlocks(StainedSkyglassBlock glassBlock, StainedSkyglassPaneBlock paneBlock, BlockModelGenerators blockModels) {
        // Define block models and states for full glass block
        Map<ModelConnection, Identifier> glassModelIds = ModelConnectionSets.CUBE.modelConnections().stream().collect(Collectors.toMap(
                modelConnection -> modelConnection,
                modelConnection -> modelConnection.extendModel(ResourceUtils.loc("block/stained_skyglass"))
                        .createWithSuffix(glassBlock, modelConnection.suffix(), TextureMappingsPM.connected(ResourceUtils.loc("stained_skyglass"), modelConnection).forceAllTranslucent(), blockModels.modelOutput)));
        Identifier variantZeroLoc = glassModelIds.get(ModelConnections.ZERO);
        Map<ModelConnection, MultiVariant> glassVariants = glassModelIds.entrySet().stream().collect(Collectors.toMap(
                Map.Entry::getKey,
                entry -> BlockModelGenerators.plainVariant(entry.getValue())
        ));
        blockModels.blockStateOutput.accept(ModelConnectionSets.CUBE.generatorFactory().apply(glassBlock, glassVariants));
        blockModels.registerSimpleTintedItemModel(glassBlock, variantZeroLoc, ItemModelUtils.constantTint(glassBlock.getColor().getFireworkColor()));

        // Define block states and models for pane
        Map<ModelConnection, MultiVariant> paneVariants = ModelConnectionSets.PANE.modelConnections().stream().collect(Collectors.toMap(
                modelConnection -> modelConnection,
                modelConnection -> BlockModelGenerators.plainVariant(
                        modelConnection.extendModel(ResourceUtils.loc("block/stained_skyglass_pane"))
                            .createWithSuffix(paneBlock, modelConnection.suffix(), TextureMappingsPM.connected(paneBlock, modelConnection).forceAllTranslucent(), blockModels.modelOutput))));
        blockModels.blockStateOutput.accept(ModelConnectionSets.PANE.generatorFactory().apply(paneBlock, paneVariants));
        blockModels.registerSimpleTintedItemModel(paneBlock, blockModels.createFlatItemModelWithBlockTexture(paneBlock.asItem(), glassBlock), ItemModelUtils.constantTint(paneBlock.getColor().getFireworkColor()));
    }

    private void createRitualCandleBlock(RitualCandleBlock block, BlockModelGenerators blockModels) {
        Identifier blockModel = ResourceUtils.loc("block/ritual_candle");
        MultiVariant variant = BlockModelGenerators.plainVariant(blockModel);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, variant));
        blockModels.registerSimpleTintedItemModel(block, blockModel, ItemModelUtils.constantTint(block.getColor().getFireworkColor()));
    }

    private void createManaFontBlock(Block block, BlockModelGenerators blockModels, Block textureSource) {
        Identifier modelId = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.MANA_FONT)
                .parent(ResourceUtils.loc("block/template_mana_font"))
                .create(block, TextureMappingsPM.manaFont(textureSource), blockModels.modelOutput);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, BlockModelGenerators.plainVariant(modelId)));
    }

    private void createEssenceFurnaceBlock(Block block, BlockModelGenerators blockModels) {
        MultiVariant normalVariant = BlockModelGenerators.plainVariant(ResourceUtils.loc("block/essence_furnace"));
        MultiVariant litVariant = BlockModelGenerators.plainVariant(ResourceUtils.loc("block/essence_furnace_on"));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(BlockModelGenerators.createBooleanModelDispatch(BlockStateProperties.LIT, litVariant, normalVariant))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    private void createCalcinatorBlock(Block block, BlockModelGenerators blockModels, TexturedModel.Provider modelProvider) {
        Material bottomTexture = TextureMapping.getBlockTexture(Blocks.FURNACE, "_top");
        MultiVariant normalVariant = BlockModelGenerators.plainVariant(modelProvider.get(block).updateTextures(t -> t.put(TextureSlot.BOTTOM, bottomTexture)).create(block, blockModels.modelOutput));
        Material litFrontTexture = TextureMapping.getBlockTexture(block, "_front_on");
        MultiVariant litVariant = BlockModelGenerators.plainVariant(modelProvider.get(block).updateTextures(t -> t.put(TextureSlot.FRONT, litFrontTexture).put(TextureSlot.BOTTOM, bottomTexture)).createWithSuffix(block, "_on", blockModels.modelOutput));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(BlockModelGenerators.createBooleanModelDispatch(BlockStateProperties.LIT, litVariant, normalVariant))
                .with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    private void createSpellcraftingAltarBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                .parent(ModelLocationUtils.getModelLocation(block, "_base"))    // FIXME Needs a builtin/entity parent in here somewhere?
                .transform(ItemDisplayContext.GUI, transform -> transform.leftRotation(30, 225, 0).translation(0, 0, 0).scale(0.625F))
                .transform(ItemDisplayContext.GROUND, transform -> transform.leftRotation(0, 0, 0).translation(0, 3F, 0).scale(0.25F))
                .transform(ItemDisplayContext.FIXED, transform -> transform.leftRotation(0, 0, 0).translation(0, 0, 0).scale(0.5F))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform.leftRotation(0, 225, 0).translation(0, 0, 0).scale(0.40F))
                // FIXME Should these transforms use rightRotation instead of leftRotation?
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.leftRotation(0, 45, 0).translation(0, 0, 0).scale(0.40F))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.leftRotation(75, 45, 0).translation(0, 2.5F, 0).scale(0.375F))
                .create(block, TextureMappingsPM::empty, blockModels.modelOutput);
        MultiVariant variant = BlockModelGenerators.plainVariant(modelLoc);
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, variant).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    private void createLanternBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = ModelLocationUtils.getModelLocation(block);
        EnumProperty<Direction> prop = SunlampBlock.ATTACHMENT;
        blockModels.registerSimpleFlatItemModel(block.asItem());
        blockModels.blockStateOutput.accept(MultiPartGenerator.multiPart(block)
                .with(BlockModelGenerators.condition(prop, Direction.DOWN), BlockModelGenerators.plainVariant(modelLoc.withSuffix("_ground_base")))
                .with(BlockModelGenerators.condition(prop, Direction.DOWN), BlockModelGenerators.plainVariant(modelLoc.withSuffix("_ground_chain_stub")))
                .with(BlockModelGenerators.condition().negatedTerm(prop, Direction.DOWN), BlockModelGenerators.plainVariant(modelLoc.withSuffix("_hanging_base")))
                .with(BlockModelGenerators.condition(prop, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST), BlockModelGenerators.plainVariant(modelLoc.withSuffix("_hanging_chain_stub")))
                .with(BlockModelGenerators.condition(prop, Direction.NORTH), BlockModelGenerators.plainVariant(modelLoc.withSuffix("_hanging_arm")))
                .with(BlockModelGenerators.condition(prop, Direction.EAST), BlockModelGenerators.plainVariant(modelLoc.withSuffix("_hanging_arm")).with(BlockModelGenerators.Y_ROT_90))
                .with(BlockModelGenerators.condition(prop, Direction.SOUTH), BlockModelGenerators.plainVariant(modelLoc.withSuffix("_hanging_arm")).with(BlockModelGenerators.Y_ROT_180))
                .with(BlockModelGenerators.condition(prop, Direction.WEST), BlockModelGenerators.plainVariant(modelLoc.withSuffix("_hanging_arm")).with(BlockModelGenerators.Y_ROT_270))
        );
    }

    private void createLitBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = ModelLocationUtils.getModelLocation(block);
        MultiVariant normalVariant = BlockModelGenerators.plainVariant(modelLoc);
        MultiVariant litVariant = BlockModelGenerators.plainVariant(modelLoc.withSuffix("_lit"));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(BlockModelGenerators.createBooleanModelDispatch(BlockStateProperties.LIT, litVariant, normalVariant))
        );
    }

    private void createBellBlock(Block block, BlockModelGenerators blockModels) {
        MultiVariant floor = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(block, "_floor"));
        MultiVariant ceiling = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(block, "_ceiling"));
        MultiVariant wall = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(block, "_wall"));
        MultiVariant betweenWalls = BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(block, "_between_walls"));
        blockModels.registerSimpleFlatItemModel(ItemsPM.RITUAL_BELL.get());
        blockModels.blockStateOutput
                .accept(
                        MultiVariantGenerator.dispatch(block)
                                .with(
                                        PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_FACING, BlockStateProperties.BELL_ATTACHMENT)
                                                .select(Direction.NORTH, BellAttachType.FLOOR, floor)
                                                .select(Direction.SOUTH, BellAttachType.FLOOR, floor.with(BlockModelGenerators.Y_ROT_180))
                                                .select(Direction.EAST, BellAttachType.FLOOR, floor.with(BlockModelGenerators.Y_ROT_90))
                                                .select(Direction.WEST, BellAttachType.FLOOR, floor.with(BlockModelGenerators.Y_ROT_270))
                                                .select(Direction.NORTH, BellAttachType.CEILING, ceiling)
                                                .select(Direction.SOUTH, BellAttachType.CEILING, ceiling.with(BlockModelGenerators.Y_ROT_180))
                                                .select(Direction.EAST, BellAttachType.CEILING, ceiling.with(BlockModelGenerators.Y_ROT_90))
                                                .select(Direction.WEST, BellAttachType.CEILING, ceiling.with(BlockModelGenerators.Y_ROT_270))
                                                .select(Direction.NORTH, BellAttachType.SINGLE_WALL, wall.with(BlockModelGenerators.Y_ROT_270))
                                                .select(Direction.SOUTH, BellAttachType.SINGLE_WALL, wall.with(BlockModelGenerators.Y_ROT_90))
                                                .select(Direction.EAST, BellAttachType.SINGLE_WALL, wall)
                                                .select(Direction.WEST, BellAttachType.SINGLE_WALL, wall.with(BlockModelGenerators.Y_ROT_180))
                                                .select(Direction.SOUTH, BellAttachType.DOUBLE_WALL, betweenWalls.with(BlockModelGenerators.Y_ROT_90))
                                                .select(Direction.NORTH, BellAttachType.DOUBLE_WALL, betweenWalls.with(BlockModelGenerators.Y_ROT_270))
                                                .select(Direction.EAST, BellAttachType.DOUBLE_WALL, betweenWalls)
                                                .select(Direction.WEST, BellAttachType.DOUBLE_WALL, betweenWalls.with(BlockModelGenerators.Y_ROT_180))
                                )
                );
    }

    private void createFilledBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = ModelLocationUtils.getModelLocation(block);
        MultiVariant emptyVariant = BlockModelGenerators.plainVariant(modelLoc);
        MultiVariant fullVariant = BlockModelGenerators.plainVariant(modelLoc.withSuffix("_full"));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(BlockModelGenerators.createBooleanModelDispatch(BloodletterBlock.FILLED, fullVariant, emptyVariant))
        );
    }

    private void createSoulAnvilBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = ModelLocationUtils.getModelLocation(block);
        MultiVariant cleanVariant = BlockModelGenerators.plainVariant(modelLoc);
        MultiVariant dirtyVariant = BlockModelGenerators.plainVariant(modelLoc.withSuffix("_dirty"));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_FACING, SoulAnvilBlock.DIRTY)
                        .select(Direction.SOUTH, false, cleanVariant)
                        .select(Direction.WEST, false, cleanVariant.with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.NORTH, false, cleanVariant.with(BlockModelGenerators.Y_ROT_180))
                        .select(Direction.EAST, false, cleanVariant.with(BlockModelGenerators.Y_ROT_270))
                        .select(Direction.SOUTH, true, dirtyVariant)
                        .select(Direction.WEST, true, dirtyVariant.with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.NORTH, true, dirtyVariant.with(BlockModelGenerators.Y_ROT_180))
                        .select(Direction.EAST, true, dirtyVariant.with(BlockModelGenerators.Y_ROT_270))
                )
        );
    }

    private void createRunescribingAltarBlock(Block block, BlockModelGenerators blockModels, Block textureSource) {
        Identifier modelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.RUNESCRIBING_ALTAR)
                .parent(ResourceUtils.loc("block/runescribing_altar"))
                .create(block, TextureMappingsPM.runescribingAltar(block, textureSource), blockModels.modelOutput);
        MultiVariant variant = BlockModelGenerators.plainVariant(modelLoc);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, variant));
    }

    private void createGrindstoneBlock(Block block, BlockModelGenerators blockModels) {
        blockModels.blockStateOutput
                .accept(
                        MultiVariantGenerator.dispatch(block, BlockModelGenerators.plainVariant(ModelLocationUtils.getModelLocation(block)))
                                .with(
                                        PropertyDispatch.modify(BlockStateProperties.ATTACH_FACE, BlockStateProperties.HORIZONTAL_FACING)
                                                .select(AttachFace.FLOOR, Direction.NORTH, BlockModelGenerators.NOP)
                                                .select(AttachFace.FLOOR, Direction.EAST, BlockModelGenerators.Y_ROT_90)
                                                .select(AttachFace.FLOOR, Direction.SOUTH, BlockModelGenerators.Y_ROT_180)
                                                .select(AttachFace.FLOOR, Direction.WEST, BlockModelGenerators.Y_ROT_270)
                                                .select(AttachFace.WALL, Direction.NORTH, BlockModelGenerators.X_ROT_90)
                                                .select(AttachFace.WALL, Direction.EAST, BlockModelGenerators.X_ROT_90.then(BlockModelGenerators.Y_ROT_90))
                                                .select(AttachFace.WALL, Direction.SOUTH, BlockModelGenerators.X_ROT_90.then(BlockModelGenerators.Y_ROT_180))
                                                .select(AttachFace.WALL, Direction.WEST, BlockModelGenerators.X_ROT_90.then(BlockModelGenerators.Y_ROT_270))
                                                .select(AttachFace.CEILING, Direction.SOUTH, BlockModelGenerators.X_ROT_180)
                                                .select(AttachFace.CEILING, Direction.WEST, BlockModelGenerators.X_ROT_180.then(BlockModelGenerators.Y_ROT_90))
                                                .select(AttachFace.CEILING, Direction.NORTH, BlockModelGenerators.X_ROT_180.then(BlockModelGenerators.Y_ROT_180))
                                                .select(AttachFace.CEILING, Direction.EAST, BlockModelGenerators.X_ROT_180.then(BlockModelGenerators.Y_ROT_270))
                                )
                );
    }

    private void createGolemControllerBlock(Block block, BlockModelGenerators blockModels, Block textureSource) {
        Identifier modelLoc = ModelTemplates.CUBE_ORIENTABLE.create(block,
                TextureMapping.orientableCubeOnlyTop(block).put(TextureSlot.TOP, TextureMapping.getBlockTexture(textureSource)), blockModels.modelOutput);
        MultiVariant variant = BlockModelGenerators.plainVariant(modelLoc);
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block, variant).with(BlockModelGenerators.ROTATION_HORIZONTAL_FACING));
    }

    private void createConcocterBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = ModelLocationUtils.getModelLocation(block);
        MultiVariant emptyVariant = BlockModelGenerators.plainVariant(modelLoc);
        MultiVariant bottleVariant = BlockModelGenerators.plainVariant(modelLoc.withSuffix("_bottle"));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_FACING, ConcocterBlock.HAS_BOTTLE)
                        .select(Direction.NORTH, false, emptyVariant)
                        .select(Direction.EAST, false, emptyVariant.with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.SOUTH, false, emptyVariant.with(BlockModelGenerators.Y_ROT_180))
                        .select(Direction.WEST, false, emptyVariant.with(BlockModelGenerators.Y_ROT_270))
                        .select(Direction.NORTH, true, bottleVariant)
                        .select(Direction.EAST, true, bottleVariant.with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.SOUTH, true, bottleVariant.with(BlockModelGenerators.Y_ROT_180))
                        .select(Direction.WEST, true, bottleVariant.with(BlockModelGenerators.Y_ROT_270))
                )
        );
    }

    private void createSanguineCrucibleBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = ModelLocationUtils.getModelLocation(block);
        MultiVariant normalVariant = BlockModelGenerators.plainVariant(modelLoc);
        MultiVariant litVariant = BlockModelGenerators.plainVariant(modelLoc.withSuffix("_lit"));
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(PropertyDispatch.initial(BlockStateProperties.HORIZONTAL_FACING, BlockStateProperties.LIT)
                        .select(Direction.NORTH, false, normalVariant)
                        .select(Direction.EAST, false, normalVariant.with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.SOUTH, false, normalVariant.with(BlockModelGenerators.Y_ROT_180))
                        .select(Direction.WEST, false, normalVariant.with(BlockModelGenerators.Y_ROT_270))
                        .select(Direction.NORTH, true, litVariant)
                        .select(Direction.EAST, true, litVariant.with(BlockModelGenerators.Y_ROT_90))
                        .select(Direction.SOUTH, true, litVariant.with(BlockModelGenerators.Y_ROT_180))
                        .select(Direction.WEST, true, litVariant.with(BlockModelGenerators.Y_ROT_270))
                )
        );
    }

    private void createEssenceCaskBlock(Block block, BlockModelGenerators blockModels) {
        Identifier baseModelLoc = ModelTemplates.CUBE_BOTTOM_TOP.create(block,
                TextureMapping.cubeBottomTop(block), blockModels.modelOutput);
        Identifier openModelLoc = ModelTemplates.CUBE_BOTTOM_TOP.createWithSuffix(block, "_open",
                TextureMapping.cubeBottomTop(block).put(TextureSlot.TOP, TextureMapping.getBlockTexture(block, "_top_open")), blockModels.modelOutput);
        MultiVariant baseVariant = BlockModelGenerators.plainVariant(baseModelLoc);
        MultiVariant openVariant = BlockModelGenerators.plainVariant(openModelLoc);
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(BlockModelGenerators.createBooleanModelDispatch(BlockStateProperties.OPEN, openVariant, baseVariant)));
    }

    private void createInfernalFurnaceBlock(Block block, BlockModelGenerators blockModels) {
        Identifier baseModelLoc = ModelTemplates.CUBE_ORIENTABLE_TOP_BOTTOM.create(block,
                TextureMapping.orientableCube(block).put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block, "_top")), blockModels.modelOutput);
        Identifier litModelLoc = ModelTemplates.CUBE_ORIENTABLE_TOP_BOTTOM.createWithSuffix(block, "_on",
                TextureMapping.orientableCube(block)
                        .put(TextureSlot.FRONT, TextureMapping.getBlockTexture(block, "_front_on"))
                        .put(TextureSlot.BOTTOM, TextureMapping.getBlockTexture(block, "_top")),
                blockModels.modelOutput);
        MultiVariant baseVariant = BlockModelGenerators.plainVariant(baseModelLoc);
        MultiVariant litVariant = BlockModelGenerators.plainVariant(litModelLoc);
        blockModels.blockStateOutput.accept(MultiVariantGenerator.dispatch(block)
                .with(BlockModelGenerators.createBooleanModelDispatch(BlockStateProperties.LIT, litVariant, baseVariant)));
    }

    private void createManaConnectorBlock(Block block, BlockModelGenerators blockModels) {
        Identifier modelLoc = Services.MODEL_TEMPLATES.extend(ModelTemplatesPM.EMPTY)
                .parent(ModelLocationUtils.getModelLocation(Blocks.COPPER_BLOCK))    // FIXME Needs a builtin/entity parent in here somewhere?
                .transform(ItemDisplayContext.GUI, transform -> transform.leftRotation(30, 225, 0).translation(0, 0, 0).scale(0.625F))
                .transform(ItemDisplayContext.GROUND, transform -> transform.leftRotation(0, 0, 0).translation(0, 3F, 0).scale(0.25F))
                .transform(ItemDisplayContext.FIXED, transform -> transform.leftRotation(0, 0, 0).translation(0, 0, 0).scale(0.5F))
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND, transform -> transform.leftRotation(0, 225, 0).translation(0, 0, 0).scale(0.40F))
                // FIXME Should these transforms use rightRotation instead of leftRotation?
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND, transform -> transform.leftRotation(0, 45, 0).translation(0, 0, 0).scale(0.40F))
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND, transform -> transform.leftRotation(75, 45, 0).translation(0, 2.5F, 0).scale(0.375F))
                .create(block, TextureMappingsPM::empty, blockModels.modelOutput);
        MultiVariant variant = BlockModelGenerators.plainVariant(modelLoc);
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(block, variant));
    }

    private void createCropCrossBlock(Block cropBlock, BlockModelGenerators blockModels, BlockModelGenerators.PlantType plantType, Item seedItem) {
        blockModels.registerSimpleFlatItemModel(seedItem);
        TextureMapping textures = plantType.getTextureMapping(cropBlock);
        MultiVariant model = BlockModelGenerators.plainVariant(plantType.getCross().create(cropBlock, textures, blockModels.modelOutput));
        blockModels.blockStateOutput.accept(BlockModelGenerators.createSimpleBlock(cropBlock, model));
    }

    private void createSaltWireBlock(Block wireBlock, BlockModelGenerators blockModels, Item wireItem) {
        blockModels.registerSimpleFlatItemModel(wireItem);
        blockModels.blockStateOutput
                .accept(
                        MultiPartGenerator.multiPart(wireBlock)
                                .with(
                                        BlockModelGenerators.or(
                                                BlockModelGenerators.condition()
                                                        .term(SaltTrailBlock.NORTH, SaltSide.NONE)
                                                        .term(SaltTrailBlock.EAST, SaltSide.NONE)
                                                        .term(SaltTrailBlock.SOUTH, SaltSide.NONE)
                                                        .term(SaltTrailBlock.WEST, SaltSide.NONE),
                                                BlockModelGenerators.condition()
                                                        .term(SaltTrailBlock.NORTH, SaltSide.SIDE, SaltSide.UP)
                                                        .term(SaltTrailBlock.EAST, SaltSide.SIDE, SaltSide.UP),
                                                BlockModelGenerators.condition()
                                                        .term(SaltTrailBlock.EAST, SaltSide.SIDE, SaltSide.UP)
                                                        .term(SaltTrailBlock.SOUTH, SaltSide.SIDE, SaltSide.UP),
                                                BlockModelGenerators.condition()
                                                        .term(SaltTrailBlock.SOUTH, SaltSide.SIDE, SaltSide.UP)
                                                        .term(SaltTrailBlock.WEST, SaltSide.SIDE, SaltSide.UP),
                                                BlockModelGenerators.condition()
                                                        .term(SaltTrailBlock.WEST, SaltSide.SIDE, SaltSide.UP)
                                                        .term(SaltTrailBlock.NORTH, SaltSide.SIDE, SaltSide.UP)
                                        ),
                                        BlockModelGenerators.plainVariant(ResourceUtils.loc("salt_trail_dot").withPrefix("block/"))
                                )
                                .with(
                                        BlockModelGenerators.condition().term(SaltTrailBlock.NORTH, SaltSide.SIDE, SaltSide.UP),
                                        BlockModelGenerators.plainVariant(ResourceUtils.loc("salt_trail_side0").withPrefix("block/"))
                                )
                                .with(
                                        BlockModelGenerators.condition().term(SaltTrailBlock.SOUTH, SaltSide.SIDE, SaltSide.UP),
                                        BlockModelGenerators.plainVariant(ResourceUtils.loc("salt_trail_side_alt0").withPrefix("block/"))
                                )
                                .with(
                                        BlockModelGenerators.condition().term(SaltTrailBlock.EAST, SaltSide.SIDE, SaltSide.UP),
                                        BlockModelGenerators.plainVariant(ResourceUtils.loc("salt_trail_side_alt1").withPrefix("block/")).with(BlockModelGenerators.Y_ROT_270)
                                )
                                .with(
                                        BlockModelGenerators.condition().term(SaltTrailBlock.WEST, SaltSide.SIDE, SaltSide.UP),
                                        BlockModelGenerators.plainVariant(ResourceUtils.loc("salt_trail_side1").withPrefix("block/")).with(BlockModelGenerators.Y_ROT_270)
                                )
                                .with(
                                        BlockModelGenerators.condition().term(SaltTrailBlock.NORTH, SaltSide.UP),
                                        BlockModelGenerators.plainVariant(ResourceUtils.loc("salt_trail_up").withPrefix("block/"))
                                )
                                .with(
                                        BlockModelGenerators.condition().term(SaltTrailBlock.EAST, SaltSide.UP),
                                        BlockModelGenerators.plainVariant(ResourceUtils.loc("salt_trail_up").withPrefix("block/")).with(BlockModelGenerators.Y_ROT_90)
                                )
                                .with(
                                        BlockModelGenerators.condition().term(SaltTrailBlock.SOUTH, SaltSide.UP),
                                        BlockModelGenerators.plainVariant(ResourceUtils.loc("salt_trail_up").withPrefix("block/")).with(BlockModelGenerators.Y_ROT_180)
                                )
                                .with(
                                        BlockModelGenerators.condition().term(SaltTrailBlock.WEST, SaltSide.UP),
                                        BlockModelGenerators.plainVariant(ResourceUtils.loc("salt_trail_up").withPrefix("block/")).with(BlockModelGenerators.Y_ROT_270)
                                )
                );
    }
}
