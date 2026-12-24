package com.brimvisual;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FeatureConfig {
    private static Path path() {
        return FabricLoader.getInstance().getConfigDir().resolve("brimvisual_features.json");
    }

    public static void save(List<Feature> features) {
        try {
            JsonObject obj = new JsonObject();
            for (Feature feature : features) {
                obj.addProperty(feature.getName(), feature.isEnabled());
            }
            Files.writeString(path(), obj.toString());
        } catch (Exception ignored) {
        }
    }

    public static Map<String, Boolean> load() {
        Map<String, Boolean> states = new HashMap<>();
        try {
            Path p = path();
            if (!Files.exists(p)) {
                return states;
            }
            JsonObject obj = JsonParser.parseString(Files.readString(p)).getAsJsonObject();
            for (String key : obj.keySet()) {
                states.put(key, obj.get(key).getAsBoolean());
            }
        } catch (Exception ignored) {
        }
        return states;
    }
}
