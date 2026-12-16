package com.verdantartifice.primalmagick.common.crafting;

import com.verdantartifice.primalmagick.common.blocks.BlocksPM;
import com.verdantartifice.primalmagick.common.items.ItemsPM;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.research.keys.ResearchEntryKey;
import com.verdantartifice.primalmagick.common.research.keys.ResearchStageKey;
import com.verdantartifice.primalmagick.common.research.requirements.OrRequirement;
import com.verdantartifice.primalmagick.common.research.requirements.ResearchRequirement;
import com.verdantartifice.primalmagick.common.tags.BlockTagsPM;
import com.verdantartifice.primalmagick.common.tags.CommonTags;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.block.Block;

import java.util.Set;
import java.util.stream.Collectors;

/**
 * Registry for defined wand transformations.
 * 
 * @author Daedalus4096
 */
public class WandTransforms {
    public static final int CHANNEL_DURATION = 40;

    public static final ResourceKey<WandTransform> GRIMOIRE = create("grimoire");
    public static final ResourceKey<WandTransform> ARCANE_WORKBENCH = create("arcane_workbench");
    public static final ResourceKey<WandTransform> ESSENCE_FURNACE = create("essence_furnace");

    public static ResourceKey<WandTransform> create(String name) {
        return ResourceKey.create(RegistryKeysPM.WAND_TRANSFORMS, ResourceUtils.loc(name));
    }

    public static void bootstrap(BootstrapContext<WandTransform> context) {
        HolderGetter<Block> blockGetter = context.lookup(Registries.BLOCK);
        context.register(GRIMOIRE, WandTransform.builder(BlockIngredient.of(blockGetter.getOrThrow(CommonTags.Blocks.BOOKSHELVES)), new ItemStackTemplate(ItemsPM.GRIMOIRE.get()))
                .requirement(new OrRequirement(new ResearchRequirement(new ResearchEntryKey(ResearchEntries.GOT_DREAM)), new ResearchRequirement(new ResearchStageKey(ResearchEntries.FIRST_STEPS, 1))))
                .similar(BlockIngredient.of(blockGetter.getOrThrow(BlockTagsPM.EMPTY_BOOKSHELVES)), "event.primalmagick.wand_transform.wrong_bookshelf")
                .build());
        context.register(ARCANE_WORKBENCH, WandTransform.builder(BlockIngredient.of(blockGetter.getOrThrow(CommonTags.Blocks.PLAYER_WORKSTATIONS_CRAFTING_TABLES)), new ItemStackTemplate(BlocksPM.ARCANE_WORKBENCH.get().asItem()))
                .requirement(new ResearchRequirement(new ResearchStageKey(ResearchEntries.FIRST_STEPS, 1)))
                .build());
        context.register(ESSENCE_FURNACE, WandTransform.builder(BlockIngredient.of(blockGetter.getOrThrow(CommonTags.Blocks.PLAYER_WORKSTATIONS_FURNACES)), new ItemStackTemplate(BlocksPM.ESSENCE_FURNACE.get().asItem()))
                .requirement(new ResearchRequirement(new ResearchStageKey(ResearchEntries.BASIC_ALCHEMY, 1)))
                .build());
    }

    public static Set<IWandTransform> getAll(HolderLookup.Provider registries) {
        return registries.lookupOrThrow(RegistryKeysPM.WAND_TRANSFORMS).listElements().map(Holder.Reference::value).collect(Collectors.toSet());
    }
}
