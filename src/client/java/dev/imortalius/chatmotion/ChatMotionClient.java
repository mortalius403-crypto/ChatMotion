package dev.imortalius.chatmotion;

import net.fabricmc.api.ClientModInitializer;

public final class ChatMotionClient implements ClientModInitializer {
    public static final String MOD_ID = "chatmotion";

    @Override
    public void onInitializeClient() {
        System.out.println("[ChatMotion] Client module initialized.");
    }
}
