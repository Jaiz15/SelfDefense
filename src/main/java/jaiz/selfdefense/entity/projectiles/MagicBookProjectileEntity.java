package jaiz.selfdefense.entity.projectiles;

import jaiz.selfdefense.SelfDefense;
import jaiz.selfdefense.entity.ModEntities;
import jaiz.selfdefense.item.ModItems;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityStatuses;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.hit.EntityHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class MagicBookProjectileEntity extends ThrownItemEntity {

    public MagicBookProjectileEntity(EntityType<? extends MagicBookProjectileEntity> entityType, World world) {
        super(entityType, world);
    }

    public MagicBookProjectileEntity(World world, LivingEntity owner) {
        super(ModEntities.MAGIC_BOOK_PROJECTILE, owner, world);
    }

    public MagicBookProjectileEntity(World world, double x, double y, double z) {
        super(ModEntities.MAGIC_BOOK_PROJECTILE, x, y, z, world);
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.MAGIC_BOOK_PROJECTILE;
    }

    private ParticleEffect getParticleParameters() {
        return (ParticleEffect)(SelfDefense.MAGIC_BOOK_PROJECTILE);
    }


    protected float getGravity() {
        return 0.0F;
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
        this.getWorld().addParticle((ParticleEffect) SelfDefense.MAGIC_BOOK_AMBIENT,
                this.getX() + this.random.nextBetween(-10, 10) * 0.02,
                this.getY() + this.random.nextBetween(-10, 10) * 0.02,
                this.getZ() + this.random.nextBetween(-10, 10) * 0.02,
                0.0, 0.0, 0.0);
    }



    @Override
    protected void onEntityHit(EntityHitResult entityHitResult) {
        super.onEntityHit(entityHitResult);
        Entity entity = entityHitResult.getEntity();
        entity.damage(this.getDamageSources().thrown(this, this.getOwner()), 7);
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient) {
            this.getWorld().createExplosion(this, this.getX(), this.getY(), this.getZ(), 2.005f, World.ExplosionSourceType.MOB);
            this.getWorld().sendEntityStatus(this, EntityStatuses.PLAY_DEATH_SOUND_OR_ADD_PROJECTILE_HIT_PARTICLES);
            this.discard();
        }
    }
}

