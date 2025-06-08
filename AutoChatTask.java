package com.example.autochat;

import net.minecraft.client.Minecraft;

public class AutoChatTask {
    private boolean running = false;
    private String message = "";
    private int delayTicks = 0;
    private int tickCounter = 0;

    public void toggle(String message, int delaySeconds) {
        if (running) {
            running = false;
            Minecraft.getInstance().player.sendChatMessage("AutoChat disabled.");
        } else {
            this.message = message;
            this.delayTicks = delaySeconds * 20;
            this.tickCounter = 0;
            running = true;
            Minecraft.getInstance().player.sendChatMessage("AutoChat enabled: " + message + " every " + delaySeconds + "s.");
        }
    }

    public void onTick() {
        if (!running) return;
        tickCounter++;
        if (tickCounter >= delayTicks) {
            tickCounter = 0;
            Minecraft.getInstance().player.sendChatMessage(message);
        }
    }
}