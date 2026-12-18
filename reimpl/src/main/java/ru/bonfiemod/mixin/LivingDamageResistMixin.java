package ru.bonfiemod.mixin;

import net.minecraft.class_1282;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.sH;
import ru.bonfiemod.obf.sQ;

@Mixin(class_1309.class)
public abstract class LivingDamageResistMixin {
   @Inject(method = "modifyAppliedDamage", at = @At("RETURN"), cancellable = true)
   private void bonfie$intervention(class_1282 source, float amount, CallbackInfoReturnable<Float> cir) {      class_1309 var4 = (class_1309)(Object)this;
      float var5 = sQ.resistDamage(var4, (Float)cir.getReturnValue());
      var5 = sH.resistDamage(var4, var5);
      if (var5 != (Float)cir.getReturnValue()) {
         cir.setReturnValue(var5);
      }
   }
}
