package com.kali.client.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;
import java.io.IOException;
import java.nio.file.*;

public final class KaliConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("kali-client.json");
    public boolean watermarkEnabled = true;
    public boolean coordinatesEnabled = true;
    public boolean fpsEnabled = true;
    public boolean pingEnabled = true;
    public boolean keystrokesEnabled = true;
    public boolean notificationsEnabled = true;
    public int accentColor = 0xFFD7193F;
    public String watermarkText = "KALI CLIENT";
    public static KaliConfig load() {
        try {
            if (Files.exists(FILE)) return GSON.fromJson(Files.readString(FILE), KaliConfig.class);
        } catch (Exception ignored) { /* Invalid config falls back to defaults. */ }
        KaliConfig config = new KaliConfig();
        config.save();
        return config;
    }
    public void save() {
        try {
            Files.createDirectories(FILE.getParent());
            Path tmp = FILE.resolveSibling(FILE.getFileName() + ".tmp");
            Files.writeString(tmp, GSON.toJson(this));
            try { Files.move(tmp, FILE, StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE); }
            catch (IOException ex) { Files.move(tmp, FILE, StandardCopyOption.REPLACE_EXISTING); }
        } catch (IOException ignored) { }
    }
}
