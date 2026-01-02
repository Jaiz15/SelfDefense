package jaiz.selfdefense.particle;

import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.client.particle.*;
import net.minecraft.client.texture.Sprite;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.particle.DefaultParticleType;

public class BookAuraParticle extends BillboardParticle {

    BookAuraParticle(
            ClientWorld world, double x, double y, double z, Sprite sprite, float gravity, float f, boolean bl, boolean bl2, float size, float initialYVelocity
    ) {
        super(world, x, y, z);
        this.maxAge = 300;
        this.gravityStrength = 0;
        this.scale = 60;
        this.velocityMultiplier = 1.0F;
        this.velocityY = -initialYVelocity;
        float h = this.random.nextFloat();
    }


    @Override
    public ParticleTextureSheet getType() {
        return ParticleTextureSheet.PARTICLE_SHEET_TRANSLUCENT;
    }

    @Override
    public int getBrightness(float tint) {
        int i = super.getBrightness(tint);
        int k = i >> 16 & 0xFF;
        return 240 | k << 16;
    }

    @Override
    protected float getMinU() {
        return 0;
    }

    @Override
    protected float getMaxU() {
        return 0;
    }

    @Override
    protected float getMinV() {
        return 0;
    }

    @Override
    protected float getMaxV() {
        return 0;
    }

    @Environment(EnvType.CLIENT)
    public static class auraFactory implements ParticleFactory<DefaultParticleType> {
        private final SpriteProvider spriteProvider;

        public auraFactory(SpriteProvider spriteProvider) {
            this.spriteProvider = spriteProvider;
        }

        public Particle createParticle(DefaultParticleType defaultParticleType, ClientWorld clientWorld, double d, double e, double f, double g, double h, double i) {
            MagicBookAmbientParticle particle = new MagicBookAmbientParticle(clientWorld, d, e, f, g, h, i);
            particle.setSprite(this.spriteProvider);
            particle.scale(90);
            return particle;
        }
    }

}
