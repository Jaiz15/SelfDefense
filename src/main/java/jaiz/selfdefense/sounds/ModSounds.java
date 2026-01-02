package jaiz.selfdefense.sounds;

import jaiz.selfdefense.SelfDefense;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.sound.SoundEvent;
import net.minecraft.util.Identifier;

public class ModSounds {

    public static final SoundEvent BOOK_CHARGED = registerSoundEvent("book_charged");
    public static final SoundEvent CLAYMORE_SWING = registerSoundEvent("claymore_swing");
    public static final SoundEvent BOOK_CHARGING_02 = registerSoundEvent("book_charging_02");
    public static final SoundEvent BOOK_SHOT = registerSoundEvent("book_shot");
    public static final SoundEvent BOOM_STICK = registerSoundEvent("boom_stick");
    public static final SoundEvent AIR_RAID = registerSoundEvent("air_raid");

    private static SoundEvent registerSoundEvent(String name) {
        Identifier id = Identifier.of(SelfDefense.MOD_ID, name);
        return Registry.register(Registries.SOUND_EVENT, id, SoundEvent.of(id));

    }

    public static void registerSounds() {
        SelfDefense.LOGGER.info(("Registering sounds for " + SelfDefense.MOD_ID));
    }
}
