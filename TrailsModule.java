package com.fever.visual.module.render;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.BooleanSetting;
import com.fever.visual.setting.NumberSetting;
import com.fever.visual.render.RenderManager;
import net.minecraft.util.math.Vec3d;
import java.util.ArrayList;
import java.util.List;

public class TrailsModule extends Module {
    private final NumberSetting length = addSetting(new NumberSetting("Length", 20.0, 5.0, 50.0, 1.0));
    private final NumberSetting width = addSetting(new NumberSetting("Width", 0.1, 0.05, 0.5, 0.01));
    private final BooleanSetting rainbow = addSetting(new BooleanSetting("Rainbow", false));
    
    private List<Vec3d> trailPoints = new ArrayList<>();

    public TrailsModule() {
        super("Trails", "Shows movement trails", Category.RENDER);
    }

    @Override
    public void onTick() {
        if (mc.player != null) {
            trailPoints.add(mc.player.getPos());
            if (trailPoints.size() > length.getValue()) {
                trailPoints.remove(0);
            }
        }
    }

    @Override
    protected void onDisable() {
        trailPoints.clear();
    }

    public List<Vec3d> getTrailPoints() { return trailPoints; }
    public double getWidth() { return width.getValue(); }
    public boolean isRainbow() { return rainbow.getValue(); }
}
