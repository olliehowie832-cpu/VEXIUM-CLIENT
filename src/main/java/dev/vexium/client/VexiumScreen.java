package dev.vexium.client;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.Click;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public final class VexiumScreen extends Screen {
    private static final int PANEL = 0xF0141520;
    private static final int SIDEBAR = 0xF00D0E16;
    private static final int TEXT = 0xFFF0F0F5;
    private static final int MUTED = 0xFF9B9CAB;
    private static final String[] CATEGORIES = {
        "Overview", "Combat", "Movement", "Blocks", "Render",
        "Player", "Visuals", "Camera", "HUD", "Utility", "Settings"
    };
    private int selected = 0;

    public VexiumScreen() {
        super(Text.literal("VEXIUM CLIENT"));
    }

    private static int accent() {
        return switch (VexiumConfig.theme) {
            case PURPLE -> 0xFFAA72FF;
            case ICE -> 0xFF66D9FF;
            case BLOOD -> 0xFFFF596B;
            case NATURE -> 0xFF65D68A;
            case GOLD -> 0xFFFFC65C;
        };
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        this.renderBackground(context, mouseX, mouseY, delta);
        int accent = accent();
        int panelWidth = Math.min(820, width - 32);
        int panelHeight = Math.min(500, height - 32);
        int left = (width - panelWidth) / 2;
        int top = (height - panelHeight) / 2;
        int right = left + panelWidth;
        int bottom = top + panelHeight;

        context.fill(left, top, right, bottom, PANEL);
        context.fill(left, top, right, top + 3, accent);
        context.fill(left, top + 3, left + 190, bottom, SIDEBAR);

        context.drawText(textRenderer, "VEXIUM", left + 22, top + 20, accent, false);
        context.drawText(textRenderer, "CLIENT  /  FABRIC 1.21.11", left + 22, top + 40, MUTED, false);
        context.fill(left + 16, top + 62, left + 174, top + 63, 0xFF292A35);

        for (int i = 0; i < CATEGORIES.length; i++) {
            int y = top + 78 + i * 32;
            boolean active = i == selected;
            if (active) {
                context.fill(left + 12, y - 5, left + 178, y + 23, 0xFF292039);
                context.fill(left + 12, y - 5, left + 15, y + 23, accent);
            }
            context.drawText(textRenderer, CATEGORIES[i], left + 27, y + 3,
                active ? accent : TEXT, false);
        }

        int contentX = left + 218;
        int contentRight = right - 28;
        context.drawText(textRenderer, CATEGORIES[selected].toUpperCase(), contentX, top + 28, TEXT, false);
        context.drawText(textRenderer, "A clean client-side workspace for VEXIUM.", contentX, top + 49, MUTED, false);

        if (selected == 0) {
            drawInfoCard(context, contentX, top + 88, contentRight, top + 166,
                "WELCOME TO VEXIUM", "The interface foundation is loaded. Only implemented features will be listed as available.", accent);
            drawInfoCard(context, contentX, top + 182, contentRight, top + 260,
                "QUICK ACCESS", "Use the sidebar to browse categories. Press RIGHT SHIFT to close this screen.", accent);
            drawInfoCard(context, contentX, top + 276, contentRight, top + 354,
                "BUILD STATUS", "Interface and saved theme settings are included. Gameplay modules are not yet implemented.", accent);
        } else if (selected == 10) {
            context.drawText(textRenderer, "APPEARANCE", contentX, top + 91, accent, false);
            drawButton(context, contentX, top + 116, contentRight, top + 154,
                "THEME: " + VexiumConfig.theme.name(), accent, mouseX, mouseY);
            context.drawText(textRenderer, "Click to cycle through Purple, Ice, Blood, Nature and Gold.",
                contentX, top + 164, MUTED, false);
            context.drawText(textRenderer, "GUI STYLE", contentX, top + 205, accent, false);
            context.fill(contentX, top + 230, contentRight, top + 268, 0xFF20212D);
            context.drawText(textRenderer, "MODERN PANEL", contentX + 12, top + 244, TEXT, false);
            context.drawText(textRenderer, "Dropdown layout is planned, not implemented yet.",
                contentX, top + 280, MUTED, false);
            context.drawText(textRenderer, "Settings are saved to config/vexium.json.",
                contentX, top + 316, MUTED, false);
        } else {
            drawInfoCard(context, contentX, top + 88, contentRight, top + 166,
                "NO ACTIVE MODULES", "This category is a placeholder until its features have real implementations and tests.", accent);
            context.drawText(textRenderer, "VEXIUM does not claim unimplemented features are working.",
                contentX, top + 190, MUTED, false);
        }

        context.drawText(textRenderer, "RIGHT SHIFT  •  CLOSE MENU", contentX, bottom - 28, accent, false);
        super.render(context, mouseX, mouseY, delta);
    }

    private void drawInfoCard(DrawContext context, int x, int y, int right, int bottom,
                              String heading, String body, int accent) {
        context.fill(x, y, right, bottom, 0xFF1B1C28);
        context.fill(x, y, x + 2, bottom, accent);
        context.drawText(textRenderer, heading, x + 14, y + 13, accent, false);
        context.drawText(textRenderer, body, x + 14, y + 36, TEXT, false);
    }

    private void drawButton(DrawContext context, int x, int y, int right, int bottom,
                            String label, int accent, int mouseX, int mouseY) {
        boolean hovered = mouseX >= x && mouseX <= right && mouseY >= y && mouseY <= bottom;
        context.fill(x, y, right, bottom, hovered ? 0xFF343044 : 0xFF242532);
        context.fill(x, y, x + 2, bottom, accent);
        context.drawText(textRenderer, label, x + 12, y + 14, TEXT, false);
    }

    @Override
    public boolean mouseClicked(Click click, boolean doubled) {
        double mouseX = click.x();
        double mouseY = click.y();

        if (click.button() != 0) {
            return super.mouseClicked(click, doubled);
        }

        int panelWidth = Math.min(820, width - 32);
        int panelHeight = Math.min(500, height - 32);
        int left = (width - panelWidth) / 2;
        int top = (height - panelHeight) / 2;

        if (mouseX >= left + 12 && mouseX <= left + 178) {
            int index = (int) ((mouseY - (top + 73)) / 32);
            if (index >= 0 && index < CATEGORIES.length) {
                selected = index;
                return true;
            }
        }

        if (selected == 10) {
            int contentX = left + 218;
            int contentRight = left + panelWidth - 28;
            if (mouseX >= contentX && mouseX <= contentRight
                && mouseY >= top + 116 && mouseY <= top + 154) {
                VexiumConfig.Theme[] themes = VexiumConfig.Theme.values();
                VexiumConfig.theme = themes[(VexiumConfig.theme.ordinal() + 1) % themes.length];
                VexiumConfig.save();
                return true;
            }
        }

        return super.mouseClicked(click, doubled);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
