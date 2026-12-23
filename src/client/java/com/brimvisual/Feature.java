package com.brimvisual;

import net.minecraft.client.MinecraftClient;

public abstract class Feature {
    private final String name;
    private boolean enabled = false;

    protected Feature(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void toggle() {
        enabled = !enabled;
    }

    public void registerKey() {
    }

    public void tick(MinecraftClient client) {
    }
}
