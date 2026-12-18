package ru.bonfiemod.client.mixin;

import net.minecraft.class_1309;
import net.minecraft.class_310;
import net.minecraft.class_329;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.nG;
import ru.bonfiemod.obf.nH;

@Mixin(class_329.class)
public abstract class RideHealthHudMixin implements nG {
   @Shadow
   @Final
   private class_310 field_2035;
   @Shadow
   private int field_2014;
   @Shadow
   private int field_2033;

   @Override
   public int bonfie$rideRetainedHealth() {
      return Math.max(this.field_2014, this.field_2033);
   }

   @Inject(method = "getHeartCount", at = @At("HEAD"), cancellable = true)
   private void bonfie$separateGirlHealth(class_1309 mount, CallbackInfoReturnable<Integer> result) {
      if (nH.replacesHearts(this.field_2035, mount)) {
         result.setReturnValue(0);
      }
   }
}
