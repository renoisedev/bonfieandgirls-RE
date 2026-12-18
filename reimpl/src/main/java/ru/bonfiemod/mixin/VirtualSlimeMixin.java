package ru.bonfiemod.mixin;

import net.minecraft.class_1621;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.In;

@Mixin(class_1621.class)
public abstract class VirtualSlimeMixin {
   @Inject(method = "isDisallowedInPeaceful", at = @At("HEAD"), cancellable = true)
   private void bonfie$friendly(CallbackInfoReturnable<Boolean> cir) {      class_1621 var2 = (class_1621)(Object)this;
      if (In.isVirtual(var2.method_37908())) {
         cir.setReturnValue(false);
      }
   }
}
