package jaiz.selfdefense.item.custom;

import jaiz.selfdefense.sounds.ModSounds;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.SwordItem;
import net.minecraft.item.ToolMaterial;
import net.minecraft.sound.SoundCategory;
import net.minecraft.world.World;

public class ClaymoreItem extends SwordItem {
    public ClaymoreItem(ToolMaterial toolMaterial, int attackDamage, float attackSpeed, Settings settings) {
        super(toolMaterial, attackDamage, attackSpeed, settings);
    }

    @Override
    public boolean postHit(ItemStack stack, LivingEntity target, LivingEntity attacker) {
        target.playSound(ModSounds.CLAYMORE_SWING, 3.0f, 1.0f);
        stack.damage(1, attacker, e -> e.sendEquipmentBreakStatus(EquipmentSlot.MAINHAND));
        attacker.getWorld().createExplosion(null, target.getX(), target.getY(), target.getZ(), 1, World.ExplosionSourceType.MOB);
        return true;
    }

}
