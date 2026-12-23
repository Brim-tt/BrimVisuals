package com.brimvisual;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.KeyMapping;
import org.lwjgl.glfw.GLFW;

public class Zoom extends Feature {
    public static KeyMapping KEY;
    private boolean zooming;

    public Zoom() {
        super("Zoom");
    }

    public void registerKey() {
        KEY = new KeyMapping("key.brimvisual.zoom", GLFW.GLFW_KEY_C, "key.categories.misc");
        KeyBindingHelper.registerKeyBinding(KEY);
    }

    @Override
    public void onTick(net.minecraft.client.Minecraft client) {
        if (KEY != null) zooming = KEY.isDown();
    }

    public boolean isZooming() {
        return zooming;
    }
}
