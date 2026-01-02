package jaiz.selfdefense.item.custom;

import jaiz.selfdefense.SelfDefense;
import jaiz.selfdefense.entity.projectiles.MagicBookProjectileEntity;
import jaiz.selfdefense.sounds.ModSounds;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.SnowballEntity;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.particle.ParticleEffect;
import net.minecraft.sound.SoundCategory;
import net.minecraft.stat.Stats;
import net.minecraft.util.Hand;
import net.minecraft.util.TypedActionResult;
import net.minecraft.util.UseAction;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

public class MagicBookItem extends Item {

    public MagicBookItem(Settings settings) {
        super(settings);
    }

    @Override
    public int getMaxUseTime(ItemStack stack) {
        return 60;
    }
    public int projectileTick = 30;
    public int particleTick = 0;

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand)
    {
        particleTick = 1;
        projectileTick = 50;
        world.playSound(user, user.getX(),
                user.getY() + 1, user.getZ(), ModSounds.BOOK_CHARGING_02,
                SoundCategory.NEUTRAL, 10.0f, 1.0f);
        ItemStack itemStack = user.getStackInHand(hand);
        user.setCurrentHand(hand);
        if(!user.isCreative()){
            user.getItemCooldownManager().set(this, 160);
        }
        user.incrementStat(Stats.USED.getOrCreateStat(this));
        return TypedActionResult.success(itemStack);
    }


    public void usageTick(World world, LivingEntity user, ItemStack stack, int remainingUseTicks) {
        //hover scan
        BlockPos blockPos = user.getBlockPos().down(5);
        BlockPos blockPos3 = user.getBlockPos().down(4);
        BlockPos blockPos2 = user.getBlockPos().up(3);
        if(!world.getBlockState(blockPos).isAir() && world.getBlockState(blockPos2).isAir() && !user.isSneaking()){
            user.setVelocity(user.getVelocity().x, 0.1, user.getVelocity().z);
        }

        if(world.getBlockState(blockPos3).isAir() && world.getBlockState(blockPos2).isAir()){
            projectileTick--;
            if(projectileTick % 3 == 0){
                PlayerEntity player = (PlayerEntity) user;
                if(!player.isCreative())
                {
                    player.getHungerManager().setFoodLevel(player.getHungerManager().getFoodLevel() - 1);
                }
                if(particleTick == 1){
                    particleTick = 0;
                    world.playSound((PlayerEntity) user, user.getX(),
                            user.getY() + 1, user.getZ(), ModSounds.BOOK_CHARGED,
                            SoundCategory.NEUTRAL, 10.0f, 1.0f);
                    world.addParticle((ParticleEffect) SelfDefense.MAGIC_BOOK_AURA,
                            user.getX(), user.getY() + 2, user.getZ(),
                            0, 0, 0);
                }
                world.playSound((PlayerEntity) user, user.getX(),
                        user.getY() + 1, user.getZ(), ModSounds.BOOK_SHOT,
                        SoundCategory.NEUTRAL, 1.0f, 0.5f);

                if (!world.isClient) {
                    MagicBookProjectileEntity projectile = new MagicBookProjectileEntity(world, user);
                    projectile.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 2.0F, 0.0F);
                    world.spawnEntity(projectile);

                }
            }
            if(projectileTick < 0){
                projectileTick = 30;
            }
        }


        //particles
        if(user.getRandom().nextInt(2) == 0){
        for (int i = 0; i < 1; i++) {
            double d = user.getPos().getX() + user.getRandom().nextBetween(-30, 30) * 0.035;
            double e = user.getPos().getY() + 0.9 + (user.getRandom().nextFloat());
            double f = user.getPos().getZ() + user.getRandom().nextBetween(-30, 30) * 0.035;
            double g = user.getRandom().nextBetween(-3, 3) * 0.001;
            double h = user.getVelocity().y;
            double l = user.getRandom().nextBetween(-3, 3) * 0.001;
            world.addParticle((ParticleEffect) SelfDefense.MAGIC_BOOK_AMBIENT, d, e, f, g, h, l);
        }}
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.BOW;
    }


}
