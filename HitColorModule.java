package com.fever.visual.module.render;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.NumberSetting;

public class HitColorModule extends Module {
    private final NumberSetting red = addSetting(new NumberSetting("Red", 0.8, 0.0, 1.0, 0.05));
    private final NumberSetting green = addSetting(new NumberSetting("Green", 0.2, 0.0, 1.0, 0.05));
    private final NumberSetting blue = addSetting(new NumberSetting("Blue", 0.9, 0.0, 1.0, 0.05));
    private final NumberSetting alpha = addSetting(new NumberSetting("Alpha", 0.5, 0.0, 1.0, 0.05));

    public HitColorModule() {
        super("HitColor", "Customizes hit color", Category.RENDER);
    }

    public float getRed() { return red.getValue().floatValue(); }
    public float getGreen() { return green.getValue().floatValue(); }
    public float getBlue() { return blue.getValue().floatValue(); }
    public float getAlpha() { return alpha.getValue().floatValue(); }
}
