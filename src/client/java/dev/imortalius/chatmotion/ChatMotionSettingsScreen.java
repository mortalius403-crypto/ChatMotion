package dev.imortalius.chatmotion;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class ChatMotionSettingsScreen extends Screen {
    private boolean chatAnimation = true;
    private boolean messageAnimation = true;
    private boolean glassStyle = true;

    public ChatMotionSettingsScreen() {
        super(Component.literal("ChatMotion"));
    }

    @Override
    protected void init() {
        int panelWidth = 250;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - 190) / 2;

        addRenderableWidget(Button.builder(toggleLabel("Chat animation", chatAnimation), button -> {
            chatAnimation = !chatAnimation;
            button.setMessage(toggleLabel("Chat animation", chatAnimation));
        }).bounds(left + 24, top + 64, panelWidth - 48, 20).build());

        addRenderableWidget(Button.builder(toggleLabel("Message animation", messageAnimation), button -> {
            messageAnimation = !messageAnimation;
            button.setMessage(toggleLabel("Message animation", messageAnimation));
        }).bounds(left + 24, top + 91, panelWidth - 48, 20).build());

        addRenderableWidget(Button.builder(toggleLabel("Glass appearance", glassStyle), button -> {
            glassStyle = !glassStyle;
            button.setMessage(toggleLabel("Glass appearance", glassStyle));
        }).bounds(left + 24, top + 118, panelWidth - 48, 20).build());

        addRenderableWidget(Button.builder(Component.literal("Done"), button -> onClose())
                .bounds(left + 24, top + 151, panelWidth - 48, 20).build());
    }

    private static Component toggleLabel(String name, boolean enabled) {
        return Component.literal(name + "  •  " + (enabled ? "ON" : "OFF"));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractRenderState(graphics, mouseX, mouseY, partialTick);

        int panelWidth = 250;
        int panelHeight = 190;
        int left = (this.width - panelWidth) / 2;
        int top = (this.height - panelHeight) / 2;

        graphics.fill(0, 0, this.width, this.height, 0x66070B16);
        graphics.fill(left - 1, top - 1, left + panelWidth + 1, top + panelHeight + 1, 0x667EA7FF);
        graphics.fill(left, top, left + panelWidth, top + panelHeight, 0xE8111828);
        graphics.fill(left + 12, top + 12, left + panelWidth - 12, top + 13, 0xFF83AFFF);

        graphics.centeredText(this.font, this.title, this.width / 2, top + 25, 0xFFFFFFFF);
        graphics.centeredText(this.font, Component.literal("Smooth chat. Clear control."), this.width / 2, top + 43, 0xFFB7C7E5);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}
