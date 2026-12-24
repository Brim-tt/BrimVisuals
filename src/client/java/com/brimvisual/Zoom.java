package com.brimvisual;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class Zoom extends Feature {
    private KeyBinding key;
    private boolean zooming = false;
    private Integer baseFov = null;

    public Zoom() {
        super("Zoom");
    }

    @Override
    public void registerKey() {
        key = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.brimvisual.zoom", InputUtil.Type.KEYSYM, GLFW.GLFW_KEY_C, KeyBinding.Category.MISC));
    }

    public boolean isZooming() {
        return zooming;
    }

    @Override
    public void tick(MinecraftClient client) {
        if (client.player == null) {
            if (zooming) {
                restore(client);
                zooming = false;
            }
            return;
        }
        SimpleOption<Integer> fov = client.options.getFov();
        boolean pressed = key.isPressed();

        if (pressed && !zooming) {
            baseFov = fov.getValue();
            zooming = true;
            int target = Math.max(8, baseFov / 5);
            OptionsUtil.setUnchecked(fov, target);
            if (fov.getValue().equals(baseFov)) {
                fov.setValue(30);
            }
        } else if (!pressed && zooming) {
            restore(client);
            zooming = false;
        }
    }

    private void restore(MinecraftClient client) {
        if (baseFov != null) {
            OptionsUtil.setUnchecked(client.options.getFov(), baseFov);
            baseFov = null;
        }
    }
}
