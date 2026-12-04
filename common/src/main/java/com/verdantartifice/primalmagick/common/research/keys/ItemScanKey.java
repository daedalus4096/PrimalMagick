package com.verdantartifice.primalmagick.common.research.keys;

import com.mojang.serialization.MapCodec;
import com.verdantartifice.primalmagick.common.misc.IconDefinition;
import com.verdantartifice.primalmagick.common.research.requirements.RequirementCategory;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.core.RegistryAccess;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemStackTemplate;
import net.minecraft.world.level.ItemLike;
import org.jetbrains.annotations.NotNull;

import java.util.List;
import java.util.Objects;
import java.util.function.Supplier;

public class ItemScanKey extends AbstractResearchKey<ItemScanKey> {
    public static final MapCodec<ItemScanKey> CODEC = ItemStackTemplate.CODEC.fieldOf("stack").xmap(ItemScanKey::new, key -> key.stack);
    public static final StreamCodec<RegistryFriendlyByteBuf, ItemScanKey> STREAM_CODEC = ItemStackTemplate.STREAM_CODEC.map(ItemScanKey::new, key -> key.stack);

    /**
     * Data component types which are considered relevant when differentiating one type of item from another for
     * scanning purposes.
     */
    private static final List<Supplier<DataComponentType<?>>> DIFFERENTIATORS = List.of(
            () -> DataComponents.POTION_CONTENTS
    );
    
    private static final String PREFIX = "!";
    
    protected final ItemStackTemplate stack;
    
    public ItemScanKey(ItemStackTemplate stack) {
        if (stack == null) {
            throw new IllegalArgumentException("Item stack may not be null or empty");
        }
        this.stack = stack.withCount(1);    // Preserve the stack components but not its count
    }

    public ItemScanKey(ItemLike itemLike) {
        this(new ItemStackTemplate(itemLike.asItem()));
    }

    public ItemScanKey(@NotNull ItemStack stack) {
        if (stack.isEmpty()) {
            throw new IllegalArgumentException("Item stack may not be null or empty");
        }
        DataComponentPatch.Builder builder = DataComponentPatch.builder();
        DIFFERENTIATORS.stream()
                .map(Supplier::get)
                .filter(stack::has)
                .map(stack::getTyped)
                .filter(Objects::nonNull)
                .forEach(builder::set);
        this.stack = new ItemStackTemplate(stack.getItem(), builder.build());
    }

    public ItemStackTemplate getStack() {
        return this.stack;
    }
    
    @Override
    public String toString() {
        return PREFIX + this.hashCode();
    }

    @Override
    public RequirementCategory getRequirementCategory() {
        return RequirementCategory.RESEARCH;
    }

    @Override
    protected ResearchKeyType<ItemScanKey> getType() {
        return ResearchKeyTypesPM.ITEM_SCAN.get();
    }

    @Override
    public IconDefinition getIcon(RegistryAccess registryAccess) {
        return IconDefinition.of(this.stack.item().value());
    }

    @Override
    public int hashCode() {
        return this.stack.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        ItemScanKey other = (ItemScanKey) obj;
        return this.stack.equals(other.stack);
    }
}
