package com.brimvisual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.render.delta.DeltaTracker;
import net.minecraft.entity.LivingEntity;
import net.minecraft.text.Text;
import net.minecraft.util.hit.EntityHitResult;

public class HudOverlay {
    private static boolean on(String name) {
        for (Feature feature : FeatureManager.FEATURES) {
            if (feature.getName().equals(name)) {
                return feature.isEnabled();
            }
        }
        return false;
    }

    public static void render(GuiGraphics g, DeltaTracker tracker) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.options == null || client.player == null || client.world == null) {
            return;
        }

        int color = 0xFF55FFFF;
        int y = 4;

        if (on("FPS")) {
            g.drawTextWithShadow(client.textRenderer, Text.literal("FPS: " + client.getCurrentFps()), 4, y, color);
            y += 11;
        }
        if (on("Coordinates")) {
            g.drawTextWithShadow(client.textRenderer,
                    Text.literal("XYZ: " + client.player.getBlockX() + " / "
                            + client.player.getBlockY() + " / " + client.player.getBlockZ()),
                    4, y, color);
            y += 11;
        }

        int bottom = client.getWindow().getScaledHeight() - 12;
        if (on("Keystrokes")) {
            g.drawTextWithShadow(client.textRenderer,
                    Text.literal("W"), 8, bottom - 22,
                    client.options.forwardKey.isPressed() ? 0xFFFFFF00 : 0xFFAAAAAA);
            g.drawTextWithShadow(client.textRenderer,
                    Text.literal("A S D"), 4, bottom,
                    client.options.leftKey.isPressed() || client.options.backKey.isPressed()
                            || client.options.rightKey.isPressed() ? 0xFFFFFF00 : 0xFFAAAAAA);
        }

        if (on("Target Info") && client.crosshairTarget instanceof EntityHitResult hit
                && hit.getEntity() instanceof LivingEntity living) {
            g.drawTextWithShadow(client.textRenderer, living.getName(), -60, 40, 0xFFFF5555);
            int width = (int) Math.min(50, living.getHealth() / living.getMaxHealth() * 50);
            g.fill(-60, 52, -60 + width, 56, 0xFF55FF55);
        }
    }
}
