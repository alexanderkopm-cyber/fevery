package com.fever.visual.gui;

import com.fever.visual.module.Module;
import net.minecraft.client.gui.DrawContext;
import java.awt.Color;

public class ModuleButton {
    private Module module;
    private Panel parent;
    private int x, y, width = 100, height = 16;
    private boolean extended;

    public ModuleButton(Module module, Panel parent) {
        this.module = module;
        this.parent = parent;
    }

    public void render(DrawContext context, int mouseX, int mouseY) {
        Color bgColor = module.isEnabled() ? 
            new Color(100, 0, 150, 200) : new Color(60, 0, 90, 200);
        context.fill(x, y, x + width, y + height, bgColor.getRGB());
        
        context.drawText(context.getTextRenderer(), module.getName(), x + 4, y + 4, 
            new Color(200, 100, 255).getRGB(), true);
    }

    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (mouseX >= x && mouseX <= x + width && mouseY >= y && mouseY <= y + height) {
            if (button == 0) {
                module.toggle();
                return true;
            }
        }
        return false;
    }

    public void setPosition(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public int getHeight() { return height; }
}
