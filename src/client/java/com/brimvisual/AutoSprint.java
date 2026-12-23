package com.brimvisual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;

public class AutoSprint extends Feature {
    public AutoSprint() {
        super("Auto Sprint");
    }

    @Override
    public void tick(MinecraftClient client) {
        if (!isEnabled()) {
            return;
        }
        ClientPlayerEntity player = client.player;
        if (player != null && client.options.forwardKey.isPressed()) {
            player.setSprinting(true);
        }
    }
}
