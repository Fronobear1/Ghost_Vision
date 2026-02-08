package com.fronobear.ghost_vision.client;

import com.fronobear.ghost_vision.config.GhostVisionConfig;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

public class GhostVisionClient implements ClientModInitializer {
    private static KeyBinding toggleKey;

    @Override
    public void onInitializeClient() {
        GhostVisionConfig.load();

        toggleKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
                "key.ghost_vision.toggle",
                GLFW.GLFW_KEY_G,
                new KeyBinding.Category(Identifier.of("ghost_vision", "ghost_vision"))
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                GhostVisionConfig.INSTANCE.enabled = !GhostVisionConfig.INSTANCE.enabled;
                GhostVisionConfig.save();
                
                if (client.player != null) {
                    client.player.sendMessage(Text.translatable("message.ghost_vision.toggle", 
                        GhostVisionConfig.INSTANCE.enabled ? "Enabled" : "Disabled"), true);
                }
            }
        });
    }
}
