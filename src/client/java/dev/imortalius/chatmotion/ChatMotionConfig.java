package dev.imortalius.chatmotion;

import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Properties;

public final class ChatMotionConfig {
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("chatmotion.properties");

    public static boolean chatAnimation = true;
    public static boolean messageAnimation = true;
    public static boolean glassStyle = true;

    private ChatMotionConfig() {
    }

    public static void load() {
        if (!Files.isRegularFile(FILE)) {
            save();
            return;
        }

        Properties properties = new Properties();
        try (InputStream input = Files.newInputStream(FILE)) {
            properties.load(input);
            chatAnimation = Boolean.parseBoolean(properties.getProperty("chatAnimation", "true"));
            messageAnimation = Boolean.parseBoolean(properties.getProperty("messageAnimation", "true"));
            glassStyle = Boolean.parseBoolean(properties.getProperty("glassStyle", "true"));
        } catch (IOException exception) {
            System.err.println("[ChatMotion] Could not load config: " + exception.getMessage());
        }
    }

    public static void save() {
        Properties properties = new Properties();
        properties.setProperty("chatAnimation", Boolean.toString(chatAnimation));
        properties.setProperty("messageAnimation", Boolean.toString(messageAnimation));
        properties.setProperty("glassStyle", Boolean.toString(glassStyle));

        try {
            Files.createDirectories(FILE.getParent());
            try (OutputStream output = Files.newOutputStream(FILE)) {
                properties.store(output, "ChatMotion client settings");
            }
        } catch (IOException exception) {
            System.err.println("[ChatMotion] Could not save config: " + exception.getMessage());
        }
    }
}
