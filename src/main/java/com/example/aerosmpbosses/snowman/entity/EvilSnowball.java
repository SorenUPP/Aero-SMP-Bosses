package com.example.aerosmpbosses.snowman.entity;

import com.example.aerosmpbosses.snowman.registry.SnowmanRegistry;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;

/** A snowball that steers after its prey until it hits. Only a shield or a block stops it. */
public class EvilSnowball extends ThrowableItemProjectile {
    /** Half as much again as the 3 a snowball does to a blaze, the only thing an ordinary one hurts. */
    private static final float DAMAGE = 4.5F;
    private static final double SPEED = 1.5;
    private static final int LIFETIME = 100;
    /** Synced so that the client steers it the same way. */
    private static final EntityDataAccessor<Integer> DATA_TARGET =
            SynchedEntityData.defineId(EvilSnowball.class, EntityDataSerializers.INT);

    public EvilSnowball(EntityType<? extends EvilSnowball> type, Level level) {
        super(type, level);
    }

    EvilSnowball(LivingEntity owner, LivingEntity target) {
        super(SnowmanRegistry.EVIL_SNOWBALL.get(), owner, owner.level());
        this.entityData.set(DATA_TARGET, target.getId());
        this.steer();
    }

    @Override
    protected void defineSynchedData(SynchedEntityData.Builder builder) {
        super.defineSynchedData(builder);
        builder.define(DATA_TARGET, 0);
    }

    @Override
    protected Item getDefaultItem() {
        return Items.SNOWBALL;
    }

    @Override
    protected double getDefaultGravity() {
        return 0.0;
    }

    private Entity prey() {
        return this.level().getEntity(this.entityData.get(DATA_TARGET));
    }

    private void steer() {
        Entity prey = this.prey();
        if (prey != null && prey.isAlive()) {
            Vec3 way = prey.getBoundingBox().getCenter().subtract(this.position());
            this.setDeltaMovement(way.normalize().scale(SPEED));
        }
    }

    @Override
    public void tick() {
        this.steer();
        super.tick();
        if (!this.level().isClientSide && this.tickCount > LIFETIME) {
            this.discard();
        }
    }

    /** Nothing that gets in the way takes the hit. */
    @Override
    protected boolean canHitEntity(Entity target) {
        return super.canHitEntity(target) && target.getId() == this.entityData.get(DATA_TARGET);
    }

    @Override
    protected void onHitEntity(EntityHitResult result) {
        super.onHitEntity(result);
        LivingEntity owner = this.getOwner() instanceof LivingEntity living ? living : null;
        result.getEntity().hurt(this.damageSources().mobProjectile(this, owner), DAMAGE);
    }

    @Override
    protected void onHit(HitResult result) {
        super.onHit(result);
        if (this.level() instanceof ServerLevel level) {
            level.sendParticles(ParticleTypes.ITEM_SNOWBALL, this.getX(), this.getY(), this.getZ(), 8,
                    0.1, 0.1, 0.1, 0.02);
            this.discard();
        }
    }
}
