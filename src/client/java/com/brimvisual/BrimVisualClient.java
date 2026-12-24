package com.brimvisual;

import com.brimvisual.gui.ClickGuiScreen;
import com.brimvisual.OptionsUtil;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class BrimVisualClient implements ClientModInitializer {
    public static final KeyBinding MENU_KEY = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.brimvisual.menu", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, KeyBinding.Category.MISC));

    @Override
    public void onInitializeClient() {
        FeatureManager.register();
        TitleScreenButtons.register();
        OptionsUtil.LOGGER.info("BrimVisual: загружен, функций: {}", FeatureManager.FEATURES.size());

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (MENU_KEY.wasPressed()) {
                client.setScreen(new ClickGuiScreen());
            }
        });
    }
}
