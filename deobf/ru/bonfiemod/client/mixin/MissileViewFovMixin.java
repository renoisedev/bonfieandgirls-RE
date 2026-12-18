package ru.bonfiemod.client.mixin;

import net.minecraft.class_4184;
import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.dX;
import ru.bonfiemod.obf.dh;

@Mixin(class_757.class)
public abstract class MissileViewFovMixin {
   @Inject(method = "getFov", at = @At("RETURN"), cancellable = true)
   private void bonfie$missileViewZoom(class_4184 camera, float tickDelta, boolean changingFov, CallbackInfoReturnable<Double> cir) {
      float var5 = dh.zoom();
      if (var5 > 1.0F) {
         cir.setReturnValue((Double)cir.getReturnValue() / var5);
      }

      float var6 = dX.fovScale(tickDelta);
      if (var6 != 1.0F) {
         cir.setReturnValue((Double)cir.getReturnValue() * var6);
      }
   }
}
