package com.fever.visual.module.render;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.NumberSetting;
import com.fever.visual.setting.BooleanSetting;

public class HitParticlesModule extends Module {
    private final NumberSetting amount = addSetting(new NumberSetting("Amount", 10.0, 1.0, 50.0, 1.0));
    private final NumberSetting speed = addSetting(new NumberSetting("Speed", 1.0, 0.1, 3.0, 0.1));
    private final BooleanSetting rainbow = addSetting(new BooleanSetting("Rainbow", false));

    public HitParticlesModule() {
        super("HitParticles", "Enhances hit particles", Category.RENDER);
    }

    public int getAmount() { return amount.getValue().intValue(); }
    public double getSpeed() { return speed.getValue(); }
    public boolean isRainbow() { return rainbow.getValue(); }
}
