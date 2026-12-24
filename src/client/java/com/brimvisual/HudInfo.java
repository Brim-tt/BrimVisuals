package com.brimvisual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;

public class HudInfo extends Feature {
    private double lastX;
    private double lastY;
    private double lastZ;
    private boolean hasPrev = false;
    private double speed = 0.0;

    public HudInfo() {
        super("HUD Info");
    }

    @Override
    public void tick(MinecraftClient client) {
        if (!isEnabled() || client.player == null) {
            hasPrev = false;
            return;
        }
        double x = client.player.getX();
        double y = client.player.getY();
        double z = client.player.getZ();
        if (hasPrev) {
            double dx = x - lastX;
            double dy = y - lastY;
            double dz = z - lastZ;
            speed = Math.sqrt(dx * dx + dy * dy + dz * dz) * 20.0;
        }
        lastX = x;
        lastY = y;
        lastZ = z;
        hasPrev = true;
    }

    public int render(DrawContext context, MinecraftClient client, int x, int y) {
        int color = 0xDDDDDD;
        context.drawText(client.textRenderer, "FPS: " + client.getCurrentFps(), x, y, color, true);
        context.drawText(client.textRenderer, "XYZ: " + (int) client.player.getX() + " / "
                + (int) client.player.getY() + " / " + (int) client.player.getZ(), x, y + 12, color, true);

        int ping = 0;
        try {
            PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(client.player.getUuid());
            if (entry != null) {
                ping = entry.getLatency();
            }
        } catch (Exception ignored) {
        }
        context.drawText(client.textRenderer, "Ping: " + ping + " ms", x, y + 24, color, true);
        context.drawText(client.textRenderer, String.format("Speed: %.1f b/s", speed), x, y + 36, color, true);
        return y + 48;
    }
}
