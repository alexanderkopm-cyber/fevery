package com.fever.visual;

import com.fever.visual.config.ConfigManager;
import com.fever.visual.gui.ClickGUI;
import com.fever.visual.module.ModuleManager;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class FeverVisualClient implements ClientModInitializer {
    public static final String MOD_ID = "fever-visual";
    public static ModuleManager moduleManager;
    public static ConfigManager configManager;
    public static ClickGUI clickGUI;
    
    private static KeyBinding guiKey;
    private static KeyBinding quickSwapKey;

    @Override
    public void onInitializeClient() {
        moduleManager = new ModuleManager();
        moduleManager.initialize();
        
        configManager = new ConfigManager();
        configManager.loadConfig();
        
        clickGUI = new ClickGUI();
        
        guiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "Open Fever GUI",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "Fever Visual"
        ));
        
        quickSwapKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "Quick Swap",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_R,
            "Fever Visual"
        ));
        
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (guiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(clickGUI);
                }
            }
            
            if (quickSwapKey.isPressed()) {
                moduleManager.getModule("QuickSwap").ifPresent(module -> {
                    if (module.isEnabled()) {
                        module.onTick();
                    }
                });
            }
        });
    }
}
