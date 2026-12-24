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
        context.fill(x - 2, y - 2, x + 120, y + 26, 0x80000000);
        context.drawText(client.textRenderer, "BrimVisual", x, y, 0x55FF55, true);
        context.drawText(client.textRenderer, "Right Shift - menu", x, y + 12, 0xFFFFFF, true);
    }
}
