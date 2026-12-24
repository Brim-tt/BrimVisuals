package com.brimvisual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class CustomCrosshair extends Feature {
    public CustomCrosshair() {
        super("Custom Crosshair");
    }

    public void render(DrawContext context, MinecraftClient client) {
        int cx = client.getWindow().getScaledWidth() / 2;
        int cy = client.getWindow().getScaledHeight() / 2;
        int size = 5;
        int color = 0xFF55FF55;
        context.fill(cx - size, cy, cx + size + 1, cy + 1, color);
        context.fill(cx, cy - size, cx + 1, cy + size + 1, color);
    }
}
