package com.brimvisual.gui;

import com.brimvisual.Feature;
import com.brimvisual.FeatureManager;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.List;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_X = 10;
    private static final int PANEL_Y = 30;
    private static final int PANEL_W = 120;
    private static final int ITEM_H = 20;

    private int hovered = -1;

    public ClickGuiScreen() {
        super(Component.literal("BrimVisual"));
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        List<Feature> list = FeatureManager.getAll();
        int panelH = ITEM_H * list.size() + 22;

        g.fill(0, 0, this.width, this.height, 0x55000000);
        g.fill(PANEL_X, PANEL_Y, PANEL_X + PANEL_W, PANEL_Y + panelH, 0xE0101018);

        g.fill(PANEL_X, PANEL_Y, PANEL_X + PANEL_W, PANEL_Y + 1, 0xFF3D99F0);
        g.fill(PANEL_X, PANEL_Y + panelH - 1, PANEL_X + PANEL_W, PANEL_Y + panelH, 0xFF3D99F0);
        g.fill(PANEL_X, PANEL_Y, PANEL_X + 1, PANEL_Y + panelH, 0xFF3D99F0);
        g.fill(PANEL_X + PANEL_W - 1, PANEL_Y, PANEL_X + PANEL_W, PANEL_Y + panelH, 0xFF3D99F0);

        g.drawString(this.font, "BrimVisual", PANEL_X + 6, PANEL_Y + 5, 0xFF3D99F0);

        hovered = -1;
        for (int i = 0; i < list.size(); i++) {
            Feature f = list.get(i);
            int y = PANEL_Y + 20 + i * ITEM_H;
            boolean hover = mouseX >= PANEL_X && mouseX <= PANEL_X + PANEL_W
                    && mouseY >= y && mouseY < y + ITEM_H;
            if (hover) hovered = i;

            if (hover) g.fill(PANEL_X, y, PANEL_X + PANEL_W, y + ITEM_H, 0x30FFFFFF);
            if (f.isEnabled()) g.fill(PANEL_X, y, PANEL_X + 3, y + ITEM_H, 0xFF00E060);

            int color = f.isEnabled() ? 0xFF00E060 : 0xFFE0E0E0;
            g.drawString(this.font, f.getName(), PANEL_X + 8, y + 6, color);
        }

        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0 && hovered >= 0) {
            FeatureManager.getAll().get(hovered).toggle();
            return true;
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }

    @Override
    public void onClose() {
        this.minecraft.setScreen(null);
    }
}
