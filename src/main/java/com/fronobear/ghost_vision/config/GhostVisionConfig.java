package com.fronobear.ghost_vision.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class GhostVisionConfig {
    private static final File CONFIG_FILE = FabricLoader.getInstance().getConfigDir().resolve("ghost_vision.json").toFile();
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

    public static GhostVisionConfig INSTANCE = new GhostVisionConfig();

    public boolean enabled = true;
    public float opacity = 0.7f;
    public boolean showDistance = true;

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                INSTANCE = GSON.fromJson(reader, GhostVisionConfig.class);
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            save();
        }
    }

    public static void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(INSTANCE, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
