package com.verdantartifice.primalmagick.datagen;

import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.common.armortrim.TrimMaterialsPM;
import com.verdantartifice.primalmagick.common.armortrim.TrimPatternsPM;
import com.verdantartifice.primalmagick.common.books.BookLanguagesPM;
import com.verdantartifice.primalmagick.common.books.BooksPM;
import com.verdantartifice.primalmagick.common.books.CulturesPM;
import com.verdantartifice.primalmagick.common.crafting.WandTransform;
import com.verdantartifice.primalmagick.common.crafting.WandTransforms;
import com.verdantartifice.primalmagick.common.damagesource.DamageTypesPM;
import com.verdantartifice.primalmagick.common.enchantments.EnchantmentsPM;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.research.ResearchDisciplines;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.theorycrafting.ProjectTemplates;
import com.verdantartifice.primalmagick.common.tips.TipDefinitionsPM;
import com.verdantartifice.primalmagick.common.trading.TradeSetsPM;
import com.verdantartifice.primalmagick.common.trading.VillagerTradesPM;
import com.verdantartifice.primalmagick.common.worldgen.biome_modifiers.BiomeModifiersPMNeoforge;
import com.verdantartifice.primalmagick.common.worldgen.features.ConfiguredFeaturesPM;
import com.verdantartifice.primalmagick.common.worldgen.features.PlacedFeaturesPM;
import com.verdantartifice.primalmagick.common.worldgen.structures.StructureSetsPM;
import com.verdantartifice.primalmagick.common.worldgen.structures.StructuresPM;
import com.verdantartifice.primalmagick.datagen.tags.BookLanguageTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.DamageTypeTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.ResearchEntryTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.datagen.tags.StructureTagsProviderPMNeoforge;
import com.verdantartifice.primalmagick.test.TestEnvironmentsPM;
import com.verdantartifice.primalmagick.test.TestInstancesPM;
import net.minecraft.core.Cloner;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DatapackBuiltinEntriesProvider;
import net.neoforged.neoforge.registries.DataPackRegistriesHooks;
import net.neoforged.neoforge.registries.NeoForgeRegistries;
import org.jetbrains.annotations.NotNull;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * Generates datapack JSON for the Primal Magick mod.
 * 
 * @author Daedalus4096
 */
public class RegistryDataGeneratorNeoforge extends DatapackBuiltinEntriesProvider {
    public static final RegistrySetBuilder BUILDER = new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, ConfiguredFeaturesPM::bootstrap)
            .add(Registries.PLACED_FEATURE, PlacedFeaturesPM::bootstrap)
            .add(Registries.STRUCTURE, StructuresPM::bootstrap)
            .add(Registries.STRUCTURE_SET, StructureSetsPM::bootstrap)
            .add(NeoForgeRegistries.Keys.BIOME_MODIFIERS, BiomeModifiersPMNeoforge::bootstrap)
            .add(Registries.TRIM_MATERIAL, TrimMaterialsPM::bootstrap)
            .add(Registries.TRIM_PATTERN, TrimPatternsPM::bootstrap)
            .add(Registries.DAMAGE_TYPE, DamageTypesPM::bootstrap)
            .add(Registries.ENCHANTMENT, EnchantmentsPM::bootstrap)
            .add(Registries.VILLAGER_TRADE, VillagerTradesPM::bootstrap)
            .add(Registries.TRADE_SET, TradeSetsPM::bootstrap)
            .add(RegistryKeysPM.RESEARCH_DISCIPLINES, ResearchDisciplines::bootstrap)
            .add(RegistryKeysPM.RESEARCH_ENTRIES, ResearchEntries::bootstrap)
            .add(RegistryKeysPM.PROJECT_TEMPLATES, ProjectTemplates::bootstrap)
            .add(RegistryKeysPM.BOOKS, BooksPM::bootstrap)
            .add(RegistryKeysPM.BOOK_LANGUAGES, BookLanguagesPM::bootstrap)
            .add(RegistryKeysPM.CULTURES, CulturesPM::bootstrap)
            .add(RegistryKeysPM.TIPS, TipDefinitionsPM::bootstrap)
            .add(RegistryKeysPM.WAND_TRANSFORMS, WandTransforms::bootstrap)
            .add(Registries.TEST_ENVIRONMENT, TestEnvironmentsPM::bootstrap)
            .add(Registries.TEST_INSTANCE, TestInstancesPM::bootstrap);

    // Use addProviders() instead
    private RegistryDataGeneratorNeoforge(PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        super(output, provider, BUILDER, Set.of(Constants.MOD_ID));
    }
    
    public static CompletableFuture<HolderLookup.Provider> addProviders(boolean isServer, DataGenerator generator, PackOutput output, CompletableFuture<HolderLookup.Provider> provider) {
        RegistryDataGeneratorNeoforge registryDataGenerator = generator.addProvider(isServer, new RegistryDataGeneratorNeoforge(output, provider));
        // TODO Move to DataGenerators once Forge allows tagging datapack registries
        generator.addProvider(isServer, new DamageTypeTagsProviderPMNeoforge(output, provider.thenApply(r -> append(r, BUILDER))));
        generator.addProvider(isServer, new StructureTagsProviderPMNeoforge(output, provider.thenApply(r -> append(r, BUILDER))));
        generator.addProvider(isServer, new BookLanguageTagsProviderPMNeoforge(output, provider.thenApply(r -> append(r, BUILDER))));
        generator.addProvider(isServer, new ResearchEntryTagsProviderPMNeoforge(output, provider.thenApply(r -> append(r, BUILDER))));
        return registryDataGenerator.getRegistryProvider();
    }

    private static HolderLookup.Provider append(HolderLookup.Provider original, RegistrySetBuilder builder) {
        Cloner.Factory clonerFactory = new Cloner.Factory();
        DataPackRegistriesHooks.getDataPackRegistriesWithDimensions().forEach(registryData -> registryData.runWithArguments(clonerFactory::addCodec));
        return builder.buildPatch(RegistryAccess.fromRegistryOfRegistries(BuiltInRegistries.REGISTRY), original, clonerFactory).full();
    }

    @Override
    @NotNull
    public String getName() {
        return "Mod-specific Datapack Registries";
    }
}
