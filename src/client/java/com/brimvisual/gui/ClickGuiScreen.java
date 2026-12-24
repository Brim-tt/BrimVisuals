package com.brimvisual.gui;

import com.brimvisual.Feature;
import com.brimvisual.FeatureManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_W = 170;
    private int panelX;
    private int panelY;
    private int panelH;

    public ClickGuiScreen() {
        super(Text.literal("BrimVisual"));
    }

    @Override
    protected void init() {
        panelX = this.width / 2 - PANEL_W / 2;
        panelY = this.height / 2 - 90;
        panelH = 30 + FeatureManager.FEATURES.size() * 26 + 36;
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0x90000000);

        context.fill(panelX, panelY, panelX + PANEL_W, panelY + panelH, 0xF0101018);
        context.fill(panelX, panelY, panelX + PANEL_W, panelY + 24, 0xF01A2A22);
        context.fill(panelX, panelY, panelX + PANEL_W, panelY + 1, 0xFF55FF55);

        context.drawCenteredTextWithShadow(this.textRenderer, "BrimVisual", panelX + PANEL_W / 2, panelY + 8, 0x55FF55);

        int y = panelY + 34;
        for (Feature feature : FeatureManager.FEATURES) {
            drawRow(context, feature, y, mouseX, mouseY);
            y += 26;
        }

        context.drawCenteredTextWithShadow(this.textRenderer, "Esc - закрыть", panelX + PANEL_W / 2, panelY + panelH - 14, 0x888888);
    }

    private void drawRow(DrawContext context, Feature feature, int y, int mouseX, int mouseY) {
        int x = panelX + 12;
        int w = PANEL_W - 24;
        boolean hover = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + 20;
        boolean on = feature.isEnabled();

        if (hover) {
            context.fill(x, y, x + w, y + 20, 0x30282828);
        }
        int border = on ? 0xFF55FF55 : 0xFF3A3A44;
        context.fill(x, y, x + w, y + 1, border);
        context.fill(x, y + 19, x + w, y + 20, border);
        context.fill(x, y, x + 1, y + 20, border);
        context.fill(x + w - 1, y, x + w, y + 20, border);

        context.drawText(this.textRenderer, feature.getName(), x + 6, y + 6, 0xFFFFFF, true);
        String state = on ? "ВКЛ" : "ВЫКЛ";
        context.drawText(this.textRenderer, state, x + w - 6 - this.textRenderer.getWidth(state), y + 6, on ? 0x55FF55 : 0x888888, true);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button == 0) {
            int y = panelY + 34;
            for (Feature feature : FeatureManager.FEATURES) {
                int x = panelX + 12;
                int w = PANEL_W - 24;
                if (mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + 20) {
                    feature.setEnabled(!feature.isEnabled());
                    feature.onToggle(this.client);
                    return true;
                }
                y += 26;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
