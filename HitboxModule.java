package com.fever.visual.module.render;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.NumberSetting;
import com.fever.visual.setting.BooleanSetting;

public class HitboxModule extends Module {
    private final NumberSetting size = addSetting(new NumberSetting("Size", 0.1, 0.0, 1.0, 0.05));
    private final BooleanSetting outline = addSetting(new BooleanSetting("Outline", true));

    public HitboxModule() {
        super("Hitbox", "Enhances hitbox visibility", Category.RENDER);
    }

    public double getSize() { return size.getValue(); }
    public boolean hasOutline() { return outline.getValue(); }
}
