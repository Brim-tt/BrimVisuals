package com.brimvisual;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;

public class FeatureManager {
    public static final List<Feature> FEATURES = new ArrayList<>();
    public static HudInfo HUD_INFO;
    public static CustomCrosshair CROSSHAIR;
    public static Zoom ZOOM;

    public static void register() {
        add(new AutoSprint());
        add(new Zoom());
        add(new Fullbright());
        add(new HudInfo());
        add(new CustomCrosshair());

        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT, Identifier.of("brimvisual", "overlay"),
                (g, tracker) -> HudOverlay.render(g));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            for (Feature feature : FEATURES) {
                feature.tick(client);
            }
        });
    }

    private static void add(Feature feature) {
        feature.registerKey();
        FEATURES.add(feature);
        if (feature instanceof Zoom zoom) {
            ZOOM = zoom;
        }
        if (feature instanceof HudInfo hudInfo) {
            HUD_INFO = hudInfo;
        }
        if (feature instanceof CustomCrosshair crosshair) {
            CROSSHAIR = crosshair;
        }
    }
}
