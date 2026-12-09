package org.nohitmod.plugin;

import com.hypixel.hytale.logger.HytaleLogger;
import com.hypixel.hytale.server.core.plugin.JavaPlugin;
import com.hypixel.hytale.server.core.plugin.JavaPluginInit;
import org.nohitmod.plugin.systems.DamagePlayerSystem;


import javax.annotation.Nonnull;

/**
 * This class serves as the entrypoint for your plugin. Use the setup method to register into game registries or add
 * event listeners.
 */
public class NoHitMod extends JavaPlugin {
    private static NoHitMod instance;
    private static final HytaleLogger LOGGER = HytaleLogger.forEnclosingClass();

    public NoHitMod(@Nonnull JavaPluginInit init) {
        super(init);
        instance = this;
        LOGGER.atInfo().log("NoHitMod loading - Version" + this.getManifest().getVersion().toString());
    }

    protected void start() {

    }

    @Override
    protected void setup() {
        LOGGER.atInfo().log("Setting up NoHitMod...");

        // Registers the ChunkStore components
        var chunkStoreRegistry = this.getChunkStoreRegistry();

        // Registers the Systems and EntityComponents
        var entityStoreRegistry = this.getEntityStoreRegistry();

        entityStoreRegistry.registerSystem(new DamagePlayerSystem());
    }

    public static NoHitMod get() {
        return instance;
    }
}