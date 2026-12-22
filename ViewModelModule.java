package com.fever.visual.module.render;

import com.fever.visual.module.Category;
import com.fever.visual.module.Module;
import com.fever.visual.setting.NumberSetting;

public class ViewModelModule extends Module {
    private final NumberSetting posX = addSetting(new NumberSetting("X", 0.0, -2.0, 2.0, 0.1));
    private final NumberSetting posY = addSetting(new NumberSetting("Y", 0.0, -2.0, 2.0, 0.1));
    private final NumberSetting posZ = addSetting(new NumberSetting("Z", 0.0, -2.0, 2.0, 0.1));
    private final NumberSetting scaleX = addSetting(new NumberSetting("ScaleX", 1.0, 0.5, 2.0, 0.1));
    private final NumberSetting scaleY = addSetting(new NumberSetting("ScaleY", 1.0, 0.5, 2.0, 0.1));
    private final NumberSetting scaleZ = addSetting(new NumberSetting("ScaleZ", 1.0, 0.5, 2.0, 0.1));

    public ViewModelModule() {
        super("ViewModel", "Customizes item view model", Category.VISUAL);
    }

    public float getPosX() { return posX.getValue().floatValue(); }
    public float getPosY() { return posY.getValue().floatValue(); }
    public float getPosZ() { return posZ.getValue().floatValue(); }
    public float getScaleX() { return scaleX.getValue().floatValue(); }
    public float getScaleY() { scaleY.getValue().floatValue(); }
    public float getScaleZ() { return scaleZ.getValue().floatValue(); }
}
