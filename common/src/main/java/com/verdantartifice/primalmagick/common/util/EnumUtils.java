package com.verdantartifice.primalmagick.common.util;

import org.jetbrains.annotations.NotNull;

/**
 * Collection of utility methods related to enum types.
 *
 * @author Daedalus4096
 */
public class EnumUtils {
    /**
     * Determines and returns the next value in the enumeration, cycling back to the beginning if
     * the given current value is the last in the sequence.
     *
     * @param clazz the class object for the enumeration type
     * @param currentValue the current value of the enumeration, to be cycled
     * @return the value of the enumeration following the given current one
     * @param <T> the enumeration type
     */
    @NotNull
    public static <T extends Enum<T>> T cycleEnum(@NotNull Class<T> clazz, @NotNull T currentValue) {
        T[] values = clazz.getEnumConstants();
        int currentOrdinal = currentValue.ordinal();
        int nextOrdinal = currentOrdinal + 1;
        if (nextOrdinal >= values.length) {
            nextOrdinal = 0;
        }
        return values[nextOrdinal];
    }
}
