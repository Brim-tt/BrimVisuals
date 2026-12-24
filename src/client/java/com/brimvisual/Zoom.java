package com.brimvisual;

import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.SimpleOption;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class Zoom extends Feature {
    private static final double ZOOM_FACTOR = 5.0;
    private static final double SMOOTHING = 0.22;
    private static final double SENS_MULTIPLIER = 0.3;

    private KeyBinding key;
    private boolean zooming = false;
    private int baseFov = 70;
    private double currentFov;
    private Double savedSensitivity = null;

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
                forceStop(client);
            }
            return;
        }

        boolean pressed = key.isPressed();

        if (pressed && !zooming) {
            baseFov = client.options.getFov().getValue();
            currentFov = baseFov;
            zooming = true;
            savedSensitivity = client.options.getMouseSensitivity().getValue();
            applySensitivity(client, savedSensitivity * SENS_MULTIPLIER);
        }

        if (!pressed && zooming) {
            restoreSensitivity(client);
        }

        if (!zooming) {
            return;
        }

        double target = pressed ? Math.max(8, baseFov / ZOOM_FACTOR) : baseFov;
        currentFov += (target - currentFov) * SMOOTHING;

        SimpleOption<Integer> fov = client.options.getFov();
        OptionsUtil.setUnchecked(fov, (int) Math.round(currentFov));

        if (!pressed && Math.abs(currentFov - baseFov) < 1.0) {
            OptionsUtil.setUnchecked(fov, baseFov);
            zooming = false;
        }
    }

    private void forceStop(MinecraftClient client) {
        restoreSensitivity(client);
        if (baseFov > 0) {
            OptionsUtil.setUnchecked(client.options.getFov(), baseFov);
        }
        zooming = false;
    }

    private void applySensitivity(MinecraftClient client, double value) {
        if (value < 0.0) {
            value = 0.0;
        }
        if (value > 1.0) {
            value = 1.0;
        }
        OptionsUtil.setUnchecked(client.options.getMouseSensitivity(), value);
    }

    private void restoreSensitivity(MinecraftClient client) {
        if (savedSensitivity != null) {
            applySensitivity(client, savedSensitivity);
            savedSensitivity = null;
        }
    }
}
