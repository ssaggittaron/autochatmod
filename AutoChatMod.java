package com.example.autochat;

import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraft.client.settings.KeyBinding;
import org.lwjgl.glfw.GLFW;

@Mod("autochat")
public class AutoChatMod {
    public static KeyBinding openGuiKey;
    public static AutoChatTask autoChatTask = new AutoChatTask();

    public AutoChatMod() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(this::setup);
        MinecraftForge.EVENT_BUS.register(this);
    }

    private void setup(final FMLClientSetupEvent event) {
        openGuiKey = new KeyBinding("key.autochat.open_gui", GLFW.GLFW_KEY_J, "key.categories.misc");
        ClientRegistry.registerKeyBinding(openGuiKey);
    }

    @SubscribeEvent
    public void onClientTick(TickEvent.ClientTickEvent event) {
        if (openGuiKey.isPressed()) {
            AutoChatGui.open();
        }
        autoChatTask.onTick();
    }
}