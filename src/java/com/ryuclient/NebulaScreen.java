package com.ryuclient;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class NebulaScreen extends Screen {
    private static final int PURPLE = 0xFFB66CFF;
    private static final int TEXT = 0xFFEFE2FF;
    private final List<Row> rows = new ArrayList<>();
    private String search = "";

    public NebulaScreen() { super(Component.literal("RyuClient - Nebula")); }

    @Override
    protected void init() { rebuildRows(); }

    private void rebuildRows() {
        rows.clear();
        int i = 0;
        for (String name : RyuClient.MODULES.all().keySet()) {
            rows.add(new Row(name, 24 + (i % 2) * 178, 66 + (i / 2) * 31));
            i++;
        }
    }

    @Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float delta) {
        g.fill(0, 0, width, height, 0xB8000010);
        int left = width / 2 - 190, top = height / 2 - 145;
        g.fill(left, top, left + 380, top + 290, 0xF20D0A18);
        g.fill(left, top, left + 380, top + 3, PURPLE);
        g.fill(left, top, left + 3, top + 290, 0xFF7142B8);
        g.drawString(font, "RYUCLIENT", left + 17, top + 13, TEXT, false);
        g.drawString(font, "N E B U L A   //   P V P   +   U T I L I T Y", left + 17, top + 29, 0xFFB99BD5, false);
        g.drawString(font, "MADE BY ARCHIVERYUZO", left + 247, top + 13, 0xFFB66CFF, false);
        g.fill(left + 15, top + 47, left + 365, top + 48, 0xFF50366D);
        g.drawString(font, "MODULES", left + 17, top + 54, PURPLE, false);
        for (Row row : rows) {
            int x = left + row.x, y = top + row.y - 66;
            boolean on = RyuClient.MODULES.enabled(row.name);
            boolean hover = mouseX >= x && mouseX <= x + 164 && mouseY >= y && mouseY <= y + 25;
            g.fill(x, y, x + 164, y + 25, hover ? 0xFF302044 : 0xFF20172D);
            g.fill(x, y, x + 2, y + 25, on ? PURPLE : 0xFF51445D);
            g.drawString(font, row.name, x + 9, y + 8, TEXT, false);
            g.fill(x + 137, y + 8, x + 155, y + 17, on ? 0xFF9C5BDE : 0xFF51445D);
            g.fill(x + (on ? 147 : 139), y + 9, x + (on ? 154 : 146), y + 16, 0xFFFFFFFF);
        }
        g.drawString(font, "MADE BY ARCHIVERYUZO  |  RIGHT SHIFT: GUI  |  C: ZOOM", left + 17, top + 271, 0xFF9E8BAD, false);
        super.render(g, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(net.minecraft.client.input.MouseButtonEvent event, boolean doubleClick) {
        double mouseX = event.x(), mouseY = event.y();
        int left = width / 2 - 190, top = height / 2 - 145;
        if (event.button() == 0) {
            for (Row row : rows) {
                int x = left + row.x, y = top + row.y - 66;
                if (mouseX >= x && mouseX <= x + 164 && mouseY >= y && mouseY <= y + 25) {
                    RyuClient.MODULES.toggle(row.name);
                    return true;
                }
            }
        }
        return super.mouseClicked(event, doubleClick);
    }

    @Override
    public boolean isPauseScreen() { return false; }
    private record Row(String name, int x, int y) {}
}
