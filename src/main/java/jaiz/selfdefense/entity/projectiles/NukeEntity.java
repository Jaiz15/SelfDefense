package jaiz.selfdefense.entity.projectiles;

import jaiz.selfdefense.SelfDefense;
import jaiz.selfdefense.entity.ModEntities;
import jaiz.selfdefense.item.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.particle.ParticleType;
import net.minecraft.particle.ParticleTypes;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.world.World;

import java.util.List;

public class NukeEntity extends ThrownItemEntity {

    public NukeEntity(EntityType<? extends NukeEntity> entityType, World world) {
        super(entityType, world);
    }

    public NukeEntity(World world, LivingEntity owner) {
        super(ModEntities.NUKE, owner, world);
    }

    public NukeEntity(World world, double x, double y, double z) {
        super(ModEntities.NUKE, x, y, z, world);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.NUKE;
    }

    private ParticleEffect getParticleParameters() {
        return ParticleTypes.SOUL;
    }


    protected float getGravity() {
        return 0.05F;
    }

    @Override
    public void handleStatus(byte status) {
        if (status == EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES) {
            ParticleEffect particleEffect = this.getParticleParameters();
            this.getWorld().addParticle(particleEffect, this.getX(), this.getY(), this.getZ(), 0.0, 0.0, 0.0);
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.getWorld().addParticle(ParticleTypes.CAMPFIRE_SIGNAL_SMOKE,
                this.getX() + this.random.nextBetween(-10, 10) * 0.02,
                this.getY() + (this.random.nextBetween(-10, 10) * 0.02) + 4,
                this.getZ() + this.random.nextBetween(-10, 10) * 0.02,
                0.0, 0.0, 0.0);
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient) {
            Box box = (new Box(this.getBlockPos()).expand(150).stretch(0.0, 0.0, 0.0));
            List<LivingEntity> list = this.getWorld().getNonSpectatingEntities(LivingEntity.class, box);
            for (LivingEntity livingEntity  : list) {
                livingEntity.addStatusEffect(new StatusEffectInstance(StatusEffects.DARKNESS,
                        80, 0, false, false));
            }

            //yeah, I know this explosion code is fucked, I was too lazy to write something to properly remove blocks ok.
            this.getWorld().createExplosion(this, this.getX(), this.getY(), this.getZ(), 100, false, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX() + 25, this.getY(), this.getZ(), 50, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX() - 25, this.getY(), this.getZ(), 50, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX(), this.getY(), this.getZ() + 25, 50, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX(), this.getY(), this.getZ() - 25, 50, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX() + 15, this.getY(), this.getZ(), 75, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX() - 15, this.getY(), this.getZ(), 75, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX(), this.getY(), this.getZ() + 15, 75, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX(), this.getY(), this.getZ() - 15, 75, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX() + 15, this.getY(), this.getZ() + 15, 25, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX() - 15, this.getY(), this.getZ() - 15, 25, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX() + 15, this.getY(), this.getZ() - 15, 25, World.ExplosionSourceType.MOB);
            this.getWorld().createExplosion(this, this.getX() - 15, this.getY(), this.getZ() + 15, 25, World.ExplosionSourceType.MOB);

            this.getWorld().sendEntityStatus(this, EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES);
            this.discard();
        }
    }
}

