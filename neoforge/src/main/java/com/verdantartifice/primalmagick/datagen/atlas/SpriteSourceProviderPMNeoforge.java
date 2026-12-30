package com.verdantartifice.primalmagick.datagen.atlas;

import com.google.common.collect.ImmutableMap;
import com.mojang.logging.LogUtils;
import com.verdantartifice.primalmagick.Constants;
import com.verdantartifice.primalmagick.client.renderers.entity.WhiteboardRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.EnchantedSpellPylonSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.ForbiddenSpellPylonSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.HeavenlySpellPylonSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.itemstack.PixieHouseSpecialRenderer;
import com.verdantartifice.primalmagick.client.renderers.tile.ManaInjectorTER;
import com.verdantartifice.primalmagick.client.renderers.tile.ManaRelayTER;
import com.verdantartifice.primalmagick.client.renderers.tile.RitualBellTER;
import com.verdantartifice.primalmagick.client.renderers.tile.SpellcraftingAltarTER;
import com.verdantartifice.primalmagick.common.armortrim.TrimPatternsPM;
import com.verdantartifice.primalmagick.common.items.tools.SacredShieldItem;
import com.verdantartifice.primalmagick.common.menus.AbstractRunescribingAltarMenu;
import com.verdantartifice.primalmagick.common.menus.DesalinatorMenu;
import com.verdantartifice.primalmagick.common.menus.HoneyExtractorMenu;
import com.verdantartifice.primalmagick.common.menus.InfernalFurnaceMenu;
import com.verdantartifice.primalmagick.common.menus.ResearchTableMenu;
import com.verdantartifice.primalmagick.common.menus.RunecarvingTableMenu;
import com.verdantartifice.primalmagick.common.menus.WandAssemblyTableMenu;
import com.verdantartifice.primalmagick.common.menus.slots.IWandSlot;
import com.verdantartifice.primalmagick.common.sources.Source;
import com.verdantartifice.primalmagick.common.sources.Sources;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import net.minecraft.client.renderer.texture.atlas.sources.PalettedPermutations;
import net.minecraft.client.renderer.texture.atlas.sources.SingleFile;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.AtlasIds;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.equipment.trim.TrimPattern;
import net.minecraft.world.item.equipment.trim.TrimPatterns;
import net.neoforged.neoforge.client.data.SpriteSourceProvider;
import org.slf4j.Logger;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/**
 * Data provider for additions to the game's texture atlases.
 * 
 * @author Daedalus4096
 */
public class SpriteSourceProviderPMNeoforge extends SpriteSourceProvider {
    private static final Logger LOGGER = LogUtils.getLogger();

    protected final Set<Identifier> trackedSingles = new HashSet<>();

    public SpriteSourceProviderPMNeoforge(PackOutput packOutput, CompletableFuture<HolderLookup.Provider> lookupProvider) {
        super(packOutput, lookupProvider, Constants.MOD_ID);
    }

    @Override
    protected void gather() {
        this.addSources();
    }

    protected void addSingle(SourceList atlas, Identifier loc) {
        if (this.trackedSingles.add(loc)) {
            atlas.addSource(new SingleFile(loc));
        } else {
            LOGGER.warn("Attempted to register duplicate single texture {} to atlas", loc.toString());
        }
    }

    protected void addSources() {
        // TODO Can this be extracted into a common super layer?
        SourceList guiAtlas = this.atlas(AtlasIds.GUI);
        SourceList blockAtlas = this.atlas(AtlasIds.BLOCKS);
        SourceList itemAtlas = this.atlas(AtlasIds.ITEMS);
        SourceList armorTrimsAtlas = this.atlas(AtlasIds.ARMOR_TRIMS);
        
        // Add block entity renderer textures to the block atlas
        this.addSingle(blockAtlas, RitualBellTER.BELL_TEXTURE.texture());
        this.addSingle(blockAtlas, SpellcraftingAltarTER.RING_TEXTURE.texture());
        this.addSingle(blockAtlas, ManaRelayTER.CORE.texture());
        this.addSingle(blockAtlas, ManaRelayTER.BASIC_FRAME.texture());
        this.addSingle(blockAtlas, ManaRelayTER.ENCHANTED_FRAME.texture());
        this.addSingle(blockAtlas, ManaRelayTER.FORBIDDEN_FRAME.texture());
        this.addSingle(blockAtlas, ManaRelayTER.HEAVENLY_FRAME.texture());
        this.addSingle(blockAtlas, ManaInjectorTER.BASIC_FRAME_TOP.texture());
        this.addSingle(blockAtlas, ManaInjectorTER.ENCHANTED_FRAME_TOP.texture());
        this.addSingle(blockAtlas, ManaInjectorTER.FORBIDDEN_FRAME_TOP.texture());
        this.addSingle(blockAtlas, ManaInjectorTER.HEAVENLY_FRAME_TOP.texture());
        this.addSingle(blockAtlas, ManaInjectorTER.FRAME_BOTTOM.texture());
        this.addSingle(blockAtlas, WhiteboardRenderer.TEXTURE_BLANK.texture());
        this.addSingle(blockAtlas, WhiteboardRenderer.TEXTURE_FILLED.texture());
        this.addSingle(blockAtlas, WhiteboardRenderer.TEXTURE_UNLEARNED.texture());
        this.addSingle(blockAtlas, WhiteboardRenderer.TEXTURE_BACK.texture());

        // Add custom item stack renderer textures to the item atlas
        this.addSingle(itemAtlas, SacredShieldItem.TEXTURE);
        this.addSingle(itemAtlas, PixieHouseSpecialRenderer.SPRITE.texture());
        this.addSingle(itemAtlas, EnchantedSpellPylonSpecialRenderer.SPRITE.texture());
        this.addSingle(itemAtlas, ForbiddenSpellPylonSpecialRenderer.SPRITE.texture());
        this.addSingle(itemAtlas, HeavenlySpellPylonSpecialRenderer.SPRITE.texture());

        // Add source textures to the GUI atlas
        this.addSingle(guiAtlas, Source.getUnknownImage());
        Sources.getAllSorted().forEach(source -> this.addSingle(guiAtlas, source.getImage()));

        // Add robe armor trim item overlays to the item atlas
        itemAtlas.addSource(new PalettedPermutations(
                List.of(ResourceUtils.loc("trims/items/robe_chest_trim"),
                        ResourceUtils.loc("trims/items/robe_feet_trim"),
                        ResourceUtils.loc("trims/items/robe_head_trim"),
                        ResourceUtils.loc("trims/items/robe_legs_trim")),
                Identifier.withDefaultNamespace("trims/color_palettes/trim_palette"),
                ImmutableMap.<String, Identifier>builder()
                        .put("quartz", Identifier.withDefaultNamespace("trims/color_palettes/quartz"))
                        .put("iron", Identifier.withDefaultNamespace("trims/color_palettes/iron"))
                        .put("gold", Identifier.withDefaultNamespace("trims/color_palettes/gold"))
                        .put("diamond", Identifier.withDefaultNamespace("trims/color_palettes/diamond"))
                        .put("netherite", Identifier.withDefaultNamespace("trims/color_palettes/netherite"))
                        .put("redstone", Identifier.withDefaultNamespace("trims/color_palettes/redstone"))
                        .put("copper", Identifier.withDefaultNamespace("trims/color_palettes/copper"))
                        .put("emerald", Identifier.withDefaultNamespace("trims/color_palettes/emerald"))
                        .put("lapis", Identifier.withDefaultNamespace("trims/color_palettes/lapis"))
                        .put("amethyst", Identifier.withDefaultNamespace("trims/color_palettes/amethyst"))
                        .build()));
        
        // Add mod armor trim pattern model overlays to the armor trims atlas
        armorTrimsAtlas.addSource(new PalettedPermutations(
                trimPatternTextures(),
                Identifier.withDefaultNamespace("trims/color_palettes/trim_palette"),
                ImmutableMap.<String, Identifier>builder()
                        .put("rune_earth", ResourceUtils.loc("trims/color_palettes/rune_earth"))
                        .put("rune_sea", ResourceUtils.loc("trims/color_palettes/rune_sea"))
                        .put("rune_sky", ResourceUtils.loc("trims/color_palettes/rune_sky"))
                        .put("rune_sun", ResourceUtils.loc("trims/color_palettes/rune_sun"))
                        .put("rune_moon", ResourceUtils.loc("trims/color_palettes/rune_moon"))
                        .put("rune_blood", ResourceUtils.loc("trims/color_palettes/rune_blood"))
                        .put("rune_infernal", ResourceUtils.loc("trims/color_palettes/rune_infernal"))
                        .put("rune_void", ResourceUtils.loc("trims/color_palettes/rune_void"))
                        .put("rune_hallowed", ResourceUtils.loc("trims/color_palettes/rune_hallowed"))
                        .build()));
    }

    private static final List<ResourceKey<TrimPattern>> MOD_PATTERNS = List.of(
            TrimPatternsPM.RUNIC
    );
    private static final List<EquipmentClientInfo.LayerType> HUMANOID_LAYERS = List.of(
            EquipmentClientInfo.LayerType.HUMANOID, EquipmentClientInfo.LayerType.HUMANOID_LEGGINGS
    );

    private static List<Identifier> trimPatternTextures() {
        List<Identifier> result = new ArrayList<>(MOD_PATTERNS.size() * HUMANOID_LAYERS.size());
        for (ResourceKey<TrimPattern> modPattern : MOD_PATTERNS) {
            Identifier assetId = TrimPatterns.defaultAssetId(modPattern);
            for (EquipmentClientInfo.LayerType humanoidLayer : HUMANOID_LAYERS) {
                result.add(assetId.withPath(patternPath -> humanoidLayer.trimAssetPrefix() + "/" + patternPath));
            }
        }
        return result;
    }
}
