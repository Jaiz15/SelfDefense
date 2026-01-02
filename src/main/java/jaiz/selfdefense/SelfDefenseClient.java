package jaiz.selfdefense;

import jaiz.selfdefense.entity.ModEntities;
import jaiz.selfdefense.entity.renderers.NukeEntityRenderer;
import jaiz.selfdefense.particle.BookAuraParticle;
import jaiz.selfdefense.particle.MagicBookAmbientParticle;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.particle.v1.ParticleFactoryRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.EntityRendererRegistry;
import net.minecraft.client.particle.CampfireSmokeParticle;
import net.minecraft.client.particle.GlowParticle;
import net.minecraft.client.render.entity.FlyingItemEntityRenderer;

public class SelfDefenseClient implements ClientModInitializer {
	@Override
	public void onInitializeClient() {

		EntityRendererRegistry.register(ModEntities.MAGIC_BOOK_PROJECTILE, FlyingItemEntityRenderer::new);
		EntityRendererRegistry.register(ModEntities.BOOM_STICK_PROJECTILE, FlyingItemEntityRenderer::new);
		EntityRendererRegistry.register(ModEntities.AIR_RAID_PROJECTILE, FlyingItemEntityRenderer::new);
		EntityRendererRegistry.register(ModEntities.NUKE, NukeEntityRenderer::new);

		ParticleFactoryRegistry.getInstance().register(SelfDefense.MAGIC_BOOK_AMBIENT, MagicBookAmbientParticle.bookFactory::new);
		ParticleFactoryRegistry.getInstance().register(SelfDefense.MAGIC_BOOK_AURA, BookAuraParticle.auraFactory::new);
		ParticleFactoryRegistry.getInstance().register(SelfDefense.AIR_RAID_SMOKE, CampfireSmokeParticle.CosySmokeFactory::new);
		ParticleFactoryRegistry.getInstance().register(SelfDefense.MAGIC_BOOK_PROJECTILE, GlowParticle.ElectricSparkFactory::new);

	}
}