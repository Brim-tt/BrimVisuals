package com.brimvisual;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.MinecraftClient;
import net.minecraft.util.Identifier;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class FeatureManager {
    public static final List<Feature> FEATURES = new ArrayList<>();
    public static HudInfo HUD_INFO;
    public static CustomCrosshair CROSSHAIR;
    public static Zoom ZOOM;

    public static void register() {
        add(new AutoSprint());
        Zoom zoom = new Zoom();
        add(zoom);
        ZOOM = zoom;
        add(new Fullbright());
        add(new HudInfo());

        CustomCrosshair crosshair = new CustomCrosshair();
        crosshair.load();
        add(crosshair);

        Map<String, Boolean> states = FeatureConfig.load();
        for (Feature feature : FEATURES) {
            Boolean state = states.get(feature.getName());
            if (state != null && state) {
                feature.setEnabled(true);
            }
        }

        HudElementRegistry.attachElementBefore(
                VanillaHudElements.CHAT, Identifier.of("brimvisual", "overlay"),
                (g, tracker) -> HudOverlay.render(g));

        HudElementRegistry.replaceElement(VanillaHudElements.CROSSHAIR, prev -> (context, tick) -> {
            if (CROSSHAIR != null && CROSSHAIR.isEnabled()) {
                CROSSHAIR.renderCentered(context, MinecraftClient.getInstance());
            } else {
                prev.render(context, tick);
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            for (Feature feature : FEATURES) {
                if (feature == ZOOM) {
                    continue;
                }
                feature.tick(client);
            }
        });
    }

    public static void saveStates() {
        FeatureConfig.save(FEATURES);
    }

    private static void add(Feature feature) {
        feature.registerKey();
        FEATURES.add(feature);
        if (feature instanceof HudInfo hudInfo) {
            HUD_INFO = hudInfo;
        }
        if (feature instanceof CustomCrosshair crosshair) {
            CROSSHAIR = crosshair;
        }
    }
}
