package com.verdantartifice.primalmagick.common.entities.pixies;

import com.verdantartifice.primalmagick.common.components.PixieVariantDataComponent;
import com.verdantartifice.primalmagick.common.sources.Source;
import org.jetbrains.annotations.NotNull;

/**
 * Base interface exposing a pixie's stature and its related attributes.
 * 
 * @author Daedalus4096
 */
public interface IPixie {
    @NotNull
    PixieVariantDataComponent getVariant();

    @NotNull
    default PixieRank getPixieRank() {
        return this.getVariant().rank();
    }

    @NotNull
    default Source getPixieSource() {
        return this.getVariant().source();
    }

    default int getSpellPower() {
        return switch (this.getPixieRank()) {
            case BASIC -> 1;
            case GRAND -> 3;
            case MAJESTIC -> 5;
        };
    }
}
