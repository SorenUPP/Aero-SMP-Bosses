package com.example.aerosmpbosses.harrow.client;

import com.example.aerosmpbosses.harrow.registry.HarrowRegistry;
import net.minecraft.client.particle.FlameParticle;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterParticleProvidersEvent;

/** Client side setup for Harrow's fight. */
public class HarrowClient {
    public static void register(IEventBus modEventBus) {
        modEventBus.addListener((RegisterParticleProvidersEvent event) ->
                event.registerSpriteSet(HarrowRegistry.CINDERBLIGHT_PARTICLE.get(), FlameParticle.Provider::new));
        modEventBus.addListener((EntityRenderersEvent.RegisterRenderers event) -> {
            event.registerEntityRenderer(HarrowRegistry.CHAINED_GOLEM.get(), ChainedGolemRenderer::new);
        });
    }
}
