package com.fever.visual.module.hud;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import java.awt.Color;

public class ArmorHUD extends Module {
    public ArmorHUD() {
        super("ArmorHUD", "Shows armor status", Category.HUD);
        enable();
    }

    public void render(DrawContext context, float tickDelta) {
        if (!isEnabled() || mc.player == null) return;

        MatrixStack matrices = context.getMatrices();
        matrices.push();

        int x = mc.getWindow().getScaledWidth() / 2 - 90;
        int y = mc.getWindow().getScaledHeight() - 50;

        for (int i = 3; i >= 0; i--) {
            ItemStack stack = mc.player.getInventory().armor.get(i);
            if (!stack.isEmpty()) {
                context.drawItem(stack, x, y);
                context.drawStackOverlay(mc.textRenderer, stack, x, y);
                y += 20;
            }
        }

        matrices.pop();
    }
}
