package com.verdantartifice.primalmagick.common.research;

import com.verdantartifice.primalmagick.common.advancements.criterion.CriteriaTriggersPM;
import com.verdantartifice.primalmagick.common.affinities.AffinityIndexEntry;
import com.verdantartifice.primalmagick.common.affinities.AffinityManager;
import com.verdantartifice.primalmagick.common.capabilities.IPlayerKnowledge;
import com.verdantartifice.primalmagick.common.network.PacketHandler;
import com.verdantartifice.primalmagick.common.network.packets.misc.UnlockDisciplinePacket;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.research.keys.AbstractResearchKey;
import com.verdantartifice.primalmagick.common.research.keys.EntityScanKey;
import com.verdantartifice.primalmagick.common.research.keys.ItemScanKey;
import com.verdantartifice.primalmagick.common.research.keys.ResearchEntryKey;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.SourceList;
import com.verdantartifice.primalmagick.common.stats.StatsManager;
import com.verdantartifice.primalmagick.common.stats.StatsPM;
import com.verdantartifice.primalmagick.common.tags.ResearchEntryTagsPM;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.Mth;
import net.minecraft.util.Util;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityReference;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Primary access point for research-related methods.
 * 
 * @author Daedalus4096
 */
public class ResearchManager {
    // Hash codes of items that must be crafted to complete one or more research stages
    private static final Set<Integer> CRAFTING_REFERENCES = new HashSet<>();
    
    // Set of unique IDs of players that need their research synced to their client
    private static final Set<UUID> SYNC_SET = ConcurrentHashMap.newKeySet();
    
    // Registry of all defined scan triggers
    private static final List<IScanTrigger> SCAN_TRIGGERS = new ArrayList<>();
    
    private static final ResearchEntryKey FIRST_STEPS = new ResearchEntryKey(ResearchEntries.FIRST_STEPS);

    private static Function<Player, List<AffinityIndexEntry>> memoizedAffinityIndexEntries = Util.memoize(ResearchManager::getAffinityIndexEntriesInner);
    
    public static Set<Integer> getAllCraftingReferences() {
        return Collections.unmodifiableSet(CRAFTING_REFERENCES);
    }
    
    public static boolean addCraftingReference(int reference) {
        return CRAFTING_REFERENCES.add(reference);
    }
    
    static void clearCraftingReferences() {
        CRAFTING_REFERENCES.clear();
    }
    
    @NotNull
    public static Optional<ResearchEntry> getEntryForRecipe(RegistryAccess registryAccess, ResourceKey<Recipe<?>> recipeId) {
        return ResearchEntries.stream(registryAccess)
                .filter(entry -> entry.getAllRecipeIds().contains(recipeId))
                .findFirst();
    }
    
    public static boolean hasStartedProgression(Player player) {
        return FIRST_STEPS.isKnownBy(player);
    }
    
    public static boolean isRecipeVisible(ResourceKey<Recipe<?>> recipeId, Player player) {
        IPlayerKnowledge know = Services.CAPABILITIES.knowledge(player).orElseThrow(() -> new IllegalStateException("No knowledge provider for player"));
        ResearchEntry entry = ResearchManager.getEntryForRecipe(player.registryAccess(), recipeId).orElse(null);
        if (entry == null) {
            // If the recipe has no controlling research, then assume it's not visible
            return false;
        }
        
        // First check to see if the current stage for the entry has the recipe listed
        int currentStageIndex = know.getResearchStage(entry.key());
        if (currentStageIndex == entry.stages().size()) {
            ResearchStage currentStage = entry.stages().get(currentStageIndex - 1);
            if (currentStage.recipes().contains(recipeId)) {
                return true;
            }
        } else if (currentStageIndex >= 0 && currentStageIndex < entry.stages().size()) {
            ResearchStage currentStage = entry.stages().get(currentStageIndex);
            if (currentStage.recipes().contains(recipeId)) {
                return true;
            }
        }
        
        // If that doesn't pan out, check to see if any unlocked addendum lists the recipe
        for (ResearchAddendum addendum : entry.addenda()) {
            if (addendum.completionRequirementOpt().isPresent() && addendum.recipes().contains(recipeId) && addendum.completionRequirementOpt().get().isMetBy(player)) {
                return true;
            }
        }
        
        // Otherwise, return false
        return false;
    }
    
    public static boolean isSyncScheduled(@Nullable Player player) {
        if (player == null) {
            return false;
        } else {
            return SYNC_SET.remove(player.getUUID());
        }
    }
    
    public static void scheduleSync(@Nullable Player player) {
        if (player != null) {
            SYNC_SET.add(player.getUUID());
        }
    }
    
    public static boolean hasPrerequisites(@Nullable Player player, @Nullable AbstractResearchKey<?> key) {
        if (player == null) {
            return false;
        }
        if (key == null) {
            return true;
        }
        if (key instanceof ResearchEntryKey entryKey) {
            Optional<Holder.Reference<ResearchEntry>> entryRefOpt = player.registryAccess().lookupOrThrow(RegistryKeysPM.RESEARCH_ENTRIES).get(entryKey.getRootKey());
            if (entryRefOpt.isEmpty() || entryRefOpt.get().value().parents().isEmpty()) {
                return true;
            } else {
                // Perform a strict completion check on the given entry's parent research
                return entryRefOpt.get().value().parents().stream().allMatch(k -> k.isKnownBy(player));
            }
        } else {
            return true;
        }
    }
    
    public static boolean isResearchStarted(@Nullable Player player, @NotNull ResourceKey<ResearchEntry> rawKey) {
        return isResearchStarted(player, new ResearchEntryKey(rawKey));
    }
    
    public static boolean isResearchStarted(@Nullable Player player, @Nullable AbstractResearchKey<?> key) {
        if (player == null || key == null) {
            return false;
        }
        return Services.CAPABILITIES.knowledge(player).map(k -> k.isResearchKnown(key)).orElse(false);
    }
    
    public static boolean isResearchComplete(@Nullable Player player, @NotNull ResourceKey<ResearchEntry> rawKey) {
        return isResearchComplete(player, new ResearchEntryKey(rawKey));
    }
    
    public static boolean isResearchComplete(@Nullable Player player, @Nullable AbstractResearchKey<?> key) {
        if (player == null || key == null) {
            return false;
        }
        RegistryAccess registryAccess = player.registryAccess();
        return Services.CAPABILITIES.knowledge(player).map(k -> k.isResearchComplete(registryAccess, key)).orElse(false);
    }
    
    public static boolean completeResearch(@Nullable Player player, @NotNull ResourceKey<ResearchEntry> rawKey) {
        return completeResearch(player, new ResearchEntryKey(rawKey));
    }
    
    public static boolean completeResearch(@Nullable Player player, @Nullable AbstractResearchKey<?> key) {
        // Complete the given research and sync it to the player's client
        return completeResearch(player, key, true);
    }
    
    public static boolean completeResearch(@Nullable Player player, @Nullable AbstractResearchKey<?> key, boolean sync) {
        // Complete the given research, optionally syncing it to the player's client
        return completeResearch(player, key, sync, true, true);
    }
    
    public static boolean completeResearch(@Nullable Player player, @Nullable AbstractResearchKey<?> key, boolean sync, boolean showNewFlags, boolean showPopups) {
        // Repeatedly progress the given research until it is completed, optionally syncing it to the player's client
        boolean retVal = false;
        while (progressResearch(player, key, sync, showNewFlags, showPopups)) {
            retVal = true;
        }
        return retVal;
    }

    public static void forceGrantWithAllParents(@Nullable Player player, @NotNull Holder<ResearchEntry> entryHolder) {
        entryHolder.unwrapKey().ifPresent(key -> forceGrantWithAllParents(player, key));
    }
    
    public static void forceGrantWithAllParents(@Nullable Player player, @NotNull ResourceKey<ResearchEntry> rawKey) {
        forceGrantWithAllParents(player, new ResearchEntryKey(rawKey));
    }
    
    public static void forceGrantWithAllParents(@Nullable Player player, @Nullable ResearchEntryKey key) {
        if (player != null && key != null) {
            RegistryAccess registryAccess = player.registryAccess();
            Services.CAPABILITIES.knowledge(player).ifPresent(knowledge -> {
                if (!knowledge.isResearchComplete(registryAccess, key)) {
                    forceGrantInner(player, key);

                    // Once all prerequisites are out of the way, complete this entry itself
                    completeResearch(player, key, true, true, false);
                    
                    // Mark as updated any research entry that has a stage which requires completion of this entry
                    registryAccess.lookupOrThrow(RegistryKeysPM.RESEARCH_ENTRIES).forEach(searchEntry -> {
                        for (ResearchStage searchStage : searchEntry.stages()) {
                            if (searchStage.completionRequirementOpt().isPresent() && searchStage.completionRequirementOpt().get().contains(key)) {
                                knowledge.addResearchFlag(searchEntry.key(), IPlayerKnowledge.ResearchFlag.UPDATED);
                                knowledge.removeResearchFlag(searchEntry.key(), IPlayerKnowledge.ResearchFlag.READ);
                                break;
                            }
                        }
                    });
                }
            });
        }
    }

    private static void forceGrantInner(@NotNull Player player, @NotNull ResearchEntryKey key) {
        RegistryAccess registryAccess = player.registryAccess();
        ResearchEntry entry = ResearchEntries.getEntry(registryAccess, key);
        if (entry != null) {
            // Recursively force-grant all of this entry's parent entries, even if not all of them are required
            entry.parents().forEach(parentKey -> forceGrantWithAllParents(player, parentKey));

            for (ResearchStage stage : entry.stages()) {
                // Force complete any requirements for any of the entry's stages
                stage.completionRequirementOpt().ifPresent(req -> req.forceComplete(player));
            }
        }
    }

    public static void forceGrantParentsOnly(@Nullable Player player, @Nullable ResearchEntryKey key) {
        if (player != null && key != null) {
            RegistryAccess registryAccess = player.registryAccess();
            Services.CAPABILITIES.knowledge(player).ifPresent(knowledge -> {
                if (!knowledge.isResearchComplete(registryAccess, key)) {
                    forceGrantInner(player, key);
                }
            });
        }
    }
    
    public static void forceGrantAll(@Nullable Player player) {
        if (player != null) {
            player.registryAccess().lookupOrThrow(RegistryKeysPM.RESEARCH_ENTRIES).forEach(entry -> forceGrantWithAllParents(player, entry.key()));
        }
    }
    
    public static void forceRevokeWithAllChildren(@Nullable Player player, @NotNull ResourceKey<ResearchEntry> rawKey) {
        forceRevokeWithAllChildren(player, new ResearchEntryKey(rawKey));
    }
    
    public static void forceRevokeWithAllChildren(@Nullable Player player, @Nullable ResearchEntryKey key) {
        if (player != null && key != null) {
            RegistryAccess registryAccess = player.registryAccess();
            Services.CAPABILITIES.knowledge(player).ifPresent(knowledge -> {
                if (knowledge.isResearchComplete(registryAccess, key)) {
                    // Revoke all child research of this entry
                    registryAccess.lookupOrThrow(RegistryKeysPM.RESEARCH_ENTRIES).forEach(entry -> {
                        if (entry.parents().contains(key)) {
                            forceRevokeWithAllChildren(player, entry.key());
                        }
                    });
                    
                    // Once all children are revoked, revoke this entry itself
                    revokeResearch(player, key);
                }
            });
        }
    }
    
    public static boolean revokeResearch(@Nullable Player player, @Nullable ResearchEntryKey key) {
        // Revoke the given research and sync it to the player's client
        return revokeResearch(player, key, true);
    }
    
    public static boolean revokeResearch(@Nullable Player player, @Nullable ResearchEntryKey key, boolean sync) {
        // Remove the given research from the player's known list and optionally sync to the player's client
        if (player == null || key == null) {
            return false;
        }
        
        IPlayerKnowledge knowledge = Services.CAPABILITIES.knowledge(player).orElse(null);
        if (knowledge == null) {
            return false;
        }
        
        // Remove all recipes that are unlocked by the given research from the player's recipe book
        if (player instanceof ServerPlayer serverPlayer) {
            ResearchEntry entry = ResearchEntries.getEntry(player.registryAccess(), key);
            if (entry != null) {
                RecipeManager recipeManager = serverPlayer.level().recipeAccess();
                Set<RecipeHolder<?>> recipesToRemove = entry.getAllRecipeIds().stream().map(r -> recipeManager.byKey(r).orElse(null)).filter(Objects::nonNull).collect(Collectors.toSet());
                serverPlayer.resetRecipes(recipesToRemove);
            }
        }

        knowledge.removeResearch(key);
        if (sync) {
            scheduleSync(player);
        }
        return true;
    }
    
    public static boolean progressResearch(@Nullable Player player, @NotNull ResourceKey<ResearchEntry> rawKey) {
        return progressResearch(player, new ResearchEntryKey(rawKey));
    }
    
    public static boolean progressResearch(@Nullable Player player, @Nullable ResearchEntryKey key) {
        // Progress the given research to its next stage and sync to the player's client
        return progressResearch(player, key, true);
    }
    
    public static boolean progressResearch(@Nullable Player player, @Nullable ResearchEntryKey key, boolean sync) {
        // Progress the given research to its next stage and sync to the player's client
        return progressResearch(player, key, sync, true, true);
    }
    
    public static boolean progressResearch(@Nullable Player player, @Nullable AbstractResearchKey<?> key, boolean sync, boolean showNewFlags, boolean showPopups) {
        // Progress the given research to its next stage and optionally sync to the player's client
        if (player == null || key == null) {
            return false;
        }
        RegistryAccess registryAccess = player.registryAccess();

        IPlayerKnowledge knowledge = Services.CAPABILITIES.knowledge(player).orElse(null);
        if (knowledge == null) {
            return false;
        }
        if (knowledge.isResearchComplete(registryAccess, key)) {
            // If the research is already complete, trigger advancement criteria if on server side, then abort
            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggersPM.RESEARCH_COMPLETED.get().trigger(serverPlayer, key);
            }
            return false;
        } else if (!hasPrerequisites(player, key)) {
            // If the player doesn't have the prerequisites, just abort
            return false;
        }
        
        // If the research is not started yet, start it
        boolean added = false;
        if (!knowledge.isResearchKnown(key)) {
            knowledge.addResearch(key);
            added = true;
        }
        
        ResearchEntry entry = key instanceof ResearchEntryKey entryKey ? ResearchEntries.getEntry(registryAccess, entryKey) : null;
        boolean entryComplete = true;   // Default to true for non-entry research (e.g. scan triggers)
        if (entry != null && !entry.stages().isEmpty()) {
            // Get the current stage number of the research entry
            ResearchStage currentStage = null;
            int currentStageNum = knowledge.getResearchStage(key);
            
            // Increment the current stage, unless the research was just added then skip this step (because that already 
            // incremented the stage from -1 to 0)
            if (!added) {
                currentStageNum++;
            }
            if (currentStageNum == (entry.stages().size() - 1) && !entry.stages().get(currentStageNum).hasPrerequisites()) {
                // If we've advanced to the final stage of the entry and it has no further prereqs (which it shouldn't), then
                // advance one more to be considered complete
                currentStageNum++;
            }
            currentStageNum = Math.min(currentStageNum, entry.stages().size());
            if (currentStageNum >= 0) {
                currentStage = entry.stages().get(Math.min(currentStageNum, entry.stages().size() - 1));
            }
            knowledge.setResearchStage(key, currentStageNum);
            
            // Determine whether the entry has been completed
            entryComplete = (currentStageNum >= entry.stages().size());
            
            if (currentStage != null) {
                if (player instanceof ServerPlayer serverPlayer) {
                    // Process any rewards from the newly-reached stage
                    currentStage.rewards().forEach(r -> r.grant(serverPlayer));

                    // Add any unlocked recipes from the current stage to the player's recipe book
                    RecipeManager recipeManager = serverPlayer.level().recipeAccess();
                    Set<RecipeHolder<?>> recipesToUnlock = currentStage.recipes().stream().map(r -> recipeManager.byKey(r).orElse(null)).filter(Objects::nonNull).collect(Collectors.toSet());
                    serverPlayer.awardRecipes(recipesToUnlock);
                }
                
                // Grant any sibling research from the current stage
                for (AbstractResearchKey<?> sibling : currentStage.siblings()) {
                    completeResearch(player, sibling, sync);
                }
                
                // Open any research to be revealed by the current stage
                for (ResearchEntryKey revelation : currentStage.revelations()) {
                    if (!knowledge.isResearchKnown(revelation)) {
                        knowledge.addResearch(revelation);
                        if (showPopups) {
                            knowledge.addResearchFlag(revelation, IPlayerKnowledge.ResearchFlag.POPUP);
                        }
                        knowledge.addResearchFlag(revelation, IPlayerKnowledge.ResearchFlag.NEW);
                        knowledge.removeResearchFlag(revelation, IPlayerKnowledge.ResearchFlag.READ);
                    }
                }

                // Flag any research entries to be highlighted as such
                for (ResearchEntryKey highlight : currentStage.highlights()) {
                    knowledge.addResearchFlag(highlight, IPlayerKnowledge.ResearchFlag.HIGHLIGHT);
                }
            }
            
            if (entryComplete && !entry.addenda().isEmpty() && player instanceof ServerPlayer serverPlayer) {
                RecipeManager recipeManager = serverPlayer.level().recipeAccess();
                for (ResearchAddendum addendum : entry.addenda()) {
                    if (addendum.completionRequirementOpt().isEmpty() || addendum.completionRequirementOpt().get().isMetBy(player)) {
                        // Add any unlocked recipes from this entry's addenda to the player's recipe book
                        Set<RecipeHolder<?>> recipesToUnlock = addendum.recipes().stream().map(r -> recipeManager.byKey(r).orElse(null)).filter(Objects::nonNull).collect(Collectors.toSet());
                        serverPlayer.awardRecipes(recipesToUnlock);
                        
                        // Grant any sibling research from this entry's addenda
                        for (AbstractResearchKey<?> sibling : addendum.siblings()) {
                            completeResearch(player, sibling, sync);
                        }
                    }
                }
            }

            // Give the player experience for advancing their research
            if (!added) {
                player.giveExperiencePoints(5);
            }
        }
        
        if (entryComplete) {
            if (sync) {
                // If the entry has been completed and we're syncing, add the appropriate flags
                if (showPopups) {
                    knowledge.addResearchFlag(key, IPlayerKnowledge.ResearchFlag.POPUP);
                }
                if (showNewFlags) {
                    knowledge.addResearchFlag(key, IPlayerKnowledge.ResearchFlag.NEW);
                    knowledge.removeResearchFlag(key, IPlayerKnowledge.ResearchFlag.READ);
                }
            }
            
            // Reveal any addenda that depended on this research
            registryAccess.lookupOrThrow(RegistryKeysPM.RESEARCH_ENTRIES).forEach(searchEntry -> {
                if (!searchEntry.addenda().isEmpty() && knowledge.isResearchComplete(registryAccess, searchEntry.key())) {
                    for (ResearchAddendum addendum : searchEntry.addenda()) {
                        addendum.completionRequirementOpt().filter(req -> req.contains(key) && req.isMetBy(player)).ifPresent(req -> {
                            // Announce completion of the addendum
                            Component nameComp = Component.translatable(searchEntry.getNameTranslationKey());
                            player.sendSystemMessage(Component.translatable("event.primalmagick.add_addendum", nameComp));
                            knowledge.addResearchFlag(searchEntry.key(), IPlayerKnowledge.ResearchFlag.UPDATED);
                            knowledge.removeResearchFlag(searchEntry.key(), IPlayerKnowledge.ResearchFlag.READ);
                            
                            if (player instanceof ServerPlayer serverPlayer) {
                                // Process addendum rewards
                                addendum.rewards().forEach(r -> r.grant(serverPlayer));

                                // Add any unlocked recipes to the player's recipe book
                                RecipeManager recipeManager = serverPlayer.level().recipeAccess();
                                Set<RecipeHolder<?>> recipesToUnlock = addendum.recipes().stream().map(r -> recipeManager.byKey(r).orElse(null)).filter(Objects::nonNull).collect(Collectors.toSet());
                                serverPlayer.awardRecipes(recipesToUnlock);
                            }
                            
                            // Grant any unlocked sibling research
                            for (AbstractResearchKey<?> sibling : addendum.siblings()) {
                                completeResearch(player, sibling, sync);
                            }
                        });
                    }
                }
            });

            // If completing this entry unlocked a new discipline, show a toast to the player
            if (entry != null && player instanceof ServerPlayer serverPlayer) {
                ResearchDisciplines.streamIndexDisciplines(registryAccess)
                        .filter(d -> d.unlockRequirementOpt().map(req -> req.satisfiedBy(entry.key())).orElse(false))
                        .forEach(d -> PacketHandler.sendToPlayer(new UnlockDisciplinePacket(d), serverPlayer));
            }
            
            // If completing this entry finished its discipline, reveal any appropriate finale research
            if (entry != null) {
                entry.disciplineKeyOpt().ifPresent(disciplineKey -> {
                    ResearchDiscipline discipline = registryAccess.lookupOrThrow(RegistryKeysPM.RESEARCH_DISCIPLINES).getValue(disciplineKey.getRootKey());
                    if (discipline != null) {
                        for (ResearchEntry finaleEntry : discipline.getFinaleEntries(registryAccess)) {
                            ResearchEntryKey finaleKey = finaleEntry.key();
                            if (!knowledge.isResearchKnown(finaleKey)) {
                                boolean shouldUnlock = finaleEntry.finales().stream().map(k -> registryAccess.lookupOrThrow(RegistryKeysPM.RESEARCH_DISCIPLINES).get(k.getRootKey()))
                                        .map(holderRefOpt -> holderRefOpt.map(Holder.Reference::value).orElse(null))
                                        .filter(Objects::nonNull)
                                        .flatMap(d -> d.getEntryStream(registryAccess))
                                        .filter(e -> e.finales().isEmpty() && !e.flags().finaleExempt())
                                        .allMatch(e -> e.isComplete(player));
                                if (shouldUnlock) {
                                    knowledge.addResearch(finaleKey);
                                    if (showPopups) {
                                        knowledge.addResearchFlag(finaleKey, IPlayerKnowledge.ResearchFlag.POPUP);
                                    }
                                    knowledge.addResearchFlag(finaleKey, IPlayerKnowledge.ResearchFlag.NEW);
                                    knowledge.removeResearchFlag(finaleKey, IPlayerKnowledge.ResearchFlag.READ);
                                }
                            }
                        }
                    }
                });
            }
            
            // Trigger any relevant advancements
            if (player instanceof ServerPlayer serverPlayer) {
                CriteriaTriggersPM.RESEARCH_COMPLETED.get().trigger(serverPlayer, key);
            }
        }
        
        // If syncing, queue it up for next tick
        if (sync) {
            scheduleSync(player);
        }

        return true;
    }
    
    public static boolean addKnowledge(Player player, KnowledgeType type, int points) {
        return addKnowledge(player, type, points, true);
    }
    
    public static boolean addKnowledge(Player player, KnowledgeType type, int points, boolean scheduleSync) {
        // Add the given number of knowledge points to the player and sync to their client
        IPlayerKnowledge knowledge = Services.CAPABILITIES.knowledge(player).orElse(null);
        if (knowledge == null) {
            return false;
        }
        int levelsBefore = knowledge.getKnowledge(type);
        boolean success = knowledge.addKnowledge(type, points);
        if (!success) {
            return false;
        }
        if (points > 0) {
            int levelsAfter = knowledge.getKnowledge(type);
            int delta = levelsAfter - levelsBefore;
            if (type == KnowledgeType.OBSERVATION) {
                StatsManager.incrementValue(player, StatsPM.OBSERVATIONS_MADE, delta);
            } else if (type == KnowledgeType.THEORY) {
                StatsManager.incrementValue(player, StatsPM.THEORIES_FORMED, delta);
            }
            for (int index = 0; index < delta; index++) {
                // TODO send knowledge gain packet to player to show client effects for each level gained
            }
        }
        if (scheduleSync) {
            scheduleSync(player);
        }
        return true;
    }
    
    public static boolean registerScanTrigger(@Nullable IScanTrigger trigger) {
        if (trigger == null) {
            return false;
        }
        return SCAN_TRIGGERS.add(trigger);
    }
    
    public static void checkScanTriggers(ServerPlayer player, ItemLike itemProvider) {
        checkScanTriggersInner(player, itemProvider);
    }
    
    public static void checkScanTriggers(ServerPlayer player, EntityReference<Entity> entityReference) {
        checkScanTriggersInner(player, entityReference);
    }
    
    private static void checkScanTriggersInner(ServerPlayer player, Object obj) {
        for (IScanTrigger trigger : SCAN_TRIGGERS) {
            if (trigger.matches(player, obj)) {
                trigger.onMatch(player, obj);
            }
        }
    }
    
    public static boolean hasScanTriggers(ServerPlayer player, ItemLike itemProvider) {
        return hasScanTriggersInner(player, itemProvider);
    }
    
    public static boolean hasScanTriggers(ServerPlayer player, EntityReference<Entity> entityType) {
        return hasScanTriggersInner(player, entityType);
    }
    
    private static boolean hasScanTriggersInner(ServerPlayer player, Object obj) {
        for (IScanTrigger trigger : SCAN_TRIGGERS) {
            if (trigger.matches(player, obj)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isScanned(@Nullable ItemStack stack, @Nullable Player player) {
        if (stack == null || stack.isEmpty() || player == null) {
            return false;
        }
        Optional<SourceList> affinitiesOpt = AffinityManager.getInstance().getAffinityValues(stack, player.level());
        if (affinitiesOpt.isPresent()) {
            SourceList affinities = affinitiesOpt.get();
            if (affinities.isEmpty() && (!(player instanceof ServerPlayer serverPlayer) || !hasScanTriggers(serverPlayer, stack.getItem()))) {
                // If the given itemstack has no affinities, consider it already scanned
                return true;
            }
            return new ItemScanKey(stack).isKnownBy(player);
        } else {
            // If the affinities for the item are not ready yet, temporarily consider the item scanned
            return true;
        }
    }
    
    public static CompletableFuture<Boolean> isScannedAsync(@Nullable ItemStack stack, @Nullable Player player) {
        if (stack == null || stack.isEmpty() || player == null) {
            return CompletableFuture.completedFuture(Boolean.FALSE);
        }
        
        return AffinityManager.getInstance().getAffinityValuesAsync(stack, player.level()).thenApply(affinities -> {
            if ((affinities == null || affinities.isEmpty()) && (!(player instanceof ServerPlayer) || !hasScanTriggers((ServerPlayer)player, stack.getItem()))) {
                // If the given itemstack has no affinities, consider it already scanned
                return true;
            }
            return new ItemScanKey(stack).isKnownBy(player);
        });
    }
    
    public static boolean isScanned(@Nullable EntityReference<Entity> entityReference, @Nullable Player player) {
        if (entityReference == null || player == null) {
            return false;
        }

        Entity entity = EntityReference.getEntity(entityReference, player.level());
        if (entity == null) {
            return false;
        }

        Optional<SourceList> affinitiesOpt = AffinityManager.getInstance().getAffinityValues(entity.getType(), player.level());
        if (affinitiesOpt.isPresent()) {
            SourceList affinities = affinitiesOpt.get();
            if (affinities.isEmpty() && (!(player instanceof ServerPlayer serverPlayer) || !hasScanTriggers(serverPlayer, entityReference))) {
                // If the given entity has no affinities, consider it already scanned
                return true;
            }
            return new EntityScanKey(entity.getType()).isKnownBy(player);
        } else {
            // If the affinities for the entity are not ready yet, temporarily consider the entity scanned
            return true;
        }
    }
    
    public static CompletableFuture<Boolean> isScannedAsync(@Nullable EntityReference<Entity> entityReference, @Nullable Player player) {
        if (entityReference == null || player == null) {
            return CompletableFuture.completedFuture(Boolean.FALSE);
        }

        Entity entity = EntityReference.getEntity(entityReference, player.level());
        if (entity == null) {
            return CompletableFuture.completedFuture(Boolean.FALSE);
        }
        
        return AffinityManager.getInstance().getAffinityValuesAsync(entity.getType(), player.level()).thenApply(affinities -> {
            if ((affinities == null || affinities.isEmpty()) && (!(player instanceof ServerPlayer serverPlayer) || !hasScanTriggers(serverPlayer, entityReference))) {
                // If the given entity has no affinities, consider it already scanned
                return true;
            }
            return new EntityScanKey(entity.getType()).isKnownBy(player);
        });
    }

    public static boolean setScanned(@Nullable ItemStack stack, @Nullable ServerPlayer player) {
        // Scan the given itemstack and sync the data to the player's client
        return setScanned(stack, player, true);
    }

    public static boolean setScanned(@Nullable ItemStack stack, @Nullable ServerPlayer player, boolean sync) {
        if (stack == null || stack.isEmpty() || player == null) {
            return false;
        }
        IPlayerKnowledge knowledge = Services.CAPABILITIES.knowledge(player).orElse(null);
        if (knowledge == null) {
            return false;
        }
        
        // Check to see if any scan triggers need to be run for the item
        checkScanTriggers(player, stack.getItem());
        
        // Generate a research key for the itemstack and add that research to the player
        ItemScanKey key = new ItemScanKey(stack);
        if (knowledge.addResearch(key)) {
            // Determine how many observation points the itemstack is worth and add those to the player's knowledge
            getObservationPointsAsync(stack, player.level()).thenAccept(obsPoints -> {
                if (obsPoints > 0) {
                    addKnowledge(player, KnowledgeType.OBSERVATION, obsPoints, false);
                }
            });
            
            // Increment the items analyzed stat
            StatsManager.incrementValue(player, StatsPM.ITEMS_ANALYZED);
            
            // Sync the research/knowledge changes to the player's client if requested
            if (sync) {
                knowledge.sync(player); // Sync immediately, rather than scheduling, for snappy arcanometer response
            }

            // Invalidate cached affinity index entries
            invalidateAffinityIndexEntries();

            return true;
        } else {
            return false;
        }
    }
    
    public static boolean setScanned(@Nullable EntityReference<Entity> entityReference, @Nullable ServerPlayer player) {
        return setScanned(entityReference, player, true);
    }
    
    public static boolean setScanned(@Nullable EntityReference<Entity> entityReference, @Nullable ServerPlayer player, boolean sync) {
        if (entityReference == null || player == null) {
            return false;
        }
        IPlayerKnowledge knowledge = Services.CAPABILITIES.knowledge(player).orElse(null);
        if (knowledge == null) {
            return false;
        }
        Entity entity = EntityReference.getEntity(entityReference, player.level());
        if (entity == null) {
            return false;
        }
        
        // Generate a research key for the entity type and add that research to the player
        EntityScanKey key = new EntityScanKey(entity.getType());
        if (knowledge.addResearch(key)) {
            // Determine how many observation points the entity is worth and add those to the player's knowledge
            getObservationPointsAsync(entityReference, player.level()).thenAccept(obsPoints -> {
                if (obsPoints > 0) {
                    addKnowledge(player, KnowledgeType.OBSERVATION, obsPoints, false);
                }
            });
            
            // Increment the entities analyzed stat
            StatsManager.incrementValue(player, StatsPM.ENTITIES_ANALYZED);
            
            // Check to see if any scan triggers need to be run for the entity
            checkScanTriggers(player, entityReference);
            
            // Sync the research/knowledge changes to the player's client if requested
            if (sync) {
                knowledge.sync(player); // Sync immediately, rather than scheduling, for snappy arcanometer response
            }
            return true;
        } else {
            return false;
        }
    }

    public static int setAllScanned(@Nullable ServerPlayer player) {
        if (player == null) {
            return 0;
        }
        IPlayerKnowledge knowledge = Services.CAPABILITIES.knowledge(player).orElse(null);
        if (knowledge == null) {
            return 0;
        }
        int count = 0;
        ItemScanKey key;
        ItemStack stack;
        
        // Iterate over all registered items in the game
        List<CompletableFuture<Integer>> obsPointsFutures = new ArrayList<>();
        for (Item item : Services.ITEMS_REGISTRY.getAll()) {
            // Generate a research key for the itemstack and add that research to the player
            stack = new ItemStack(item);
            if (!stack.isEmpty()) { // Skip over air
                key = new ItemScanKey(stack);
                if (knowledge.addResearch(key)) {
                    count++;
        
                    // Determine how many observation points the itemstack is worth and queue them up to add to the player's knowledge
                    obsPointsFutures.add(getObservationPointsAsync(stack, player.level()));
                    
                    // Check to see if any scan triggers need to be run for the item
                    checkScanTriggers(player, item);
                }
            }
        }
        
        // Once all items are processed, then add any accrued observation points to the player's knowledge
        Util.sequence(obsPointsFutures).thenAccept(obsPointsList -> {
            int obsPoints = obsPointsList.stream().mapToInt(i -> i).sum();
            if (obsPoints > 0) {
                addKnowledge(player, KnowledgeType.OBSERVATION, obsPoints, false);
            }
        });
        
        // If any items were successfully scanned, sync the research/knowledge changes to the player's client
        if (count > 0) {
            knowledge.sync(player); // Sync immediately, rather than scheduling, for snappy arcanometer response
        }

        // Invalidate cached affinity index entries
        invalidateAffinityIndexEntries();
        
        // Return the number of items successfully scanned
        return count;
    }

    private static CompletableFuture<Integer> getObservationPointsAsync(@NotNull ItemStack stack, @NotNull Level world) {
        // Calculate observation points for the itemstack based on its affinities
        return AffinityManager.getInstance().getAffinityValuesAsync(stack, world).thenApply(ResearchManager::getObservationPoints);
    }
    
    private static CompletableFuture<Integer> getObservationPointsAsync(@NotNull EntityReference<Entity> entityReference, @NotNull Level level) {
        Entity entity = EntityReference.getEntity(entityReference, level);
        if (entity == null) {
            return CompletableFuture.completedFuture(0);
        }

        // Get affinities from affinity manager for entity type
        return AffinityManager.getInstance().getAffinityValuesAsync(entity.getType(), level).thenApply(ResearchManager::getObservationPoints);
    }
    
    private static int getObservationPoints(@Nullable SourceList affinities) {
        if (affinities == null || affinities.isEmpty()) {
            return 0;
        }
        double total = 0.0D;
        for (Source source : affinities.getSources()) {
            // Not all sources are worth the same amount of observation points
            total += (affinities.getAmount(source) * source.getObservationMultiplier());
        }
        if (total > 0.0D) {
            total = Math.sqrt(total);
        }
        
        // Round up to ensure that any item with affinities generates at least one observation point
        return Mth.ceil(total);
    }

    public static List<AffinityIndexEntry> getAffinityIndexEntries(Player player) {
        return memoizedAffinityIndexEntries.apply(player);
    }

    private static List<AffinityIndexEntry> getAffinityIndexEntriesInner(Player player) {
        final Level level = player.level();
        return Services.CAPABILITIES.knowledge(player).map(knowledge -> knowledge.getResearchSet().stream()
                .map(k -> k instanceof ItemScanKey scanKey ? scanKey : null)
                .filter(Objects::nonNull)
                .map(k -> new AffinityIndexEntry(k.getStack().create(), AffinityManager.getInstance().getAffinityValuesAsync(k.getStack().create(), level)))
                .toList())
            .orElseGet(List::of);
    }

    private static void invalidateAffinityIndexEntries() {
        memoizedAffinityIndexEntries = Util.memoize(ResearchManager::getAffinityIndexEntriesInner);
    }

    public static Set<Holder<ResearchEntry>> getShareableResearch(@Nullable Player player, @NotNull HolderLookup.Provider registries) {
        if (player == null) {
            return Set.of();
        }

        // Retrieve all of the player's eligible research entries; eligible entries are the set of non-internal ones plus source unlocks
        return Services.CAPABILITIES.knowledge(player).map(knowledge -> knowledge.getResearchSet().stream()
                        .map(abstractResearchKey -> abstractResearchKey instanceof ResearchEntryKey key ? key : null)
                        .filter(Objects::nonNull)
                        .filter(key -> key.isKnownBy(player))
                        .map(key -> registries.lookupOrThrow(RegistryKeysPM.RESEARCH_ENTRIES).get(key.getRootKey()).orElse(null))
                        .filter(Objects::nonNull)
                        .filter(holder -> holder.is(ResearchEntryTagsPM.SOURCE_UNLOCK) || !holder.value().flags().internal())
                        .map(holder -> (Holder<ResearchEntry>)holder)
                        .collect(Collectors.toSet()))
                .orElseGet(HashSet::new);
    }
}
