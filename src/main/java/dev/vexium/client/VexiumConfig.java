package dev.vexium.client;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class VexiumConfig {
    public enum Theme { PURPLE, ICE, BLOOD, NATURE, GOLD }
    public enum GuiStyle { MODERN_PANEL, DROPDOWN }

    public static Theme theme = Theme.PURPLE;
    public static GuiStyle guiStyle = GuiStyle.MODERN_PANEL;

    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("vexium.json");

    private VexiumConfig() {}

    public static void load() {
        if (!Files.exists(FILE)) {
            save();
            return;
        }
        try {
            Settings settings = GSON.fromJson(Files.readString(FILE), Settings.class);
            if (settings != null) {
                if (settings.theme != null) theme = settings.theme;
                if (settings.guiStyle != null) guiStyle = settings.guiStyle;
            }
        } catch (Exception exception) {
            VexiumClient.LOGGER.warn("Could not read VEXIUM config; defaults are being used.", exception);
        }
    }

    public static void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Settings settings = new Settings();
            settings.theme = theme;
            settings.guiStyle = guiStyle;
            Files.writeString(FILE, GSON.toJson(settings));
        } catch (IOException exception) {
            VexiumClient.LOGGER.error("Could not save VEXIUM config.", exception);
        }
    }

    private static final class Settings {
        Theme theme = Theme.PURPLE;
        GuiStyle guiStyle = GuiStyle.MODERN_PANEL;
    }
}
