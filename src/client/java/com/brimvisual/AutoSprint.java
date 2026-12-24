package com.brimvisual;

import net.minecraft.client.MinecraftClient;

public class AutoSprint extends Feature {
    public AutoSprint() {
        super("Auto Sprint");
    }

    @Override
    public void tick(MinecraftClient client) {
        if (!isEnabled() || client.player == null) {
            return;
        }
        if (client.options.getForwardKey().isPressed()) {
            client.player.setSprinting(true);
        }
    }
}
