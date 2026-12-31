package com.verdantartifice.primalmagick.common.capabilities;

import com.verdantartifice.primalmagick.Constants;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;

public class ManaStorageNeoforge extends ManaStorage implements IManaStorageNeoforge<ManaStorage> {
    @Override
    public void serialize(ValueOutput output) {
        output.store(Constants.MOD_ID + ":entity_mana_storage", this.codec(), this);
    }

    @Override
    public void deserialize(ValueInput input) {
        input.read(Constants.MOD_ID + ":entity_mana_storage", this.codec()).ifPresent(this::copyFrom);
    }
}
