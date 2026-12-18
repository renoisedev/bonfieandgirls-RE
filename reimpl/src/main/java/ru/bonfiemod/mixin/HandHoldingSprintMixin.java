package ru.bonfiemod.mixin;

import net.minecraft.class_1309;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.tL;

@Mixin(class_1309.class)
public abstract class HandHoldingSprintMixin {
   @Inject(method = "setSprinting", at = @At("HEAD"), cancellable = true)
   private void bonfie$walkTogether(boolean sprinting, CallbackInfo ci) {      if (sprinting && ((Object)this) instanceof class_1657 var3 && tL.blocksSprint(var3)) {
         ci.cancel();
      }
   }
}
