package com.brimvisual;

import net.minecraft.client.MinecraftClient;

public class Fullbright extends Feature {
    private double previousGamma = -1.0;
    private boolean applied = false;

    public Fullbright() {
        super("Fullbright");
    }

    private void applyIfEnabled(MinecraftClient client) {
        if (client == null || client.options == null) {
            return;
        }
        if (isEnabled() && !applied) {
            previousGamma = client.options.getGamma().getValue();
            OptionsUtil.setUnchecked(client.options.getGamma(), 16.0);
            applied = true;
        } else if (!isEnabled() && applied) {
            OptionsUtil.setUnchecked(client.options.getGamma(),
                    previousGamma > 0 ? previousGamma : 1.0);
            applied = false;
        }
    }

    @Override
    public void onToggle(MinecraftClient client) {
        applyIfEnabled(client);
    }

    @Override
    public void tick(MinecraftClient client) {
        applyIfEnabled(client);
    }
}
