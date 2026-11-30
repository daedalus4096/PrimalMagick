package com.verdantartifice.primalmagick.common.wands;

import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.component.ItemAttributeModifiers;
import net.minecraft.world.item.component.Tool;

import java.util.List;

/**
 * Marker interface for a staff.  Staves are like wands, but they hold double the base number of
 * spells (bonus spells are not doubled) and cannot be used for crafting.
 * 
 * @author Daedalus4096
 */
public interface IStaff {
    static ItemAttributeModifiers createAttributes(double damage, double attackSpeed) {
        return ItemAttributeModifiers.builder()
            .add(Attributes.ATTACK_DAMAGE, new AttributeModifier(Item.BASE_ATTACK_DAMAGE_ID, damage, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
            .add(Attributes.ATTACK_SPEED, new AttributeModifier(Item.BASE_ATTACK_SPEED_ID, attackSpeed, AttributeModifier.Operation.ADD_VALUE), EquipmentSlotGroup.MAINHAND)
            .build();
    }
    
    static Tool createToolProperties() {
        return new Tool(List.of(), 1.0F, 2, false);
    }
}
