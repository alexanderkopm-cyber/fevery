package com.fever.visual.gui;

import com.fever.visual.FeverVisualClient;
import com.fever.visual.module.Module;
import net.minecraft.client.gui.DrawContext;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class Panel {
    private String title;
    private int x, y, width, height;
    private boolean extended;
    private boolean dragging;
    private List<ModuleButton> buttons = new ArrayList<>();

    public Panel(String title, int x, int y, int width, int height) {
        this.title = title;
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.extended = true;
        
        FeverVisualClient.moduleManager.getModulesByCategory(
            FeverVisualClient.moduleManager.getModules().stream()
                .filter(m -> m.getCategory().getName().equals(title))
                .findFirst()
                .map(Module::getCategory)
                .orElse(null)
        ).forEach(module -> {
            buttons.add(new ModuleButton(module, this));
        });
    }

    public void render(DrawContext context, int mouseX, int mouseY) {
        context.fill(x, y, x + width, y + height, new Color(80, 0, 120, 200).getRGB());
        context.fill(x + 1, y + 1, x + width - 1, y + height - 1, new Color(120, 0, 180, 150).getRGB());
        
        int textWidth = context.getTextRenderer().getWidth(title);
        context.drawText(context.getTextRenderer(), title, x + (width - textWidth) / 2, y + 6, 
            new Color(200, 100, 255).getRGB(), true);

        if (extended) {
            int buttonY = y + height;
            for (ModuleButton button : buttons) {
                button.setPosition(x, buttonY);
                button.render(context, mouseX, mouseY);
                buttonY += button.getHeight();
            }
        }
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height) {
            if (button == 1) {
                extended = !extended;
            }
            return true;
        }
        
        if (extended) {
            for (ModuleButton moduleButton : buttons) {
                if (moduleButton.mouseClicked(mouseX, mouseY, button)) {
                    return true;
                }
            }
        }
        return false;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public void setPosition(int x, int y) { this.x = x; this.y = y; }
    public void setDragging(boolean dragging) { this.dragging = dragging; }
}
