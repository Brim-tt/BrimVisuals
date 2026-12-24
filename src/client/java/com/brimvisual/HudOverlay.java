package com.brimvisual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

public class HudOverlay {
    public static void render(DrawContext context) {
        MinecraftClient client = MinecraftClient.getInstance();
        if (client.player == null) {
            return;
        }
        int x = 4;
        int y = 4;
        context.fill(x - 2, y - 2, x + 140, y + 38, 0x80000000);
        context.drawText(client.textRenderer, "BrimVisual", x, y, 0x55FF55, true);
        context.drawText(client.textRenderer, "Right Shift - menu", x, y + 12, 0xFFFFFF, true);

        String debug = "FOV: " + client.options.getFov().getValue()
                + "  Gamma: " + client.options.getGamma().getValue();
        context.drawText(client.textRenderer, debug, x, y + 24, 0xAAAAAA, true);

        if (FeatureManager.ZOOM != null && FeatureManager.ZOOM.isZooming()) {
            context.drawText(client.textRenderer, "ZOOM: ВКЛ", x + 90, y + 24, 0x55FF55, true);
        }

        int nextY = y + 42;
        if (FeatureManager.HUD_INFO != null && FeatureManager.HUD_INFO.isEnabled()) {
            nextY = FeatureManager.HUD_INFO.render(context, client, x, nextY);
        }

        if (FeatureManager.CROSSHAIR != null && FeatureManager.CROSSHAIR.isEnabled()) {
            FeatureManager.CROSSHAIR.render(context, client);
        }
    }
}
