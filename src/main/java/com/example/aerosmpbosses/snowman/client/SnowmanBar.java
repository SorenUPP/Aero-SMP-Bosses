package com.example.aerosmpbosses.snowman.client;

import com.example.aerosmpbosses.shared.client.BarParts;
import net.minecraft.Util;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.LerpingBossEvent;
import net.minecraft.util.Mth;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;

/** The Evil Snowman's bar: snow, ice and his pumpkin. */
public class SnowmanBar {
    private static final BarParts.Theme FROST = BarParts.Theme.of("snowman", "frost", 0xE8F6FF, 0xFFFFFF, 0xFFFFFFFF, 120, false);

    public static void render(CustomizeGuiOverlayEvent.BossEventProgress event) {
        LerpingBossEvent boss = event.getBossEvent();
        event.setCanceled(true);
        event.setIncrement(BarParts.ROW_HEIGHT);

        GuiGraphics graphics = event.getGuiGraphics();
        long now = Util.getMillis();
        float health = Mth.clamp(boss.getProgress(), 0.0F, 1.0F);
        float trail = BarParts.updateTrail(boss.getId(), health, now);
        int barX = graphics.guiWidth() / 2 - BarParts.BAR_WIDTH / 2;
        int barY = event.getY() + 4;
        BarParts.drawBar(graphics, FROST, boss.getName(), barX, barY, health, trail, health <= BarParts.LOW_HEALTH, now);

        Font font = Minecraft.getInstance().font;
        graphics.drawString(font, boss.getName(), graphics.guiWidth() / 2 - font.width(boss.getName()) / 2, barY - 12,
                FROST.textColour());
    }
}
