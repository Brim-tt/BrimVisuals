package com.brimvisual;

import net.minecraft.client.MinecraftClient;

public class Fullbright extends Feature {
    private Double baseGamma = null;

    public Fullbright() {
        super("Fullbright");
    }

    @Override
    public void toggle() {
        super.toggle();
        MinecraftClient client = MinecraftClient.getInstance();
        if (client == null || client.options == null) {
            return;
        }
        if (isEnabled()) {
            baseGamma = client.options.getGamma().getValue();
            client.options.getGamma().setValue(15.0);
        } else if (baseGamma != null) {
            client.options.getGamma().setValue(baseGamma);
        }
    }
}
