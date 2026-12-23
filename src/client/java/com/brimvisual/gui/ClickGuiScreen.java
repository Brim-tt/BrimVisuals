package com.brimvisual.gui;

import com.brimvisual.Feature;
import com.brimvisual.FeatureManager;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {
    public ClickGuiScreen() {
        super(Text.literal("BrimVisual"));
    }

    @Override
    protected void init() {
        int y = this.height / 4;

        for (Feature feature : FeatureManager.FEATURES) {
            ButtonWidget button = ButtonWidget.builder(
                    Text.literal(feature.getName() + ": " + (feature.isEnabled() ? "ВКЛ" : "ВЫКЛ")),
                    btn -> {
                        feature.toggle();
                        btn.setMessage(Text.literal(feature.getName() + ": " + (feature.isEnabled() ? "ВКЛ" : "ВЫКЛ")));
                    })
                    .dimensions(this.width / 2 - 100, y, 200, 20)
                    .build();
            this.addDrawableChild(button);
            y += 24;
        }

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), btn -> this.close())
                .dimensions(this.width / 2 - 100, y + 10, 200, 20)
                .build());
    }
}
