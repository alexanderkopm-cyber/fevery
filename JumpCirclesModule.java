package com.fever.visual.module.render;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.NumberSetting;
import com.fever.visual.setting.BooleanSetting;

public class JumpCirclesModule extends Module {
    private final NumberSetting radius = addSetting(new NumberSetting("Radius", 1.0, 0.5, 3.0, 0.1));
    private final NumberSetting duration = addSetting(new NumberSetting("Duration", 1.0, 0.5, 3.0, 0.1));
    private final BooleanSetting expand = addSetting(new BooleanSetting("Expand", true));

    public JumpCirclesModule() {
        super("JumpCircles", "Shows circles on jump", Category.RENDER);
    }

    public double getRadius() { return radius.getValue(); }
    public double getDuration() { return duration.getValue(); }
    public boolean shouldExpand() { return expand.getValue(); }
}
