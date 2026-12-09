package com.verdantartifice.primalmagick.common.components;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.research.KnowledgeType;
import com.verdantartifice.primalmagick.common.research.ResearchManager;
import io.netty.buffer.ByteBuf;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.Consumable;
import net.minecraft.world.item.component.ConsumableListener;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.NotNull;

/**
 * Data component that describes an item that grants knowledge points when consumed.
 *
 * @param type the type of knowledge to be granted on success
 * @param points the amount of knowledge to be granted on success
 * @author Daedalus4096
 */
public record KnowledgeGainDataComponent(@NotNull KnowledgeType type, int points) implements ConsumableListener {
    public static final Codec<KnowledgeGainDataComponent> CODEC = RecordCodecBuilder.create(instance -> instance.group(
            KnowledgeType.CODEC.fieldOf("type").forGetter(KnowledgeGainDataComponent::type),
            Codec.INT.fieldOf("points").forGetter(KnowledgeGainDataComponent::points)
        ).apply(instance, KnowledgeGainDataComponent::new));
    public static final StreamCodec<ByteBuf, KnowledgeGainDataComponent> STREAM_CODEC = StreamCodec.composite(
            KnowledgeType.STREAM_CODEC, KnowledgeGainDataComponent::type,
            ByteBufCodecs.VAR_INT, KnowledgeGainDataComponent::points,
            KnowledgeGainDataComponent::new);

    public KnowledgeGainDataComponent(@NotNull KnowledgeType type) {
        this(type, type.getProgression());
    }

    @Override
    public void onConsume(@NotNull Level level, @NotNull LivingEntity livingEntity, @NotNull ItemStack itemStack, @NotNull Consumable consumable) {
        if (!level.isClientSide() && livingEntity instanceof Player player) {
            if (ResearchManager.hasStartedProgression(player)) {
                ResearchManager.addKnowledge(player, this.type, this.points);
                player.sendOverlayMessage(Component.translatable("event.primalmagick.knowledge_item.success").withStyle(ChatFormatting.GREEN));
            } else {
                // Players who haven't started mod progression get no benefit
                player.sendOverlayMessage(Component.translatable("event.primalmagick.knowledge_item.failure").withStyle(ChatFormatting.RED));
            }
        }
    }
}
