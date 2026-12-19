package com.example.aerosmpbosses.spiderqueen.client;

import com.example.aerosmpbosses.shared.client.BarParts;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;

/**
 * The Spider Queen's bar. Web is spun over the health she has lost, and one of her young hangs on a thread where the
 * health ends, dropping when she is hit.
 */
public class SpiderQueenBar {
    private static final BarParts.Theme WEB = BarParts.Theme.of("spiderqueen", "web", 0xECE8E0, 0xECE8E0, 0xFFE8E4DC, 90, false);
    private static final ResourceLocation HANGER = BarParts.Theme.texture("spiderqueen", "hanger");
    private static final int HANGER_WIDTH = 9;
    private static final int HANGER_HEIGHT = 7;

    /** Room under the bar for the hanging spider. */
    private static final int ROW_HEIGHT = BarParts.ROW_HEIGHT + 8;

    /** How long the bar shakes, and how long the spider takes to climb back, after a hit. */
    private static final int SHAKE_MILLIS = 180;
    private static final int DROP_MILLIS = 900;
    private static final int THREAD = 3;
    private static final int DROP = 7;

    /** How far apart the strands of the web are. */
    private static final int MESH = 6;

    public static void render(CustomizeGuiOverlayEvent.BossEventProgress event) {
        LerpingBossEvent boss = event.getBossEvent();
        event.setCanceled(true);
        event.setIncrement(ROW_HEIGHT);

        GuiGraphics graphics = event.getGuiGraphics();
        long now = Util.getMillis();
        float health = Mth.clamp(boss.getProgress(), 0.0F, 1.0F);
        float trail = BarParts.updateTrail(boss.getId(), health, now);
        boolean low = health <= BarParts.LOW_HEALTH;
        long sinceHit = now - BarParts.TRAILS.get(boss.getId()).hitTime;

        int shake = sinceHit < SHAKE_MILLIS ? Math.round(Mth.sin(sinceHit * 0.09F) * 2.0F) : 0;
        int barX = graphics.guiWidth() / 2 - BarParts.BAR_WIDTH / 2 + shake;
        int barY = event.getY() + 4;
        BarParts.drawBar(graphics, WEB, boss.getName(), barX, barY, health, trail, low, now);
        drawWeb(graphics, barX, barY, Mth.ceil(health * BarParts.BAR_WIDTH));
        // Kept clear of the queens at the ends
        int edge = barX + Mth.clamp(Math.round(health * BarParts.BAR_WIDTH), HANGER_WIDTH / 2,
                BarParts.BAR_WIDTH - HANGER_WIDTH / 2 - 1);
        drawHanger(graphics, edge, barY, sinceHit, now);
        drawName(graphics, boss, barY);
    }

    /** Crossed strands over everything from the end of the health to the end of the bar. */
    private static void drawWeb(GuiGraphics graphics, int barX, int barY, int filled) {
        for (int x = filled; x < BarParts.BAR_WIDTH; x++) {
            for (int y = 0; y < BarParts.BAR_HEIGHT; y++) {
                if ((x + y) % MESH == 0 || Math.floorMod(x - y, MESH) == 0) {
                    graphics.fill(barX + x, barY + y, barX + x + 1, barY + y + 1, 0x90E8E8E0);
                }
            }
        }
    }

    private static void drawHanger(GuiGraphics graphics, int edge, int barY, long sinceHit, long now) {
        float drop = sinceHit < DROP_MILLIS ? Mth.sin(Mth.PI * Mth.sqrt(sinceHit / (float) DROP_MILLIS)) * DROP : 0.0F;
        int length = THREAD + Math.round(drop + Mth.sin(now / 400.0F));
        int top = barY + BarParts.BAR_HEIGHT;
        graphics.fill(edge, top, edge + 1, top + length, 0xC0E8E8E0);
        graphics.blit(HANGER, edge - HANGER_WIDTH / 2, top + length, 0.0F, 0.0F,
                HANGER_WIDTH, HANGER_HEIGHT, HANGER_WIDTH, HANGER_HEIGHT);
    }

    private static void drawName(GuiGraphics graphics, LerpingBossEvent boss, int barY) {
        Font font = Minecraft.getInstance().font;
        String name = boss.getName().getString();
        int x = graphics.guiWidth() / 2 - font.width(name) / 2;
        graphics.drawString(font, name, x + 1, barY - 11, 0xE0300818, false);
        graphics.drawString(font, name, x, barY - 12, WEB.textColour(), false);
    }
}
