package ru.bonfiemod.mixin;

import net.minecraft.class_2591;
import net.minecraft.class_2680;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.KC;

@Mixin(class_2591.class)
public class VirtualSignSupportMixin {
   @Inject(method = "supports", at = @At("HEAD"), cancellable = true)
   private void bonfie$virtualSigns(class_2680 state, CallbackInfoReturnable<Boolean> cir) {      if (KC.supports((class_2591<?>)(Object)this, state.method_26204())) {
         cir.setReturnValue(true);
      }
   }
}
