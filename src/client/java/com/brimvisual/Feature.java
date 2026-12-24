package com.brimvisual;

import net.minecraft.client.MinecraftClient;

public abstract class Feature {
    private final String name;
    private boolean enabled = false;

    public Feature(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        this.enabled = enabled;
    }

    public void registerKey() {
    }

    public void onToggle(MinecraftClient client) {
    }

    public void tick(MinecraftClient client) {
    }
}
