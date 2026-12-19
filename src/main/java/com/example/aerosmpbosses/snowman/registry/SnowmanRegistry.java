package com.example.aerosmpbosses.snowman.registry;

import com.example.aerosmpbosses.shared.registry.ModRegistries;
import com.example.aerosmpbosses.snowman.entity.EvilSnowball;
import com.example.aerosmpbosses.snowman.entity.EvilSnowman;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.common.DeferredSpawnEggItem;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;

/** Everything the Evil Snowman adds to the game. */
public class SnowmanRegistry {
    public static final DeferredHolder<EntityType<?>, EntityType<EvilSnowman>> EVIL_SNOWMAN =
            ModRegistries.ENTITY_TYPES.register("evil_snowman", () -> EntityType.Builder.of(EvilSnowman::new, MobCategory.MONSTER)
                    .sized(1.2F, 2.85F)
                    .eyeHeight(2.4F)
                    .clientTrackingRange(10)
                    .build("evil_snowman"));

    public static final DeferredHolder<EntityType<?>, EntityType<EvilSnowball>> EVIL_SNOWBALL =
            ModRegistries.ENTITY_TYPES.register("evil_snowball", () -> EntityType.Builder.<EvilSnowball>of(EvilSnowball::new, MobCategory.MISC)
                    .sized(0.25F, 0.25F)
                    .clientTrackingRange(6)
                    .updateInterval(2)
                    .noSave()
                    .build("evil_snowball"));

    public static final DeferredItem<Item> EVIL_SNOWMAN_SPAWN_EGG = ModRegistries.ITEMS.register("evil_snowman_spawn_egg",
            () -> new DeferredSpawnEggItem(EVIL_SNOWMAN, 0xE8F0F0, 0xC85A10, new Item.Properties()));

    /** Loads this class, so that what it registers is known before the registers are filled. */
    public static void init() {
    }

    public static void attributes(EntityAttributeCreationEvent event) {
        event.put(EVIL_SNOWMAN.get(), EvilSnowman.createAttributes().build());
    }

    public static void spawnEggs(BuildCreativeModeTabContentsEvent event) {
        event.accept(EVIL_SNOWMAN_SPAWN_EGG.get());
    }
}
