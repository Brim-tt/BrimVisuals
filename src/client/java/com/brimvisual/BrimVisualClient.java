package com.brimvisual;

import com.brimvisual.gui.ClickGuiScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class BrimVisualClient implements ClientModInitializer {
    public static KeyMapping MENU_KEY;

    @Override
    public void onInitializeClient() {
        FeatureManager.register(new AutoSprint(), new Zoom());

        MENU_KEY = new KeyMapping("key.brimvisual.menu", GLFW.GLFW_KEY_RIGHT_SHIFT, "key.categories.misc");
        KeyBindingHelper.registerKeyBinding(MENU_KEY);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (MENU_KEY.consumeClick()) {
                client.setScreen(new ClickGuiScreen());
            }
            for (Feature f : FeatureManager.getAll()) {
                if (f.isEnabled()) f.onTick(client);
            }
        });
    }
}
