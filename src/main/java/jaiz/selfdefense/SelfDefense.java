package jaiz.selfdefense;

import jaiz.selfdefense.entity.ModEntities;
import jaiz.selfdefense.item.ModItemGroups;
import jaiz.selfdefense.item.ModItems;
import jaiz.selfdefense.sounds.ModSounds;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;
import net.minecraft.particle.DefaultParticleType;
import net.minecraft.particle.ParticleType;

import net.fabricmc.fabric.api.particle.v1.FabricParticleTypes;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class SelfDefense implements ModInitializer {
	public static final String MOD_ID = "selfdefense";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	public static final ParticleType<DefaultParticleType> MAGIC_BOOK_AMBIENT = FabricParticleTypes.simple();
	public static final ParticleType<DefaultParticleType> MAGIC_BOOK_PROJECTILE = FabricParticleTypes.simple();
	public static final ParticleType<DefaultParticleType> MAGIC_BOOK_AURA = FabricParticleTypes.simple();
	public static final ParticleType<DefaultParticleType> AIR_RAID_SMOKE = FabricParticleTypes.simple();

	@Override
	public void onInitialize() {
		ModItems.registerModItems();
		ModItemGroups.registerItemGroups();
		ModSounds.registerSounds();


		//particles
		Registry.register(Registries.PARTICLE_TYPE, Identifier.of(SelfDefense.MOD_ID, "magic_book_ambient"), MAGIC_BOOK_AMBIENT);
		Registry.register(Registries.PARTICLE_TYPE, Identifier.of(SelfDefense.MOD_ID, "magic_book_aura"), MAGIC_BOOK_AURA);
		Registry.register(Registries.PARTICLE_TYPE, Identifier.of(SelfDefense.MOD_ID, "air_raid_smoke"), AIR_RAID_SMOKE);
		Registry.register(Registries.PARTICLE_TYPE, Identifier.of(SelfDefense.MOD_ID, "magic_book_projectile"), MAGIC_BOOK_PROJECTILE);

		LOGGER.info("suck my nuts");
	}
}