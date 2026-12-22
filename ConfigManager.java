package com.fever.visual.config;

import com.fever.visual.FeverVisualClient;
import com.fever.visual.module.Module;
import com.fever.visual.setting.Setting;
import com.fever.visual.setting.BooleanSetting;
import com.fever.visual.setting.NumberSetting;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.fabricmc.loader.api.FabricLoader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class ConfigManager {
    private final File configDir;
    private final File configFile;
    private final Gson gson;

    public ConfigManager() {
        this.configDir = new File(FabricLoader.getInstance().getConfigDir().toFile(), "fever-visual");
        this.configFile = new File(configDir, "config.json");
        this.gson = new GsonBuilder().setPrettyPrinting().create();
        
        if (!configDir.exists()) {
            configDir.mkdirs();
        }
    }

    public void loadConfig() {
        if (!configFile.exists()) {
            saveConfig();
            return;
        }

        try (FileReader reader = new FileReader(configFile)) {
            JsonObject json = JsonParser.parseReader(reader).getAsJsonObject();
            
            for (Module module : FeverVisualClient.moduleManager.getModules()) {
                if (json.has(module.getName())) {
                    JsonObject moduleJson = json.getAsJsonObject(module.getName());
                    
                    if (moduleJson.has("enabled")) {
                        boolean enabled = moduleJson.get("enabled").getAsBoolean();
                        if (enabled) {
                            module.enable();
                        }
                    }
                    
                    for (Setting<?> setting : module.getSettings()) {
                        if (moduleJson.has(setting.getName())) {
                            if (setting instanceof BooleanSetting boolSetting) {
                                boolSetting.setValue(moduleJson.get(setting.getName()).getAsBoolean());
                            } else if (setting instanceof NumberSetting numberSetting) {
                                numberSetting.setValue(moduleJson.get(setting.getName()).getAsDouble());
                            }
                        }
                    }
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void saveConfig() {
        JsonObject json = new JsonObject();
        
        for (Module module : FeverVisualClient.moduleManager.getModules()) {
            JsonObject moduleJson = new JsonObject();
            moduleJson.addProperty("enabled", module.isEnabled());
            
            for (Setting<?> setting : module.getSettings()) {
                if (setting instanceof BooleanSetting boolSetting) {
                    moduleJson.addProperty(setting.getName(), boolSetting.getValue());
                } else if (setting instanceof NumberSetting numberSetting) {
                    moduleJson.addProperty(setting.getName(), numberSetting.getValue());
                }
            }
            
            json.add(module.getName(), moduleJson);
        }

        try (FileWriter writer = new FileWriter(configFile)) {
            gson.toJson(json, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
