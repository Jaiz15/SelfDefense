package jaiz.selfdefense.entity;

import jaiz.selfdefense.SelfDefense;
import jaiz.selfdefense.entity.projectiles.AirRaidEntity;
import jaiz.selfdefense.entity.projectiles.BoomStickProjectileEntity;
import jaiz.selfdefense.entity.projectiles.MagicBookProjectileEntity;
import jaiz.selfdefense.entity.projectiles.NukeEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import net.minecraft.entity.SpawnGroup;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public class ModEntities {

    public static final EntityType<MagicBookProjectileEntity> MAGIC_BOOK_PROJECTILE = registerEntityType(
            "magic_book_projectile",
            EntityType.Builder.<MagicBookProjectileEntity>create(MagicBookProjectileEntity::new, SpawnGroup.MISC).setDimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(1)
    );

    public static final EntityType<BoomStickProjectileEntity> BOOM_STICK_PROJECTILE = registerEntityType(
            "boom_stick_projectile",
            EntityType.Builder.<BoomStickProjectileEntity>create(BoomStickProjectileEntity::new, SpawnGroup.MISC).setDimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(1)
    );

    public static final EntityType<AirRaidEntity> AIR_RAID_PROJECTILE = registerEntityType(
            "air_raid_projectile",
            EntityType.Builder.<AirRaidEntity>create(AirRaidEntity::new, SpawnGroup.MISC).setDimensions(0.25F, 0.25F).maxTrackingRange(4).trackingTickInterval(1)
    );

    public static final EntityType<NukeEntity> NUKE = registerEntityType(
            "nuke",
            EntityType.Builder.<NukeEntity>create(NukeEntity::new, SpawnGroup.MISC).setDimensions(3.25F, 3.25F).maxTrackingRange(4).trackingTickInterval(1)
    );

    public static <T extends Entity> EntityType<T> registerEntityType(String path, EntityType.Builder<T> entityTypeBuilder) {
        Identifier id = Identifier.of(SelfDefense.MOD_ID, path);
        RegistryKey<EntityType<?>> key = RegistryKey.of(RegistryKeys.ENTITY_TYPE, id);
        return Registry.register(Registries.ENTITY_TYPE, key, entityTypeBuilder.build(String.valueOf(key)));
    }
}

