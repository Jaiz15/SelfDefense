package jaiz.selfdefense.entity.projectiles;

import jaiz.selfdefense.SelfDefense;
import jaiz.selfdefense.entity.ModEntities;
import jaiz.selfdefense.item.ModItems;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.projectile.thrown.ThrownItemEntity;
import net.minecraft.item.Item;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.util.hit.HitResult;
import net.minecraft.world.World;

public class AirRaidEntity extends ThrownItemEntity {

    public AirRaidEntity(EntityType<? extends AirRaidEntity> entityType, World world) {
        super(entityType, world);
    }

    public AirRaidEntity(World world, LivingEntity owner) {
        super(ModEntities.AIR_RAID_PROJECTILE, owner, world);
    }

    public AirRaidEntity(World world, double x, double y, double z) {
        super(ModEntities.AIR_RAID_PROJECTILE, x, y, z, world);
    }

    @Override
    protected void onCollision(HitResult hitResult) {
        super.onCollision(hitResult);
        if (!this.getWorld().isClient) {
            NukeEntity entity = new NukeEntity(this.getWorld(), (LivingEntity) this.getOwner());
            entity.setPos(this.getX(), this.getY() + 100, this.getZ());
            entity.setItem(ModItems.NUKE.getDefaultStack());
            this.getWorld().spawnEntity(entity);
            this.discard();
        }
    }

    @Override
    public void tick() {
        super.tick();
        this.getWorld().addParticle((ParticleEffect) SelfDefense.AIR_RAID_SMOKE,
                this.getX() + this.random.nextBetween(-10, 10) * 0.02,
                this.getY() + this.random.nextBetween(-10, 10) * 0.02,
                this.getZ() + this.random.nextBetween(-10, 10) * 0.02,
                0.0, 0.0, 0.0);
    }


    @Override
    protected Item getDefaultItem() {
        return ModItems.AIR_RAID;
    }
}
