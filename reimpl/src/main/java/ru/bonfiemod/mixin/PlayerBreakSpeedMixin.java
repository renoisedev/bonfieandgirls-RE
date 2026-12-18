package ru.bonfiemod.mixin;

import net.minecraft.class_1657;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.Hw;
import ru.bonfiemod.obf.sQ;

@Mixin(class_1657.class)
public abstract class PlayerBreakSpeedMixin {
   @Inject(method = "getBlockBreakingSpeed", at = @At("RETURN"), cancellable = true)
   private void bonfie$intervention(class_2680 block, CallbackInfoReturnable<Float> cir) {      class_1657 var3 = (class_1657)(Object)this;
      float var4 = sQ.diggingMultiplier(var3) * Hw.diggingMultiplier(var3);
      if (var4 != 1.0F) {
         cir.setReturnValue((Float)cir.getReturnValue() * var4);
      }
   }
}
