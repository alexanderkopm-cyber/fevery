package com.fever.visual.module.hud;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.BooleanSetting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import java.awt.Color;

public class WatermarkHUD extends Module {
    private final BooleanSetting showFPS = addSetting(new BooleanSetting("ShowFPS", true));
    private final BooleanSetting showPing = addSetting(new BooleanSetting("ShowPing", true));

    public WatermarkHUD() {
        super("Watermark", "Shows watermark with stats", Category.HUD);
        enable();
    }

    public void render(DrawContext context, float tickDelta) {
        if (!isEnabled() || mc.player == null) return;

        MatrixStack matrices = context.getMatrices();
        matrices.push();
        
        String text = "Fever Visual";
        if (showFPS.getValue()) {
            text += " | FPS: " + mc.getCurrentFps();
        }
        if (showPing.getValue() && mc.getNetworkHandler() != null && mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()) != null) {
            text += " | Ping: " + mc.getNetworkHandler().getPlayerListEntry(mc.player.getUuid()).getLatency() + "ms";
        }

        int width = mc.textRenderer.getWidth(text) + 8;
        int height = 14;
        int x = 4;
        int y = 4;

        context.fill(x, y, x + width, y + height, new Color(80, 0, 120, 200).getRGB());
        context.fill(x + 1, y + 1, x + width - 1, y + height - 1, new Color(120, 0, 180, 150).getRGB());
        
        context.drawText(mc.textRenderer, text, x + 4, y + 3, new Color(200, 100, 255).getRGB(), true);
        
        matrices.pop();
    }
}
