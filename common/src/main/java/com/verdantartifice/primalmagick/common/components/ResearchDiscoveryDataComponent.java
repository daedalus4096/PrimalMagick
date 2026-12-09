package com.verdantartifice.primalmagick.common.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.registries.RegistryKeysPM;
import com.verdantartifice.primalmagick.common.research.ResearchEntries;
import com.verdantartifice.primalmagick.common.research.ResearchEntry;
import com.verdantartifice.primalmagick.common.research.ResearchManager;
import com.verdantartifice.primalmagick.common.research.keys.ResearchEntryKey;
import com.verdantartifice.primalmagick.common.sources.Source;
import net.minecraft.ChatFormatting;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.ConsumableListener;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

/**
 * Data component that describes an item that grants a research discovery when consumed.
 *
 * @param researchKey the research entry to be granted on success
 * @param successMessage a message to be shown to the consuming player on success
 * @author Daedalus4096
 */
public record ResearchDiscoveryDataComponent(@NotNull ResourceKey<ResearchEntry> researchKey, @NotNull Component successMessage, boolean failSilently) implements ConsumableListener {
    public static final Codec<ResearchDiscoveryDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            ResourceKey.codec(RegistryKeysPM.RESEARCH_ENTRIES).fieldOf("researchKey").forGetter(ResearchDiscoveryDataComponent::researchKey),
            ComponentSerialization.CODEC.fieldOf("successMessage").forGetter(ResearchDiscoveryDataComponent::successMessage),
            Codec.BOOL.optionalFieldOf("failSilently", false).forGetter(ResearchDiscoveryDataComponent::failSilently)
        ).apply(instance, ResearchDiscoveryDataComponent::new));
    public static final StreamCodec<RegistryFriendlyByteBuf, ResearchDiscoveryDataComponent> STREAM_CODEC = StreamCodec.composite(
            ResourceKey.streamCodec(RegistryKeysPM.RESEARCH_ENTRIES), ResearchDiscoveryDataComponent::researchKey,
            ComponentSerialization.STREAM_CODEC, ResearchDiscoveryDataComponent::successMessage,
            ByteBufCodecs.BOOL, ResearchDiscoveryDataComponent::failSilently,
            ResearchDiscoveryDataComponent::new);

    public ResearchDiscoveryDataComponent(@NotNull ResourceKey<ResearchEntry> researchKey) {
        this(researchKey, Component.translatable("event.primalmagick.research.gain").withStyle(ChatFormatting.GREEN), false);
    }

    public ResearchDiscoveryDataComponent(@NotNull Source source) {
        this(source.getDiscoverKey().map(ResearchEntryKey::getRootKey).orElseThrow(), Component.translatable("event." + source.getId().getNamespace() + ".discover_source." + source.getId().getPath() + ".alternate").withStyle(ChatFormatting.GREEN), false);
    }

    @Override
    public void onConsume(@NotNull Level level, @NotNull LivingEntity livingEntity, @NotNull ItemStack itemStack, @NotNull Consumable consumable) {
        if (!level.isClientSide() && livingEntity instanceof Player player) {
            if (ResearchManager.isResearchComplete(player, ResearchEntries.FIRST_STEPS)) {
                if (!ResearchManager.isResearchComplete(player, this.researchKey)) {
                    ResearchManager.completeResearch(player, this.researchKey);
                    player.sendSystemMessage(this.successMessage);
                } else if (!this.failSilently) {
                    player.sendOverlayMessage(Component.translatable("event.primalmagick.knowledge_item.already_known").withStyle(ChatFormatting.RED));
                }
            } else if (!this.failSilently) {
                // Players who haven't started mod progression get no benefit
                player.sendOverlayMessage(Component.translatable("event.primalmagick.knowledge_item.failure").withStyle(ChatFormatting.RED));
            }
        }
    }
}
