package com.brimvisual;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;

public class CustomCrosshair extends Feature {
    public static final int GRID = 9;
    public static final int[] PALETTE = {
            0xFFFFFF, 0x55FF55, 0xFF5555, 0xFFFF55,
            0x55FFFF, 0xFF55FF, 0xFFAA00, 0xAAAAAA
    };

    public final int[] pixels = new int[GRID * GRID];
    public int selectedColor = 0x55FF55;

    public CustomCrosshair() {
        super("Custom Crosshair");
        loadDefault();
    }

    public void loadDefault() {
        Arrays.fill(pixels, 0);
        for (int i = 0; i < GRID; i++) {
            pixels[4 * GRID + i] = 0x55FF55;
            pixels[i * GRID + 4] = 0x55FF55;
        }
    }

    public void togglePixel(int index) {
        pixels[index] = (pixels[index] == selectedColor) ? 0 : selectedColor;
        save();
    }

    public void selectColor(int color) {
        selectedColor = color;
        save();
    }

    public void clear() {
        Arrays.fill(pixels, 0);
        save();
    }

    private int pixelSize(MinecraftClient client) {
        double scale = client.getWindow().getScaleFactor();
        if (scale >= 3.5) {
            return 2;
        }
        return 1;
    }

    public void renderCentered(DrawContext context, MinecraftClient client) {
        int cx = client.getWindow().getScaledWidth() / 2;
        int cy = client.getWindow().getScaledHeight() / 2;
        int size = pixelSize(client);
        int half = GRID * size / 2;
        for (int j = 0; j < GRID; j++) {
            for (int i = 0; i < GRID; i++) {
                int color = pixels[j * GRID + i];
                if (color == 0) {
                    continue;
                }
                int x = cx - half + i * size;
                int y = cy - half + j * size;
                context.fill(x, y, x + size, y + size, 0xFF000000 | color);
            }
        }
    }

    public void save() {
        try {
            Path path = FabricLoader.getInstance().getConfigDir().resolve("brimvisual_crosshair.json");
            JsonObject obj = new JsonObject();
            obj.addProperty("color", selectedColor);
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < pixels.length; i++) {
                if (i > 0) {
                    sb.append(',');
                }
                sb.append(pixels[i]);
            }
            obj.addProperty("pixels", sb.toString());
            Files.writeString(path, obj.toString());
        } catch (Exception e) {
            OptionsUtil.LOGGER.error("BrimVisual: не удалось сохранить прицел", e);
        }
    }

    public void load() {
        try {
            Path path = FabricLoader.getInstance().getConfigDir().resolve("brimvisual_crosshair.json");
            if (!Files.exists(path)) {
                return;
            }
            JsonObject obj = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
            selectedColor = obj.get("color").getAsInt();
            String[] parts = obj.get("pixels").getAsString().split(",");
            for (int i = 0; i < pixels.length && i < parts.length; i++) {
                pixels[i] = Integer.parseInt(parts[i].trim());
            }
        } catch (Exception e) {
            OptionsUtil.LOGGER.error("BrimVisual: не удалось загрузить прицел, оставляю стандартный", e);
        }
    }
}
