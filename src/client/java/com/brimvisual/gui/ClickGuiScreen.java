package com.brimvisual.gui;

import com.brimvisual.Feature;
import com.brimvisual.FeatureConfig;
import com.brimvisual.FeatureManager;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    private static final int PANEL_W = 200;

    public ClickGuiScreen() {
        super(Text.literal("BrimVisual"));
    }

    private String label(Feature feature) {
        return feature.getName() + ": " + (feature.isEnabled() ? "ВКЛ" : "ВЫКЛ");
    }

    @Override
    protected void init() {
        boolean hasEditor = FeatureManager.CROSSHAIR != null;
        int panelX = this.width / 2 - PANEL_W / 2;
        int y = this.height / 2 - 100;

        for (Feature feature : FeatureManager.FEATURES) {
            ButtonWidget button = ButtonWidget.builder(Text.literal(label(feature)), b -> {
                feature.setEnabled(!feature.isEnabled());
                feature.onToggle(this.client);
                b.setMessage(Text.literal(label(feature)));
                FeatureConfig.save(FeatureManager.FEATURES);
            }).dimensions(panelX + 10, y + 30, PANEL_W - 20, 20).build();
            addDrawableChild(button);
            y += 26;
        }

        if (hasEditor) {
            addDrawableChild(ButtonWidget.builder(Text.literal("Редактор прицела"), b ->
                    this.client.setScreen(new CrosshairEditorScreen(FeatureManager.CROSSHAIR)))
                    .dimensions(panelX + 10, y + 36, PANEL_W - 20, 20).build());
            y += 26;
        }

        addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), b -> close())
                .dimensions(panelX + 10, y + 38, PANEL_W - 20, 20).build());
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        int panelX = this.width / 2 - PANEL_W / 2;
        int panelY = this.height / 2 - 110;
        int panelH = 130 + FeatureManager.FEATURES.size() * 26
                + (FeatureManager.CROSSHAIR != null ? 26 : 0);

        context.fill(0, 0, this.width, this.height, 0x90000000);
        context.fill(panelX, panelY, panelX + PANEL_W, panelY + panelH, 0xE0101018);
        context.fill(panelX, panelY, panelX + PANEL_W, panelY + 1, 0xFF55FF55);
        context.drawCenteredTextWithShadow(this.textRenderer, "BrimVisual", panelX + PANEL_W / 2, panelY + 10, 0x55FF55);

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
