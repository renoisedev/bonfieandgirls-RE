package ru.bonfiemod.client.mixin;

import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_3532;
import net.minecraft.class_591;
import net.minecraft.class_630;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.TeaSipPose;

@Mixin(class_591.class)
public abstract class TeaPlayerArmMixin {
   private static final float RAISE = 1.55F;

   @Inject(method = "setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
   private void bonfie$teaArm(class_1309 entity, float limbAngle, float limbDistance, float age, float headYaw, float headPitch, CallbackInfo ci) {      boolean var8 = TeaSipPose.drinking(entity, class_1306.field_6183);
      if (var8 || TeaSipPose.drinking(entity, class_1306.field_6182)) {
         class_591<?> var9 = (class_591)(Object)this;
         float var10 = TeaSipPose.usedTicks(entity, age - class_3532.method_15375(age));
         float var11 = TeaSipPose.lift(var10);
         float var12 = TeaSipPose.sip(var10);
         class_630 var13 = var8 ? var9.field_3401 : var9.field_27433;
         float var14 = var8 ? 1.0F : -1.0F;
         float var15 = var9.field_3398.field_3654 - 1.55F - 0.1F * var12;
         float var16 = var9.field_3398.field_3675 - var14 * 0.48F;
         var13.field_3654 = class_3532.method_16439(var11, var13.field_3654, var15);
         var13.field_3675 = class_3532.method_16439(var11, var13.field_3675, var16);
         var13.field_3674 = class_3532.method_16439(var11, var13.field_3674, 0.0F);
         (var8 ? var9.field_3486 : var9.field_3484).method_17138(var13);
      }
   }
}
