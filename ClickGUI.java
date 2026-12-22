package com.fever.visual.gui;

import com.fever.visual.FeverVisualClient;
import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class ClickGUI extends Screen {
    private List<Panel> panels = new ArrayList<>();
    private Panel draggingPanel;
    private int dragOffsetX, dragOffsetY;

    public ClickGUI() {
        super(Text.literal("Fever Visual GUI"));
        initializePanels();
    }

    private void initializePanels() {
        int x = 20;
        for (Category category : Category.values()) {
            panels.add(new Panel(category.getName(), x, 20, 100, 20));
            x += 110;
        }
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        renderBackground(context, mouseX, mouseY, delta);
        
        for (Panel panel : panels) {
            panel.render(context, mouseX, mouseY);
        }
        
        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        for (Panel panel : panels) {
            if (mouseX >= panel.getX() && mouseX <= panel.getX() + panel.getWidth() &&
                mouseY >= panel.getY() && mouseY <= panel.getY() + panel.getHeight()) {
                draggingPanel = panel;
                dragOffsetX = (int) (mouseX - panel.getX());
                dragOffsetY = (int) (mouseY - panel.getY());
                panel.setDragging(true);
                return true;
            }
            
            if (panel.mouseClicked(mouseX, mouseY, button)) {
                return true;
            }
        }
        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseReleased(double mouseX, double mouseY, int button) {
        if (draggingPanel != null) {
            draggingPanel.setDragging(false);
            draggingPanel = null;
            FeverVisualClient.configManager.saveConfig();
            return true;
        }
        return super.mouseReleased(mouseX, mouseY, button);
    }

    @Override
    public boolean mouseDragged(double mouseX, double mouseY, int button, double deltaX, double deltaY) {
        if (draggingPanel != null) {
            int newX = (int) (mouseX - dragOffsetX);
            int newY = (int) (mouseY - dragOffsetY);
            
            if (newX >= 0 && newX + draggingPanel.getWidth() <= width &&
                newY >= 0 && newY + draggingPanel.getHeight() <= height) {
                draggingPanel.setPosition(newX, newY);
            }
            return true;
        }
        return super.mouseDragged(mouseX, mouseY, button, deltaX, deltaY);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void close() {
        FeverVisualClient.configManager.saveConfig();
        super.close();
    }
}
