package com.fever.visual.mixin;

import com.fever.visual.FeverVisualClient;
import com.fever.visual.module.Module;
import com.fever.visual.module.hud.*;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameHud;
import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameHud.class)
public class InGameHudMixin {
    @Inject(method = "render", at = @At("TAIL"))
    private void onRender(net.minecraft.client.gui.DrawContext context, RenderTickCounter tickCounter, CallbackInfo ci) {
        Module watermark = FeverVisualClient.moduleManager.getModule("Watermark").orElse(null);
        if (watermark != null && watermark.isEnabled()) {
            ((WatermarkHUD) watermark).render(context, tickCounter.getTickDelta(true));
        }

        Module targetHUD = FeverVisualClient.moduleManager.getModule("TargetHUD").orElse(null);
        if (targetHUD != null && targetHUD.isEnabled()) {
            ((TargetHUD) targetHUD).render(context, tickCounter.getTickDelta(true));
        }

        Module armorHUD = FeverVisualClient.moduleManager.getModule("ArmorHUD").orElse(null);
        if (armorHUD != null && armorHUD.isEnabled()) {
            ((ArmorHUD) armorHUD).render(context, tickCounter.getTickDelta(true));
        }

        Module keystrokes = FeverVisualClient.moduleManager.getModule("Keystrokes").orElse(null);
        if (keystrokes != null && keystrokes.isEnabled()) {
            ((KeystrokesHUD) keystrokes).render(context, tickCounter.getTickDelta(true));
        }

        Module quickSwap = FeverVisualClient.moduleManager.getModule("QuickSwap").orElse(null);
        if (quickSwap != null && quickSwap.isEnabled()) {
            ((QuickSwapModule) quickSwap).render(context, tickCounter.getTickDelta(true));
        }
    }
}
