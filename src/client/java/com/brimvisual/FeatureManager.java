package com.brimvisual;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

import java.util.List;

public class FeatureManager {
    public static final List<Feature> FEATURES = List.of(new AutoSprint(), new Zoom());

    public static void register() {
        for (Feature feature : FEATURES) {
            feature.registerKey();
        }
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            for (Feature feature : FEATURES) {
                feature.tick(client);
            }
        });
    }
}
