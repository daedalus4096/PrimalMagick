package com.verdantartifice.primalmagick.datagen.data_maps;

import com.verdantartifice.primalmagick.common.items.ItemsPM;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.DataMapProvider;
import net.neoforged.neoforge.registries.datamaps.builtin.Compostable;
import net.neoforged.neoforge.registries.datamaps.builtin.NeoForgeDataMaps;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

/**
 * Provider to populate built-in Neoforge data maps, which replace certain vanilla data stores
 *
 * @author Daedalus4096
 */
public class DataMapProviderPM extends DataMapProvider {
    public DataMapProviderPM(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider);
    }

    @Override
    protected void gather(@NotNull HolderLookup.Provider provider) {
        this.builder(NeoForgeDataMaps.COMPOSTABLES)
                .add(ItemsPM.MOONWOOD_SAPLING.getKey(), new Compostable(0.3F, true), false)
                .add(ItemsPM.MOONWOOD_LEAVES.getKey(), new Compostable(0.3F, true), false)
                .add(ItemsPM.SUNWOOD_SAPLING.getKey(), new Compostable(0.3F, true), false)
                .add(ItemsPM.SUNWOOD_LEAVES.getKey(), new Compostable(0.3F, true), false)
                .add(ItemsPM.HALLOWOOD_SAPLING.getKey(), new Compostable(0.3F, true), false)
                .add(ItemsPM.HALLOWOOD_LEAVES.getKey(), new Compostable(0.3F, true), false)
                .add(ItemsPM.HYDROMELON_SEEDS.getKey(), new Compostable(0.3F, true), false)
                .add(ItemsPM.HYDROMELON.getKey(), new Compostable(0.65F, true), false)
                .add(ItemsPM.BLOOD_ROSE.getKey(), new Compostable(0.85F, true), false)
                .add(ItemsPM.EMBERFLOWER.getKey(), new Compostable(0.85F, true), false)
                ;
    }
}
