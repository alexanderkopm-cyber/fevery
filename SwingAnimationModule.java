package com.fever.visual.module.render;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.NumberSetting;

public class SwingAnimationModule extends Module {
    private final NumberSetting speed = addSetting(new NumberSetting("Speed", 1.0, 0.5, 3.0, 0.1));

    public SwingAnimationModule() {
        super("SwingAnimation", "Customizes swing animation", Category.VISUAL);
    }

    public double getSpeed() { return speed.getValue(); }
}
