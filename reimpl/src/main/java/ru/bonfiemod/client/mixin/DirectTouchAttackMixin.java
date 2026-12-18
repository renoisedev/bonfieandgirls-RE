package ru.bonfiemod.client.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.cK;
import ru.bonfiemod.obf.cv;
import ru.bonfiemod.obf.dH;

@Mixin(class_310.class)
public abstract class DirectTouchAttackMixin {
   @Inject(method = "doAttack", at = @At("HEAD"), cancellable = true)
   private void bonfie$directTouch(CallbackInfoReturnable<Boolean> cir) {      if (cv.press(false)) {
         cir.setReturnValue(false);
      } else if (cK.active()) {
         cir.setReturnValue(false);
      } else {
         class_310 var2 = (class_310)(Object)this;
         if (dH.onAttack(var2)) {
            cir.setReturnValue(true);
         }
      }
   }

   @Inject(method = "doItemUse", at = @At("HEAD"), cancellable = true)
   private void bonfie$useInTouchMode(CallbackInfo ci) {      if (cv.press(true)) {
         ci.cancel();
      } else {
         if (dH.isActive()) {
            ci.cancel();
         }
      }
   }

   @Inject(method = "handleBlockBreaking", at = @At("HEAD"), cancellable = true)
   private void bonfie$blockBreakingInTouchMode(boolean breaking, CallbackInfo ci) {      if (dH.isActive() || cK.active() || cv.active()) {
         class_310 var3 = (class_310)(Object)this;
         if (var3.field_1761 != null) {
            var3.field_1761.method_2925();
         }

         ci.cancel();
      }
   }
}
