package dev.imortalius.chatmotion;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ChatMotionSettingsScreen extends Screen {
    public ChatMotionSettingsScreen() {
        super(Component.literal("ChatMotion"));
    }

    @Override
    protected void init() {
        int panelWidth = 300;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - 224) / 2;
        int buttonWidth = panelWidth - 48;

        addRenderableWidget(Button.builder(toggleLabel("Chat opening animation", ChatMotionConfig.chatAnimation), button -> {
            ChatMotionConfig.chatAnimation = !ChatMotionConfig.chatAnimation;
            ChatMotionConfig.save();
            button.setMessage(toggleLabel("Chat opening animation", ChatMotionConfig.chatAnimation));
        }).bounds(left + 24, top + 76, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(toggleLabel("New message animation", ChatMotionConfig.messageAnimation), button -> {
            ChatMotionConfig.messageAnimation = !ChatMotionConfig.messageAnimation;
            ChatMotionConfig.save();
            button.setMessage(toggleLabel("New message animation", ChatMotionConfig.messageAnimation));
        }).bounds(left + 24, top + 104, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(toggleLabel("Glass appearance", ChatMotionConfig.glassStyle), button -> {
            ChatMotionConfig.glassStyle = !ChatMotionConfig.glassStyle;
            ChatMotionConfig.save();
            button.setMessage(toggleLabel("Glass appearance", ChatMotionConfig.glassStyle));
        }).bounds(left + 24, top + 132, buttonWidth, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
                .bounds(left + 24, top + 174, buttonWidth, 20).build());
    }

    private static Component toggleLabel(String name, boolean enabled) {
        return Component.literal(name + "   " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        int panelWidth = 300;
        int panelHeight = 224;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        graphics.fill(0, 0, this.width, this.height, 0x88060A14);

        if (ChatMotionConfig.glassStyle) {
            graphics.fill(left - 2, top - 2, left + panelWidth + 2, top + panelHeight + 2, 0x557EA7FF);
            graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xD91B263B);
            graphics.fill(left + 1, top + 1, left + panelWidth - 1, top + 2, 0x99D7E7FF);
            graphics.fill(left + 14, top + 58, left + panelWidth - 14, top + 59, 0x447EA7FF);
        } else {
            graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xF0101010);
            graphics.fill(left, top, left + panelWidth, top + 2, 0xFF83AFFF);
        }

        graphics.centeredText(this.font, this.title, this.width / 2, top + 22, 0xFFFFFFFF);
        graphics.centeredText(this.font, Component.literal("CHAT INTERFACE"), this.width / 2, top + 40, 0xFF9EB8E8);
        graphics.centeredText(this.font, Component.literal("Personalize motion and appearance"), this.width / 2, top + 207, 0xFFB7C7E5);

        super.extractRenderState(graphics, mouseX, mouseY, partialTick);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
