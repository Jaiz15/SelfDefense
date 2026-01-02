package jaiz.selfdefense.mixin;

import jaiz.selfdefense.SelfDefense;
import jaiz.selfdefense.item.ModItems;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.render.VertexConsumerProvider;
import net.minecraft.client.render.item.ItemRenderer;
import net.minecraft.client.render.model.BakedModel;
import net.minecraft.client.render.model.json.ModelTransformationMode;
import net.minecraft.client.util.ModelIdentifier;
import net.minecraft.client.util.math.MatrixStack;
import net.minecraft.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ItemRenderer.class)
public abstract class ItemRendererMixin {

    @Shadow
    private final MinecraftClient client;

    protected ItemRendererMixin(MinecraftClient client) {
        this.client = client;
    }

    @ModifyVariable(method = "renderItem", at = @At(value = "HEAD"), argsOnly = true)
    public BakedModel useModel(BakedModel value, ItemStack stack, ModelTransformationMode renderMode, boolean leftHanded, MatrixStack matrices, VertexConsumerProvider vertexConsumers, int light, int overlay) {
        if (stack.isOf(ModItems.MAGIC_BOOK)
                && renderMode != ModelTransformationMode.GUI
                && renderMode != ModelTransformationMode.GROUND
                && renderMode != ModelTransformationMode.FIXED
        ) {
            return ((ItemRendererAccessor) this).sefldefense$getModels().getModelManager().getModel(new ModelIdentifier(SelfDefense.MOD_ID, "magic_book_hand", "inventory"));
        }
        if (stack.isOf(ModItems.BOOM_STICK)
                && renderMode != ModelTransformationMode.GUI
                && renderMode != ModelTransformationMode.GROUND
                && renderMode != ModelTransformationMode.FIXED
        ) {
            return ((ItemRendererAccessor) this).sefldefense$getModels().getModelManager().getModel(new ModelIdentifier(SelfDefense.MOD_ID, "boom_stick_3d", "inventory"));
        }
        if (stack.isOf(ModItems.CLAYMORE)
                && renderMode != ModelTransformationMode.GUI
                && renderMode != ModelTransformationMode.GROUND
                && renderMode != ModelTransformationMode.FIXED
        ) {
            return ((ItemRendererAccessor) this).sefldefense$getModels().getModelManager().getModel(new ModelIdentifier(SelfDefense.MOD_ID, "claymore_hand", "inventory"));
        }
        if (stack.isOf(ModItems.ICE_SHIELD)
                && renderMode != ModelTransformationMode.GUI
                && renderMode != ModelTransformationMode.GROUND
                && renderMode != ModelTransformationMode.FIXED
        ) {
            assert client.player != null;
            if(client.player.isUsingItem()){
                return ((ItemRendererAccessor) this).sefldefense$getModels().getModelManager().getModel(new ModelIdentifier(SelfDefense.MOD_ID, "ice_shield_active", "inventory"));
            } else {
                return ((ItemRendererAccessor) this).sefldefense$getModels().getModelManager().getModel(new ModelIdentifier(SelfDefense.MOD_ID, "ice_shield_inactive", "inventory"));

            }
        }
        return value;
    }
}
