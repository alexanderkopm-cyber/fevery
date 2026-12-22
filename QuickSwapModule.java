package com.fever.visual.module.hud;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import java.awt.Color;

public class QuickSwapModule extends Module {
    private int selectedSlot = 0;

    public QuickSwapModule() {
        super("QuickSwap", "Quick item swap menu", Category.HUD);
    }

    @Override
    public void onTick() {
        if (mc.player != null && mc.currentScreen == null) {
            selectedSlot = (selectedSlot + 1) % 3;
            mc.player.getInventory().selectedSlot = selectedSlot;
        }
    }

    public void render(DrawContext context, float tickDelta) {
        if (!isEnabled() || mc.player == null) return;

        MatrixStack matrices = context.getMatrices();
        matrices.push();

        int x = mc.getWindow().getScaledWidth() / 2 - 45;
        int y = mc.getWindow().getScaledHeight() - 60;
        int slotSize = 24;
        int spacing = 4;

        context.fill(x - 2, y - 2, x + (slotSize + spacing) * 3, y + slotSize + 2, new Color(40, 0, 60, 200).getRGB());

        for (int i = 0; i < 3; i++) {
            int slotX = x + i * (slotSize + spacing);
            ItemStack stack = mc.player.getInventory().getStack(i);
            
            if (i == selectedSlot) {
                context.fill(slotX - 1, y - 1, slotX + slotSize + 1, y + slotSize + 1, new Color(180, 50, 220).getRGB());
            }
            
            context.drawItem(stack, slotX + 4, y + 4);
        }

        matrices.pop();
    }
}
