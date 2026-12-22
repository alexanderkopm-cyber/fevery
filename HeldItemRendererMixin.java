package com.fever.visual.mixin;

import com.fever.visual.FeverVisualClient;
import com.fever.visual.module.Module;
import com.fever.visual.module.render.ViewModelModule;
import com.fever.visual.module.render.SwingAnimationModule;
import com.fever.visual.module.render.SwapAnimationModule;
import net.minecraft.client.render.item.HeldItemRenderer;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Arm;
import net.minecraft.util.Hand;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(HeldItemRenderer.class)
public class HeldItemRendererMixin {
    @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
    private void onRenderFirstPersonItem(float tickDelta, net.minecraft.client.render.VertexConsumerProvider vertexConsumers, 
            net.minecraft.client.util.math.MatrixStack matrices, net.minecraft.client.render.model.BakedModel model, 
            ItemStack stack, net.minecraft.client.render.item.ItemRenderState itemRenderState, CallbackInfo ci) {
        Module viewModelModule = FeverVisualClient.moduleManager.getModule("ViewModel").orElse(null);
        if (viewModelModule != null && viewModelModule.isEnabled()) {
            ViewModelModule viewModel = (ViewModelModule) viewModelModule;
            matrices.translate(viewModel.getPosX(), viewModel.getPosY(), viewModel.getPosZ());
            matrices.scale(viewModel.getScaleX(), viewModel.getScaleY(), viewModel.getScaleZ());
        }
    }
}
