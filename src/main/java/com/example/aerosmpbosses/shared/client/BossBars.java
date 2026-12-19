package com.example.aerosmpbosses.shared.client;

import com.example.aerosmpbosses.harrow.client.HarrowBar;
import com.example.aerosmpbosses.harrow.entity.ChainedGolem;
import com.example.aerosmpbosses.snowman.client.SnowmanBar;
import com.example.aerosmpbosses.snowman.entity.EvilSnowman;
import com.example.aerosmpbosses.spiderqueen.client.SpiderQueenBar;
import com.example.aerosmpbosses.spiderqueen.entity.SpiderQueen;
import net.neoforged.neoforge.client.event.CustomizeGuiOverlayEvent;

/** Replaces the vanilla boss bar of each of the mod's bosses that has its own. */
public class BossBars {
    public static void render(CustomizeGuiOverlayEvent.BossEventProgress event) {
        String marker = event.getBossEvent().getName().getStyle().getInsertion();
        if (ChainedGolem.BAR.equals(marker) || ChainedGolem.CORRUPT_BAR.equals(marker)) {
            HarrowBar.render(event, ChainedGolem.CORRUPT_BAR.equals(marker));
        } else if (SpiderQueen.BAR.equals(marker)) {
            SpiderQueenBar.render(event);
        } else if (EvilSnowman.BAR.equals(marker)) {
            SnowmanBar.render(event);
        }
    }
}
