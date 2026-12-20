package dev.vexium.client;

import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class VexiumClient implements ClientModInitializer {
    public static final String MOD_ID = "vexium";
    public static final Logger LOGGER = LoggerFactory.getLogger("Vexium");

    @Override
    public void onInitializeClient() {
        LOGGER.info("VEXIUM CLIENT initialized. UI foundation loaded.");
        VexiumConfig.load();
        VexiumKeybinds.register();
    }
}
