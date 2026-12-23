package com.brimvisual;

import net.minecraft.client.Minecraft;

public abstract class Feature {
    private final String name;
    private boolean enabled;

    public Feature(String name) {
        this.name = name;
    }

    public String getName() { return name; }
    public boolean isEnabled() { return enabled; }

    public void setEnabled(boolean value) {
        this.enabled = value;
    }

    public void toggle() { setEnabled(!enabled); }

    public void onTick(Minecraft client) {}
}
