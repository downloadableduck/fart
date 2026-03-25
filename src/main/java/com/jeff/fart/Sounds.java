package com.jeff.fart;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.sounds.SoundEvent;

import static com.jeff.fart.fart.MOD_ID;

public class Sounds {
    private static SoundEvent registerSound() {
        Identifier id = Identifier.fromNamespaceAndPath(MOD_ID, "explosion");
        return Registry.register(BuiltInRegistries.SOUND_EVENT, id, SoundEvent.createVariableRangeEvent(id));
    }
    public static final SoundEvent EXPLOSION = registerSound();

    public static void registerSounds() {
        fart.LOGGER(MOD_ID, "registering sounds");

    }

}
