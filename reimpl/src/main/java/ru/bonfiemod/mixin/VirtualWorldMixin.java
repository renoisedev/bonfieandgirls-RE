package ru.bonfiemod.mixin;

import net.minecraft.class_1936;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.HX;
import ru.bonfiemod.obf.HY;

@Mixin(class_1937.class)
public abstract class VirtualWorldMixin implements class_1936 {
   @Inject(method = "getRainGradient", at = @At("HEAD"), cancellable = true)
   private void bonfie$virtualRain(float delta, CallbackInfoReturnable<Float> cir) {      HX var3 = HY.of((class_1937)(Object)this);
      if (var3 != null) {
         cir.setReturnValue(var3.rain(((class_1937)(Object)this).method_8510()));
      }
   }

   @Inject(method = "getThunderGradient", at = @At("HEAD"), cancellable = true)
   private void bonfie$virtualThunder(float delta, CallbackInfoReturnable<Float> cir) {      if (HY.of((class_1937)(Object)this) != null) {
         cir.setReturnValue(0.0F);
      }
   }

   public long method_30271() {
      HX var1 = HY.of((class_1937)(Object)this);
      if (var1 != null) {
         long var2 = var1.fixedTime();
         if (var2 >= 0L) {
            return var2;
         }
      }

      return this.method_8401().method_217();
   }
}
