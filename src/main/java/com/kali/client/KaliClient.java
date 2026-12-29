package com.kali.client;

import com.kali.client.config.KaliConfig;
import com.kali.client.hud.KaliHud;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;

public final class KaliClient implements ClientModInitializer {
    public static final String NAME = "KALI CLIENT";
    public static final String VERSION = "1.0.0";
    public static KaliConfig CONFIG;

    @Override public void onInitializeClient() {
        CONFIG = KaliConfig.load();
        HudRenderCallback.EVENT.register((drawContext, tickCounter) -> KaliHud.render(drawContext));
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null && CONFIG.watermarkEnabled) {
                // Keep the module event-driven; no entity-wide polling.
            }
        });
        ClientLifecycleEvents.CLIENT_STOPPING.register(client -> CONFIG.save());
        if (MinecraftClient.getInstance().player != null) {
            MinecraftClient.getInstance().player.sendMessage(Text.literal("§cKALI CLIENT §7loaded"), false);
        }
    }
}
