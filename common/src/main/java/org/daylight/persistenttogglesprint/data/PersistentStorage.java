package org.daylight.persistenttogglesprint.data;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Properties;

public final class PersistentStorage {
    private static final Path CONFIG_PATH = Paths.get("config", "persistent_toggle_sprint.properties");

    private static final String KEY_SPRINT_ACTIVE = "sprint_active";

    private PersistentStorage() {}

    public static boolean loadSprintActive(boolean defaultValue) {
        if (!Files.exists(CONFIG_PATH)) {
            return defaultValue;
        }

        Properties props = new Properties();
        try (InputStream in = Files.newInputStream(CONFIG_PATH)) {
            props.load(in);
            return Boolean.parseBoolean(props.getProperty(KEY_SPRINT_ACTIVE, String.valueOf(defaultValue)));
        } catch (IOException e) {
            e.printStackTrace();
            return defaultValue;
        }
    }

    public static void saveSprintActive(boolean active) {
        try {
            Path parent = CONFIG_PATH.getParent();
            if (parent != null) {
                Files.createDirectories(parent);
            }

            Properties props = new Properties();
            props.setProperty(KEY_SPRINT_ACTIVE, Boolean.toString(active));

            try (OutputStream out = Files.newOutputStream(CONFIG_PATH)) {
                props.store(out, "Persistent Toggle Sprint state");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
