package ru.bonfiemod.client.mixin;

import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_7833;
import net.minecraft.class_811;
import net.minecraft.class_989;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.TeaSipPose;

@Mixin(class_989.class)
public abstract class TeaHeldCupMixin {
   private static final float SIGN = 1.0F;

   @Inject(
      method = "renderItem",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/render/item/HeldItemRenderer;renderItem(Lnet/minecraft/entity/LivingEntity;Lnet/minecraft/item/ItemStack;Lnet/minecraft/client/render/model/json/ModelTransformationMode;ZLnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;I)V"
      )
   )
   private void bonfie$teaCup(
      class_1309 entity, class_1799 stack, class_811 mode, class_1306 arm, class_4587 poses, class_4597 buffers, int light, CallbackInfo ci
   ) {
      if (TeaSipPose.drinking(entity, arm)) {
         float var9 = TeaSipPose.usedTicks(entity, 0.0F);
         float var10 = TeaSipPose.lift(var9);
         float var11 = TeaSipPose.sip(var9);
         float var12 = 55.0F - 12.0F * var11;
         poses.method_22907(class_7833.field_40714.rotationDegrees(1.0F * var12 * var10));
      }
   }
}
