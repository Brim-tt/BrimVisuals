package com.brimvisual;

import java.util.ArrayList;
import java.util.List;

public class FeatureManager {
    private static final List<Feature> FEATURES = new ArrayList<>();

    public static void register(Feature... features) {
        for (Feature f : features) {
            FEATURES.add(f);
        }
    }

    public static List<Feature> getAll() {
        return FEATURES;
    }
}
