package com.fever.visual.mixin;

import com.fever.visual.FeverVisualClient;
import com.fever.visual.module.Module;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.gui.DrawContext;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(InGameOverlayRenderer.class)
public class InGameOverlayRendererMixin {
    @Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true)
    private static void onRenderFireOverlay(net.minecraft.client.MinecraftClient client, DrawContext context, CallbackInfo ci) {
        Module noFireOverlay = FeverVisualClient.moduleManager.getModule("NoFireOverlay").orElse(null);
        if (noFireOverlay != null && noFireOverlay.isEnabled()) {
            ci.cancel();
        }
    }
}
