package com.verdantartifice.primalmagick.common.sounds;

import com.verdantartifice.primalmagick.common.registries.IRegistryItem;
import com.verdantartifice.primalmagick.common.util.ResourceUtils;
import com.verdantartifice.primalmagick.platform.Services;
import net.minecraft.sounds.SoundEvent;

import java.util.function.Supplier;

/**
 * Deferred registry for mod sound events.
 * 
 * @author Daedalus4096
 */
public class SoundsPM {
    public static void init() {
        // Pass the service initialization through this class so it gets class loaded and fields registered
        Services.SOUND_EVENTS_REGISTRY.init();
    }

    public static final IRegistryItem<SoundEvent, SoundEvent> PAGE = register("page");
    public static final IRegistryItem<SoundEvent, SoundEvent> POOF = register("poof");
    public static final IRegistryItem<SoundEvent, SoundEvent> SCAN = register("scan");
    public static final IRegistryItem<SoundEvent, SoundEvent> ROCKSLIDE = register("rockslide");
    public static final IRegistryItem<SoundEvent, SoundEvent> ICE = register("ice");
    public static final IRegistryItem<SoundEvent, SoundEvent> ELECTRIC = register("electric");
    public static final IRegistryItem<SoundEvent, SoundEvent> SUNBEAM = register("sunbeam");
    public static final IRegistryItem<SoundEvent, SoundEvent> MOONBEAM = register("moonbeam");
    public static final IRegistryItem<SoundEvent, SoundEvent> BLOOD = register("blood");
    public static final IRegistryItem<SoundEvent, SoundEvent> WHISPERS = register("whispers");
    public static final IRegistryItem<SoundEvent, SoundEvent> ANGELS = register("angels");
    public static final IRegistryItem<SoundEvent, SoundEvent> HEAL = register("heal");
    public static final IRegistryItem<SoundEvent, SoundEvent> WING_FLAP = register("wingflap");
    public static final IRegistryItem<SoundEvent, SoundEvent> COINS = register("coins");
    public static final IRegistryItem<SoundEvent, SoundEvent> EGG_CRACK = register("egg_crack");
    public static final IRegistryItem<SoundEvent, SoundEvent> SHIMMER = register("shimmer");
    public static final IRegistryItem<SoundEvent, SoundEvent> WRITING = register("writing");
    public static final IRegistryItem<SoundEvent, SoundEvent> TREEFOLK_HURT = register("treefolk_hurt");
    public static final IRegistryItem<SoundEvent, SoundEvent> TREEFOLK_DEATH = register("treefolk_death");
    public static final IRegistryItem<SoundEvent, SoundEvent> CLANK = register("clank");
    public static final IRegistryItem<SoundEvent, SoundEvent> HARP = register("harp");
    public static final IRegistryItem<SoundEvent, SoundEvent> RITUAL = register("ritual");

    // Sound events for mod mob effects
    public static final IRegistryItem<SoundEvent, SoundEvent> EFFECT_ARCING = register("arcing");
    public static final IRegistryItem<SoundEvent, SoundEvent> EFFECT_HELLISH_CHAIN = register("hellish_chain");

    // Sound events for mod spells
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_BLOOD_DAMAGE = register("blood_damage");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_BREAK = register("break");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_CONJURE_ANIMAL = register("conjure_animal");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_CONJURE_LAVA = register("conjure_lava");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_CONJURE_LIGHT = register("conjure_light");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_CONJURE_STONE = register("conjure_stone");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_CONJURE_WATER = register("conjure_water");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_CONSECRATE = register("consecrate");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_DRAIN_SOUL = register("drain_soul");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_EARTH_DAMAGE = register("earth_damage");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_FLAME_DAMAGE = register("flame_damage");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_FLIGHT = register("flight");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_FROST_DAMAGE = register("frost_damage");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_HEALING = register("healing");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_HOLY_DAMAGE = register("holy_damage");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_LIGHTNING_DAMAGE = register("lightning_damage");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_LUNAR_DAMAGE = register("lunar_damage");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_POLYMORPH = register("polymorph");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_SHEAR = register("shear");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_SOLAR_DAMAGE = register("solar_damage");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_TELEPORT = register("teleport");
    public static final IRegistryItem<SoundEvent, SoundEvent> SPELL_VOID_DAMAGE = register("void_damage");

    private static IRegistryItem<SoundEvent, SoundEvent> register(String name, Supplier<SoundEvent> supplier) {
        return Services.SOUND_EVENTS_REGISTRY.register(name, supplier);
    }
    
    private static IRegistryItem<SoundEvent, SoundEvent> register(String name) {
        return register(name, () -> SoundEvent.createVariableRangeEvent(ResourceUtils.loc(name)));
    }
}
