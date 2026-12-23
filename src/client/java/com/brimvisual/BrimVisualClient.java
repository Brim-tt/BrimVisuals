package com.brimvisual;

import com.brimvisual.gui.ClickGuiScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyMapping;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class BrimVisualClient implements ClientModInitializer {
    public static final KeyMapping MENU_KEY = KeyBindingHelper.registerKeyBinding(new KeyMapping(
            "key.brimvisual.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KeyMapping.Category.MISC));

    @Override
    public void onInitializeClient() {
        FeatureManager.register();
        TitleScreenButtons.register();

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (MENU_KEY.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
        });
    }
}
