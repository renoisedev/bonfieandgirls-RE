package ru.bonfiemod.client.mixin;

import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.dh;

@Mixin(class_312.class)
public abstract class MouseZoomMixin {
   @Inject(method = "onMouseScroll", at = @At("HEAD"), cancellable = true)
   private void bonfie$missileViewZoom(long window, double horizontal, double vertical, CallbackInfo ci) {
      if (vertical != 0.0 && dh.scroll(vertical)) {
         ci.cancel();
      }
   }
}
