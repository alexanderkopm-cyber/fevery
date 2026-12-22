package com.fever.visual.module.hud;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.BooleanSetting;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.client.render.RenderLayer;
import net.minecraft.util.Identifier;
import java.awt.Color;

public class TargetHUD extends Module {
    private final BooleanSetting showArmor = addSetting(new BooleanSetting("ShowArmor", true));
    private LivingEntity target;
    private float smoothHealth;

    public TargetHUD() {
        super("TargetHUD", "Shows target information", Category.HUD);
        enable();
    }

    public void setTarget(LivingEntity entity) {
        this.target = entity;
    }

    public void render(DrawContext context, float tickDelta) {
        if (!isEnabled() || target == null || mc.player == null) return;

        MatrixStack matrices = context.getMatrices();
        matrices.push();

        int x = 20;
        int y = 50;
        int width = 150;
        int height = 50;

        context.fill(x, y, x + width, y + height, new Color(40, 0, 60, 200).getRGB());
        context.fill(x + 1, y + 1, x + width - 1, y + height - 1, new Color(60, 0, 90, 150).getRGB());

        if (target instanceof PlayerEntity player) {
            Identifier skinTexture = player.getSkinTextures().texture();
            context.drawTexture(RenderLayer::getGuiTextured, skinTexture, x + 5, y + 5, 8, 8, 32, 32, 64, 64);
        }

        String name = target.getName().getString();
        context.drawText(mc.textRenderer, name, x + 45, y + 8, new Color(200, 100, 255).getRGB(), true);

        float targetHealth = target.getHealth();
        smoothHealth += (targetHealth - smoothHealth) * 0.1f;
        
        float healthPercent = smoothHealth / target.getMaxHealth();
        int healthBarWidth = (int) ((width - 50) * healthPercent);
        
        context.fill(x + 45, y + 20, x + 45 + healthBarWidth, y + 28, new Color(180, 50, 220).getRGB());
        context.drawText(mc.textRenderer, String.format("%.1f", smoothHealth), x + 45, y + 32, Color.WHITE.getRGB(), true);

        if (showArmor.getValue() && target instanceof PlayerEntity player) {
            int armorX = x + width - 40;
            int armorY = y + 10;
            for (int i = 3; i >= 0; i--) {
                if (!player.getInventory().armor.get(i).isEmpty()) {
                    context.drawItem(player.getInventory().armor.get(i), armorX, armorY);
                    armorY += 18;
                }
            }
        }

        matrices.pop();
    }
}
