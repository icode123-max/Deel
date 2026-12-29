package com.kali.client.hud;

import com.kali.client.KaliClient;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.MathHelper;

public final class KaliHud {
    private KaliHud() {}
    public static void render(DrawContext ctx) {
        MinecraftClient mc = MinecraftClient.getInstance();
        if (mc.player == null || mc.options.hudHidden) return;
        int y = 8;
        if (KaliClient.CONFIG.watermarkEnabled) {
            String label = KaliClient.CONFIG.watermarkText + " | " + KaliClient.VERSION;
            ctx.fill(7, y - 2, 7 + mc.textRenderer.getWidth(label) + 12, y + 12, 0xC908090D);
            ctx.fill(7, y - 2, 9, y + 12, KaliClient.CONFIG.accentColor);
            ctx.drawTextWithShadow(mc.textRenderer, label, 13, y, 0xFFFFFFFF);
            y += 17;
        }
        if (KaliClient.CONFIG.fpsEnabled) {
            ctx.drawTextWithShadow(mc.textRenderer, "FPS: " + mc.getCurrentFps(), 8, y, 0xFFE8E8E8);
            y += 11;
        }
        if (KaliClient.CONFIG.coordinatesEnabled) {
            BlockPos p = mc.player.getBlockPos();
            String coords = "XYZ: " + p.getX() + " " + p.getY() + " " + p.getZ();
            ctx.drawTextWithShadow(mc.textRenderer, coords, 8, y, 0xFFE8E8E8);
        }
    }
}
