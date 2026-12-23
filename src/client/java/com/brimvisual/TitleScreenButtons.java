package com.brimvisual;

import com.brimvisual.gui.ClickGuiScreen;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.gui.screen.TitleScreen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class TitleScreenButtons {
    public static void register() {
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof TitleScreen) {
                Screens.getButtons(screen).add(
                        ButtonWidget.builder(Text.literal("BrimVisual"), btn -> client.setScreen(new ClickGuiScreen()))
                                .dimensions(width / 2 - 100, height - 40, 200, 20)
                                .build());
            }
        });
    }
}
