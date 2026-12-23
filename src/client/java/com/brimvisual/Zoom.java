package com.brimvisual;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyMapping;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class Zoom extends Feature {
    private KeyMapping key;
    private boolean zooming = false;
    private int baseFov = 70;

    public Zoom() {
        super("Zoom");
    }

    @Override
    public void registerKey() {
        key = KeyBindingHelper.registerKeyBinding(new KeyMapping(
                "key.brimvisual.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, KeyMapping.Category.MISC));
    }

    @Override
    public void tick(MinecraftClient client) {
        if (client.player == null) {
            return;
        }
        SimpleOption<Integer> fov = client.options.getFov();
        boolean pressed = key.isPressed();

        if (pressed && !zooming) {
            baseFov = fov.getValue();
            zooming = true;
        } else if (!pressed && zooming) {
            zooming = false;
            fov.setValue(baseFov);
        }

        if (zooming) {
            fov.setValue(Math.max(5, baseFov / 4));
        }
    }
}
