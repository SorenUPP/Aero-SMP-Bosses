package com.example.aerosmpbosses.shared.registry;

import com.example.aerosmpbosses.AeroSmpBosses;
import net.minecraft.core.particles.ParticleType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.neoforged.neoforge.registries.DeferredRegister;

/** The registers every boss files its things in. */
public class ModRegistries {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES =
            DeferredRegister.create(Registries.ENTITY_TYPE, AeroSmpBosses.MODID);
    public static final DeferredRegister<ParticleType<?>> PARTICLES =
            DeferredRegister.create(Registries.PARTICLE_TYPE, AeroSmpBosses.MODID);
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(AeroSmpBosses.MODID);
}
