package ru.bonfiemod.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.class_243;
import net.minecraft.class_638;
import net.minecraft.class_6491.class_4859;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.HX;
import ru.bonfiemod.obf.HY;
import ru.bonfiemod.obf.qZ;

@Mixin(value = class_638.class, priority = 1500)
public abstract class VirtualClientWorldMixin {
   @WrapOperation(
      method = "getSkyColor",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/util/CubicSampler;sampleColor(Lnet/minecraft/util/math/Vec3d;Lnet/minecraft/util/CubicSampler$RgbFetcher;)Lnet/minecraft/util/math/Vec3d;"
      )
   )
   class_243 bonfie$skyColor(class_243 pos, class_4859 fetcher, Operation<class_243> original) {
      HX var4 = HY.of((class_638)(Object)this);
      return var4 == null ? (class_243)original.call(new Object[]{pos, fetcher}) : class_243.method_24457(qZ.zenith(var4));
   }

   @Inject(method = "getCloudsColor", at = @At("RETURN"), cancellable = true)
   private void bonfie$cloudColor(float tickDelta, CallbackInfoReturnable<class_243> cir) {      HX var3 = HY.of((class_638)(Object)this);
      if (var3 != null) {
         class_243 var4 = class_243.method_24457(qZ.cloudColor(var3));
         cir.setReturnValue(((class_243)cir.getReturnValue()).method_18806(var4));
      }
   }
}
