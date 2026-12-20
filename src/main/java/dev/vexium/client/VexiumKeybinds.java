package dev.vexium.client;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.util.Identifier;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public final class VexiumKeybinds {
    private static KeyBinding openGui;

    private VexiumKeybinds() {}

    public static void register() {
        openGui = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.vexium.open_gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            KeyBinding.Category.create(Identifier.of("vexium", "main"))
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGui.wasPressed()) {
                if (client.currentScreen instanceof VexiumScreen) {
                    client.setScreen(null);
                } else {
                    client.setScreen(new VexiumScreen());
                }
            }
        });
    }
}
