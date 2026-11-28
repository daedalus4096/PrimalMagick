package com.verdantartifice.primalmagick.common.wands;

import net.minecraft.resources.Identifier;

/**
 * The visible component set of a modular wand, extracted from its data components.
 *
 * @param core the identifier for the wand's core model
 * @param cap the identifier for the wand's cap model
 * @param gem the identifier for the wand's gem model
 */
public record Appearance(Identifier core, Identifier cap, Identifier gem) {
}
