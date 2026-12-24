package com.brimvisual.gui;

import com.brimvisual.CustomCrosshair;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class CrosshairEditorScreen extends Screen {
    private static final int CELL = 16;
    private final CustomCrosshair crosshair;
    private int gridX;
    private int gridY;

    public CrosshairEditorScreen(CustomCrosshair crosshair) {
        super(Text.literal("Редактор прицела"));
        this.crosshair = crosshair;
    }

    @Override
    protected void init() {
        int gridSize = CustomCrosshair.GRID * CELL;
        gridX = this.width / 2 - gridSize / 2;
        gridY = 40;

        for (int j = 0; j < CustomCrosshair.GRID; j++) {
            for (int i = 0; i < CustomCrosshair.GRID; i++) {
                final int index = j * CustomCrosshair.GRID + i;
                addDrawableChild(ButtonWidget.builder(Text.empty(), b -> crosshair.togglePixel(index))
                        .dimensions(gridX + i * CELL, gridY + j * CELL, CELL, CELL).build());
            }
        }

        int paletteY = gridY + gridSize + 22;
        int paletteTotal = CustomCrosshair.PALETTE.length * 20;
        int paletteX = this.width / 2 - paletteTotal / 2;
        for (int i = 0; i < CustomCrosshair.PALETTE.length; i++) {
            final int color = CustomCrosshair.PALETTE[i];
            addDrawableChild(ButtonWidget.builder(Text.empty(), b -> crosshair.selectColor(color))
                    .dimensions(paletteX + i * 20, paletteY, 18, 18).build());
        }

        int buttonsY = paletteY + 28;
        int half = this.width / 2;
        addDrawableChild(ButtonWidget.builder(Text.literal("Очистить"), b -> crosshair.clear())
                .dimensions(half - 105, buttonsY, 100, 20).build());
        addDrawableChild(ButtonWidget.builder(Text.literal("Назад в меню"), b -> backToMenu())
                .dimensions(half + 5, buttonsY, 100, 20).build());
    }

    private void backToMenu() {
        crosshair.save();
        if (this.client != null) {
            this.client.setScreen(new ClickGuiScreen());
        }
    }

    @Override
    public void close() {
        crosshair.save();
        super.close();
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        context.fill(0, 0, this.width, this.height, 0xC0101018);

        context.drawCenteredTextWithShadow(this.textRenderer, "Редактор прицела", this.width / 2, 14, 0x55FF55);
        context.drawText(this.textRenderer, "Клик по клетке - закрасить, повторный - стереть",
                gridX - 4, gridY - 12, 0xAAAAAA, true);

        super.render(context, mouseX, mouseY, delta);

        for (int j = 0; j < CustomCrosshair.GRID; j++) {
            for (int i = 0; i < CustomCrosshair.GRID; i++) {
                int color = crosshair.pixels[j * CustomCrosshair.GRID + i];
                int x = gridX + i * CELL;
                int y = gridY + j * CELL;
                context.fill(x, y, x + CELL, y + CELL,
                        color == 0 ? 0xFF14141C : 0xFF000000 | color);
                int border = 0xFF2A2A34;
                context.fill(x, y, x + CELL, y + 1, border);
                context.fill(x, y + CELL - 1, x + CELL, y + CELL, border);
                context.fill(x, y, x + 1, y + CELL, border);
                context.fill(x + CELL - 1, y, x + CELL, y + CELL, border);
            }
        }

        int gridSize = CustomCrosshair.GRID * CELL;
        int paletteY = gridY + gridSize + 22;
        int paletteTotal = CustomCrosshair.PALETTE.length * 20;
        int paletteX = this.width / 2 - paletteTotal / 2;

        for (int i = 0; i < CustomCrosshair.PALETTE.length; i++) {
            int color = CustomCrosshair.PALETTE[i];
            int x = paletteX + i * 20;
            context.fill(x, paletteY, x + 18, paletteY + 18, 0xFF000000 | color);
            if (color == crosshair.selectedColor) {
                context.fill(x, paletteY, x + 18, paletteY + 2, 0xFFFFFFFF);
                context.fill(x, paletteY + 16, x + 18, paletteY + 18, 0xFFFFFFFF);
                context.fill(x, paletteY, x + 2, paletteY + 18, 0xFFFFFFFF);
                context.fill(x + 16, paletteY, x + 18, paletteY + 18, 0xFFFFFFFF);
            }
        }

        context.drawText(this.textRenderer, "Цвет", paletteX, paletteY - 12, 0xAAAAAA, true);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
