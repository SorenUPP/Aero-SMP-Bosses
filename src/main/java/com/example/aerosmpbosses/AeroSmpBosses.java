package com.example.aerosmpbosses;

import com.example.aerosmpbosses.harrow.registry.HarrowRegistry;
import com.example.aerosmpbosses.shared.registry.ModRegistries;
import com.example.aerosmpbosses.snowman.registry.SnowmanRegistry;
import com.example.aerosmpbosses.spiderqueen.registry.SpiderQueenRegistry;
import com.mojang.logging.LogUtils;
import net.minecraft.world.item.CreativeModeTabs;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import org.slf4j.Logger;

@Mod(AeroSmpBosses.MODID)
public class AeroSmpBosses {
    /** Must match mod_id in gradle.properties. */
    public static final String MODID = "aerosmpbosses";
    public static final Logger LOGGER = LogUtils.getLogger();

    /** The shared registers, then each boss's own things. */
    public AeroSmpBosses(IEventBus modEventBus, ModContainer modContainer) {
        HarrowRegistry.init();
        SpiderQueenRegistry.init();
        SnowmanRegistry.init();
        ModRegistries.ENTITY_TYPES.register(modEventBus);
        ModRegistries.ITEMS.register(modEventBus);
        ModRegistries.PARTICLES.register(modEventBus);

        modEventBus.addListener(HarrowRegistry::attributes);
        modEventBus.addListener(SpiderQueenRegistry::attributes);
        modEventBus.addListener(SnowmanRegistry::attributes);
        modEventBus.addListener((BuildCreativeModeTabContentsEvent event) -> {
            if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
                HarrowRegistry.spawnEggs(event);
                SpiderQueenRegistry.spawnEggs(event);
                SnowmanRegistry.spawnEggs(event);
            }
        });
        LOGGER.info("{} loaded", MODID);
    }
}
