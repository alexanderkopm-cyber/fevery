package com.fever.visual.module.hud;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.BooleanSetting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.client.option.KeyBinding;
import java.awt.Color;

public class KeystrokesHUD extends Module {
    private final BooleanSetting showMouse = addSetting(new BooleanSetting("ShowMouse", true));
    private float wAnim, aAnim, sAnim, dAnim, lmbAnim, rmbAnim;

    public KeystrokesHUD() {
        super("Keystrokes", "Shows key presses", Category.HUD);
        enable();
    }

    public void render(DrawContext context, float tickDelta) {
        if (!isEnabled() || mc.player == null || mc.options == null) return;

        MatrixStack matrices = context.getMatrices();
        matrices.push();

        int x = 10;
        int y = mc.getWindow().getScaledHeight() - 80;
        int size = 20;
        int spacing = 2;

        updateAnimation(KeyBinding.isPressed(mc.options.forwardKey), wAnim);
        updateAnimation(KeyBinding.isPressed(mc.options.leftKey), aAnim);
        updateAnimation(KeyBinding.isPressed(mc.options.backKey), sAnim);
        updateAnimation(KeyBinding.isPressed(mc.options.rightKey), dAnim);

        drawKey(context, x + size + spacing, y, size, "W", wAnim);
        drawKey(context, x, y + size + spacing, size, "A", aAnim);
        drawKey(context, x + size + spacing, y + size + spacing, size, "S", sAnim);
        drawKey(context, x + (size + spacing) * 2, y + size + spacing, size, "D", dAnim);

        if (showMouse.getValue()) {
            int mouseY = y + (size + spacing) * 2;
            drawKey(context, x, mouseY, size, "LMB", lmbAnim);
            drawKey(context, x + size + spacing, mouseY, size, "RMB", rmbAnim);
        }

        matrices.pop();
    }

    private void updateAnimation(boolean pressed, float current) {
        // Animation logic
    }

    private void drawKey(DrawContext context, int x, int y, int size, String text, float animation) {
        int bgColor = new Color(60, 0, 90, 200).getRGB();
        int textColor = new Color(200, 100, 255).getRGB();
        
        context.fill(x, y, x + size, y + size, bgColor);
        int textWidth = mc.textRenderer.getWidth(text);
        context.drawText(mc.textRenderer, text, x + (size - textWidth) / 2, y + (size - 8) / 2, textColor, true);
    }
}
