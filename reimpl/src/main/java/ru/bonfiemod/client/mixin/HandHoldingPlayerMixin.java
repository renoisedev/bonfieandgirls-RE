package ru.bonfiemod.client.mixin;

import net.minecraft.class_1309;
import net.minecraft.class_3532;
import net.minecraft.class_591;
import net.minecraft.class_742;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.HandHoldingPlayerArm;

@Mixin(class_591.class)
public abstract class HandHoldingPlayerMixin {
   @Inject(method = "setAngles(Lnet/minecraft/entity/LivingEntity;FFFFF)V", at = @At("TAIL"))
   private void bonfie$heldArm(class_1309 entity, float limbAngle, float limbDistance, float age, float headYaw, float headPitch, CallbackInfo ci) {      if (entity instanceof class_742 var8 && HandHoldingPlayerArm.active(var8)) {
         class_591<?> var9 = (class_591)(Object)this;
         var9.field_3401.field_3665 = false;
         var9.field_3486.field_3665 = false;
         float var10 = (float)Math.toRadians(110.0);
         float var11 = class_3532.method_15393((float)Math.toDegrees(var9.field_3398.field_3675));
         var9.field_3398.field_3675 = class_3532.method_15363((float)Math.toRadians(var11), -var10, var10);
         var9.field_3394.method_17138(var9.field_3398);
      }

      if (HandHoldingPlayerArm.hideHead) {
         class_591 var12 = (class_591)(Object)this;
         var12.field_3398.field_3665 = false;
         var12.field_3394.field_3665 = false;
      }
   }
}
