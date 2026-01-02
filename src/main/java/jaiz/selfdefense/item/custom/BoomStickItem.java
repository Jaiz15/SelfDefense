package jaiz.selfdefense.item.custom;

import jaiz.selfdefense.SelfDefense;
import jaiz.selfdefense.entity.projectiles.BoomStickProjectileEntity;
import jaiz.selfdefense.entity.projectiles.MagicBookProjectileEntity;
import jaiz.selfdefense.sounds.ModSounds;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.entity.projectile.thrown.EggEntity;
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

public class BoomStickItem extends Item {

    public BoomStickItem(Settings settings) {
        super(settings);
    }

    @Override
    public TypedActionResult<ItemStack> use(World world, PlayerEntity user, Hand hand)
    {
        world.playSound(user, user.getX(),
                user.getY() + 1, user.getZ(), ModSounds.BOOM_STICK,
                SoundCategory.NEUTRAL, 1.0f, 1.0f);

        ItemStack itemStack = user.getStackInHand(hand);
        user.setCurrentHand(hand);
        if(!user.isCreative()){
            user.getItemCooldownManager().set(this, 60);
        }
        if (!world.isClient) {
            int i;
            for (i = 0; i < user.getRandom().nextInt(6) + 3; i++) {
                BoomStickProjectileEntity projectile = new BoomStickProjectileEntity(world, user);
                projectile.setVelocity(user, user.getPitch(), user.getYaw(), 0.0F, 1.8F + (user.getRandom().nextFloat() * 2), 10.0F);
                world.spawnEntity(projectile);
            }

        }
        user.incrementStat(Stats.USED.getOrCreateStat(this));
        return TypedActionResult.success(itemStack);
    }

    @Override
    public UseAction getUseAction(ItemStack stack) {
        return UseAction.BOW;
    }

    @Override
    public int getMaxUseTime(ItemStack stack) {
        return 8;
    }

}
