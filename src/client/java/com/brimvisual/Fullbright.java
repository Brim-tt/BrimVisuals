package com.brimvisual;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.SimpleOption;

public class Fullbright extends Feature {
    private double previousGamma = -1.0;

    public Fullbright() {
        super("Fullbright");
    }

    @Override
    public void onToggle(MinecraftClient client) {
        if (client == null || client.options == null) {
            return;
        }
        SimpleOption<Double> gamma = client.options.getGamma();
        if (isEnabled()) {
            previousGamma = gamma.getValue();
            OptionsUtil.setUnchecked(gamma, 16.0);
        } else {
            OptionsUtil.setUnchecked(gamma, previousGamma > 0 ? previousGamma : 1.0);
        }
    }
}
