package ru.bonfiemod.client.mixin;

import net.minecraft.class_1309;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_976;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.HandHoldingPlayerArm;

@Mixin(class_976.class)
public abstract class HandHoldingHeadMixin {
   @Inject(
      method = "render(Lnet/minecraft/client/util/math/MatrixStack;Lnet/minecraft/client/render/VertexConsumerProvider;ILnet/minecraft/entity/LivingEntity;FFFFFF)V",
      at = @At("HEAD"),
      cancellable = true
   )
   private void bonfie$hideOwnHead(
      class_4587 poses,
      class_4597 buffers,
      int light,
      class_1309 entity,
      float limbAngle,
      float limbDistance,
      float tickDelta,
      float age,
      float headYaw,
      float headPitch,
      CallbackInfo ci
   ) {
      if (HandHoldingPlayerArm.hideHead) {
         ci.cancel();
      }
   }
}
