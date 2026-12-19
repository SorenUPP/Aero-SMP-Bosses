package com.example.aerosmpbosses.snowman.client;

import com.example.aerosmpbosses.snowman.registry.SnowmanRegistry;
import net.minecraft.client.renderer.entity.ThrownItemRenderer;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;

/** Client side setup for the Evil Snowman's fight. */
public class SnowmanClient {
    public static void register(IEventBus modEventBus) {
        modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> {
            event.registerEntityRenderer(SnowmanRegistry.EVIL_SNOWMAN.get(), EvilSnowmanRenderer::new);
            event.registerEntityRenderer(SnowmanRegistry.EVIL_SNOWBALL.get(), ThrownItemRenderer::new);
        });
    }
}
