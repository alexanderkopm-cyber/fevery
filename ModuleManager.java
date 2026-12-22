package com.fever.visual.module;

import com.fever.visual.module.render.*;
import com.fever.visual.module.hud.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ModuleManager {
    private List<Module> modules = new ArrayList<>();

    public void initialize() {
        modules.add(new TrailsModule());
        modules.add(new HitboxModule());
        modules.add(new HitColorModule());
        modules.add(new JumpCirclesModule());
        modules.add(new HitParticlesModule());
        modules.add(new ViewModelModule());
        modules.add(new SwingAnimationModule());
        modules.add(new SwapAnimationModule());
        modules.add(new NoHurtCamModule());
        modules.add(new NoFireOverlayModule());
        modules.add(new WatermarkHUD());
        modules.add(new TargetHUD());
        modules.add(new ArmorHUD());
        modules.add(new KeystrokesHUD());
        modules.add(new QuickSwapModule());
    }

    public List<Module> getModules() {
        return modules;
    }

    public Optional<Module> getModule(String name) {
        return modules.stream()
            .filter(m -> m.getName().equalsIgnoreCase(name))
            .findFirst();
    }

    public List<Module> getModulesByCategory(Category category) {
        List<Module> filtered = new ArrayList<>();
        for (Module module : modules) {
            if (module.getCategory() == category) {
                filtered.add(module);
            }
        }
        return filtered;
    }
}
