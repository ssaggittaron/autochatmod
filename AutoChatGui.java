package com.example.autochat;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.button.Button;
import net.minecraft.client.gui.widget.TextFieldWidget;
import net.minecraft.util.text.StringTextComponent;

public class AutoChatGui extends Screen {

    private TextFieldWidget messageField;
    private TextFieldWidget delayField;

    protected AutoChatGui() {
        super(new StringTextComponent("Auto Chat Settings"));
    }

    @Override
    protected void init() {
        this.minecraft.keyboardListener.enableRepeatEvents(true);
        this.messageField = new TextFieldWidget(this.font, this.width / 2 - 100, this.height / 4, 200, 20, new StringTextComponent("Message"));
        this.messageField.setMaxStringLength(100);
        this.children.add(this.messageField);

        this.delayField = new TextFieldWidget(this.font, this.width / 2 - 100, this.height / 4 + 30, 200, 20, new StringTextComponent("Delay in seconds"));
        this.delayField.setMaxStringLength(3);
        this.children.add(this.delayField);

        this.addButton(new Button(this.width / 2 - 100, this.height / 4 + 60, 200, 20, new StringTextComponent("Start/Stop"), (button) -> {
            String msg = this.messageField.getText();
            String delayStr = this.delayField.getText();
            try {
                int delay = Integer.parseInt(delayStr);
                AutoChatMod.autoChatTask.toggle(msg, delay);
                this.onClose();
            } catch (NumberFormatException e) {
                Minecraft.getInstance().player.sendChatMessage("Invalid delay format!");
            }
        }));
    }

    @Override
    public void onClose() {
        this.minecraft.displayGuiScreen(null);
    }

    public static void open() {
        Minecraft.getInstance().displayGuiScreen(new AutoChatGui());
    }
}