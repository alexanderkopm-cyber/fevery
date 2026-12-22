package com.fever.visual.render;

import com.fever.visual.FeverVisualClient;
import com.fever.visual.module.Module;
import com.fever.visual.module.render.*;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.render.*;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.util.math.Vec3d;
import org.joml.Matrix4f;
import org.joml.Vector3f;
import java.awt.Color;

public class RenderManager {
    public static void initialize() {
        WorldRenderEvents.AFTER_ENTITIES.register(RenderManager::onWorldRender);
    }

    private static void onWorldRender(WorldRenderContext context) {
        MatrixStack matrices = context.matrixStack();
        Camera camera = context.camera();
        
        renderTrails(matrices, camera);
        renderHitboxes(context);
        renderJumpCircles(matrices, camera);
    }

    private static void renderTrails(MatrixStack matrices, Camera camera) {
        Module trailsModule = FeverVisualClient.moduleManager.getModule("Trails").orElse(null);
        if (trailsModule == null || !trailsModule.isEnabled()) return;

        TrailsModule trails = (TrailsModule) trailsModule;
        if (trails.getTrailPoints().size() < 2) return;

        matrices.push();
        Vec3d camPos = camera.getPos();
        matrices.translate(-camPos.x, -camPos.y, -camPos.z);

        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.begin(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.TRIANGLE_STRIP);

        for (int i = 0; i < trails.getTrailPoints().size() - 1; i++) {
            Vec3d point = trails.getTrailPoints().get(i);
            Vec3d nextPoint = trails.getTrailPoints().get(i + 1);
            
            Color color = trails.isRainbow() ? 
                getRainbowColor(i * 10) : new Color(180, 50, 220, 150);

            buffer.vertex((float) point.x, (float) point.y, (float) point.z)
                  .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
            buffer.vertex((float) nextPoint.x, (float) nextPoint.y, (float) nextPoint.z)
                  .color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        }

        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        BufferRenderer.drawWithGlobalProgram(buffer.end());
        matrices.pop();
    }

    private static void renderHitboxes(WorldRenderContext context) {
        Module hitboxModule = FeverVisualClient.moduleManager.getModule("Hitbox").orElse(null);
        if (hitboxModule == null || !hitboxModule.isEnabled()) return;

        HitboxModule hitbox = (HitboxModule) hitboxModule;
        MatrixStack matrices = context.matrixStack();
        Camera camera = context.camera();

        matrices.push();
        Vec3d camPos = camera.getPos();
        matrices.translate(-camPos.x, -camPos.y, -camPos.z);

        context.world().getEntities().forEach(entity -> {
            if (entity == context.client().player) return;

            double size = hitbox.getSize();
            Vec3d pos = entity.getPos();
            
            RenderSystem.setShader(GameRenderer::getPositionColorProgram);
            Tessellator tessellator = Tessellator.getInstance();
            BufferBuilder buffer = tessellator.begin(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.DEBUG_LINES);

            Color color = new Color(180, 50, 220, 200);
            float minX = (float) (pos.x - size);
            float minY = (float) (pos.y - size);
            float minZ = (float) (pos.z - size);
            float maxX = (float) (pos.x + size);
            float maxY = (float) (pos.y + size);
            float maxZ = (float) (pos.z + size);

            drawBox(buffer, minX, minY, minZ, maxX, maxY, maxZ, color);

            BufferRenderer.drawWithGlobalProgram(buffer.end());
        });

        matrices.pop();
    }

    private static void renderJumpCircles(MatrixStack matrices, Camera camera) {
        Module jumpCirclesModule = FeverVisualClient.moduleManager.getModule("JumpCircles").orElse(null);
        if (jumpCirclesModule == null || !jumpCirclesModule.isEnabled()) return;

        JumpCirclesModule jumpCircles = (JumpCirclesModule) jumpCirclesModule;
        
        matrices.push();
        Vec3d camPos = camera.getPos();
        matrices.translate(-camPos.x, -camPos.y, -camPos.z);

        RenderSystem.setShader(GameRenderer::getPositionColorProgram);
        Tessellator tessellator = Tessellator.getInstance();
        BufferBuilder buffer = tessellator.begin(VertexFormats.POSITION_COLOR, VertexFormat.DrawMode.TRIANGLE_FAN);

        double radius = jumpCircles.getRadius();
        Color color = new Color(180, 50, 220, 100);
        
        buffer.vertex(0, 0, 0).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        for (int i = 0; i <= 36; i++) {
            double angle = Math.toRadians(i * 10);
            float x = (float) (Math.cos(angle) * radius);
            float z = (float) (Math.sin(angle) * radius);
            buffer.vertex(x, 0, z).color(color.getRed(), color.getGreen(), color.getBlue(), color.getAlpha());
        }

        BufferRenderer.drawWithGlobalProgram(buffer.end());
        matrices.pop();
    }

    private static void drawBox(BufferBuilder buffer, float minX, float minY, float minZ, 
                                float maxX, float maxY, float maxZ, Color color) {
        int r = color.getRed(), g = color.getGreen(), b = color.getBlue(), a = color.getAlpha();
        
        buffer.vertex(minX, minY, minZ).color(r, g, b, a);
        buffer.vertex(maxX, minY, minZ).color(r, g, b, a);
        
        buffer.vertex(maxX, minY, minZ).color(r, g, b, a);
        buffer.vertex(maxX, minY, maxZ).color(r, g, b, a);
        
        buffer.vertex(maxX, minY, maxZ).color(r, g, b, a);
        buffer.vertex(minX, minY, maxZ).color(r, g, b, a);
        
        buffer.vertex(minX, minY, maxZ).color(r, g, b, a);
        buffer.vertex(minX, minY, minZ).color(r, g, b, a);
        
        buffer.vertex(minX, maxY, minZ).color(r, g, b, a);
        buffer.vertex(maxX, maxY, minZ).color(r, g, b, a);
        
        buffer.vertex(maxX, maxY, minZ).color(r, g, b, a);
        buffer.vertex(maxX, maxY, maxZ).color(r, g, b, a);
        
        buffer.vertex(maxX, maxY, maxZ).color(r, g, b, a);
        buffer.vertex(minX, maxY, maxZ).color(r, g, b, a);
        
        buffer.vertex(minX, maxY, maxZ).color(r, g, b, a);
        buffer.vertex(minX, maxY, minZ).color(r, g, b, a);
        
        buffer.vertex(minX, minY, minZ).color(r, g, b, a);
        buffer.vertex(minX, maxY, minZ).color(r, g, b, a);
        
        buffer.vertex(maxX, minY, minZ).color(r, g, b, a);
        buffer.vertex(maxX, maxY, minZ).color(r, g, b, a);
        
        buffer.vertex(maxX, minY, maxZ).color(r, g, b, a);
        buffer.vertex(maxX, maxY, maxZ).color(r, g, b, a);
        
        buffer.vertex(minX, minY, maxZ).color(r, g, b, a);
        buffer.vertex(minX, maxY, maxZ).color(r, g, b, a);
    }

    private static Color getRainbowColor(int offset) {
        float hue = (System.currentTimeMillis() % 3000) / 3000f + offset / 100f;
        return Color.getHSBColor(hue, 0.8f, 0.9f);
    }
}
