package com.example.aerosmpbosses;

import com.example.aerosmpbosses.harrow.client.HarrowClient;
import com.example.aerosmpbosses.shared.client.BossBars;
import com.example.aerosmpbosses.shared.client.SlamShake;
import com.example.aerosmpbosses.snowman.client.SnowmanClient;
import com.example.aerosmpbosses.spiderqueen.client.SpiderQueenClient;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

/** Only loaded on the client, so client-only classes (screens, keybinds) are safe here. */
@Mod(value = AeroSmpBosses.MODID, dist = Dist.CLIENT)
public class AeroSmpBossesClient {
    /** What all the bosses share, then each one's own renderers and effects. */
    public AeroSmpBossesClient(IEventBus modEventBus) {
        NeoForge.EVENT_BUS.addListener(SlamShake::shake);
        NeoForge.EVENT_BUS.addListener(BossBars::render);
        HarrowClient.register(modEventBus);
        SpiderQueenClient.register(modEventBus);
        SnowmanClient.register(modEventBus);
    }
}
