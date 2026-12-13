package com.verdantartifice.primalmagick.common.crafting;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import com.verdantartifice.primalmagick.common.misc.BlockSwapper;
import com.verdantartifice.primalmagick.common.research.requirements.AbstractRequirement;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.ComponentSerialization;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.NotNull;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Datapackable definition of a wand transformation that triggers a block swapper
 *
 * @param target the block, or set of blocks, to be looked for to transform
 * @param result the intended result of the transformation
 * @param requirement the research requirement needed to initiate the transformation, if any
 * @param similarities any similar blocks to watch out for and warn the player if tried
 */
public record WandTransform(@NotNull BlockIngredient target, @NotNull ItemStackTemplate result,
                            @NotNull Optional<AbstractRequirement<?>> requirement, @NotNull List<Similarity> similarities) implements IWandTransform {
    public static Codec<WandTransform> codec() {
        return RecordCodecBuilder.create(instance -> instance.group(
                BlockIngredient.CODEC.fieldOf("target").forGetter(WandTransform::target),
                ItemStackTemplate.CODEC.fieldOf("result").forGetter(WandTransform::result),
                AbstractRequirement.dispatchCodec().optionalFieldOf("requirement").forGetter(WandTransform::requirement),
                Similarity.CODEC.listOf().optionalFieldOf("similarities", List.of()).forGetter(WandTransform::similarities)
            ).apply(instance, WandTransform::new));
    }

    public static StreamCodec<RegistryFriendlyByteBuf, WandTransform> streamCodec() {
        return StreamCodec.composite(
                BlockIngredient.CONTENTS_STREAM_CODEC, WandTransform::target,
                ItemStackTemplate.STREAM_CODEC, WandTransform::result,
                AbstractRequirement.dispatchStreamCodec().apply(ByteBufCodecs::optional), WandTransform::requirement,
                Similarity.STREAM_CODEC.apply(ByteBufCodecs.list()), WandTransform::similarities,
                WandTransform::new);
    }

    @Override
    public boolean isValid(Level world, Player player, BlockPos pos) {
        return this.requirement.map(req -> req.isMetBy(player)).orElse(true) &&
                this.target.test(world.getBlockState(pos));
    }

    @Override
    public boolean isSimilar(Level world, Player player, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        return this.similarities.stream().anyMatch(s -> s.matches(state));
    }

    @Override
    public void showSimilarityWarning(Level world, Player player, BlockPos pos) {
        BlockState state = world.getBlockState(pos);
        this.similarities.stream()
                .filter(s -> s.matches(state))
                .findFirst()
                .ifPresent(s -> s.showWarning(player));
    }

    @Override
    public void execute(Level world, Player player, BlockPos pos) {
        // Enqueue a block swapper to be executed on the world next tick
        ItemStack resultStack = this.result.create();
        Services.EVENTS.firePlayerCraftingEvent(player, resultStack, new FakeInventory(1));
        BlockState state = world.getBlockState(pos);
        BlockSwapper.enqueue(world, new BlockSwapper(pos, state, resultStack, player));
    }

    public static Builder builder(@NotNull BlockIngredient target, @NotNull ItemStackTemplate result) {
        return new Builder(target, result);
    }

    public record Similarity(@NotNull BlockIngredient target, @NotNull Component message) {
        public static final Codec<Similarity> CODEC = RecordCodecBuilder.create(instance -> instance.group(
                BlockIngredient.CODEC.fieldOf("target").forGetter(Similarity::target),
                ComponentSerialization.CODEC.fieldOf("message").forGetter(Similarity::message)
            ).apply(instance, Similarity::new));
        public static final StreamCodec<RegistryFriendlyByteBuf, Similarity> STREAM_CODEC = StreamCodec.composite(
                BlockIngredient.CONTENTS_STREAM_CODEC, Similarity::target,
                ComponentSerialization.STREAM_CODEC, Similarity::message,
                Similarity::new);

        public Similarity(@NotNull BlockIngredient target, @NotNull String messageKey) {
            this(target, Component.translatable(messageKey).withStyle(ChatFormatting.RED));
        }

        public boolean matches(@NotNull BlockState state) {
            return this.target.test(state);
        }

        public void showWarning(@NotNull Player player) {
            player.sendSystemMessage(this.message);
        }
    }

    public static class Builder {
        private final BlockIngredient target;
        private final ItemStackTemplate result;
        private final List<Similarity> similarities = new ArrayList<>();
        private Optional<AbstractRequirement<?>> requirementOpt = Optional.empty();

        public Builder(@NotNull BlockIngredient target, @NotNull ItemStackTemplate result) {
            this.target = target;
            this.result = result;
        }

        public Builder requirement(@NotNull AbstractRequirement<?> requirement) {
            this.requirementOpt = Optional.of(requirement);
            return this;
        }

        public Builder similar(@NotNull BlockIngredient target, @NotNull Component message) {
            this.similarities.add(new Similarity(target, message));
            return this;
        }

        public Builder similar(@NotNull BlockIngredient target, @NotNull String messageKey) {
            this.similarities.add(new Similarity(target, messageKey));
            return this;
        }

        public WandTransform build() {
            return new WandTransform(this.target, this.result, this.requirementOpt, this.similarities);
        }
    }
}
