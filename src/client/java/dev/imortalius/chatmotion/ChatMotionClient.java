package dev.imortalius.chatmotion;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import org.lwjgl.glfw.GLFW;

public final class ChatMotionClient implements ClientModInitializer {
    public static final String MOD_ID = "chatmotion";
    private static KeyMapping openSettings;

    @Override
    public void onInitializeClient() {
        openSettings = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.chatmotion.open_settings",
                InputConstants.Type.KEYSYM,
                GLFW.GLFW_KEY_RIGHT_SHIFT,
                KeyMapping.Category.MISC
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openSettings.consumeClick()) {
                if (client.player != null && client.gui.screen() == null) {
                    client.gui.setScreenAndShow(new ChatMotionSettingsScreen());
                }
            }
        });

        System.out.println("[ChatMotion] Client module initialized.");
    }
}
