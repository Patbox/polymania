package eu.pb4.polymania;

import eu.pb4.polymania.patch.BlahajPatch;
import eu.pb4.polymania.resourcepack.MusicResourcePack;
import eu.pb4.polymer.autohost.api.AutoHostUtils;
import eu.pb4.polymer.core.api.other.PolymerSoundEvent;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.registry.RegistryEntryAddedCallback;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.core.registries.BuiltInRegistries;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.CompletableFuture;

public class ModInit implements ModInitializer {
    public static final String MOD_ID = "polymania-extras";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        MusicResourcePack.setup();

        if (FabricLoader.getInstance().isModLoaded("blahaj")) {
            BlahajPatch.init();
        }

        if (FabricLoader.getInstance().isModLoaded("zombieimprovements")) {
            RegistryEntryAddedCallback.allEntries(BuiltInRegistries.SOUND_EVENT, ref -> {
                if (ref.key().identifier().getNamespace().equals("zombieimprovements")) {
                    PolymerSoundEvent.registerOverlay(ref.value());
                }
            });
        }
    }
}