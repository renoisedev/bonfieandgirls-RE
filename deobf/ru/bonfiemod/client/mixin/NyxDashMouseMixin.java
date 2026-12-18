package ru.bonfiemod.client.mixin;

import net.minecraft.class_310;
import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.oA;

@Mixin(class_312.class)
public abstract class NyxDashMouseMixin {
   @Shadow
   @Final
   private class_310 field_1779;

   @Inject(method = "onMouseButton", at = @At("HEAD"), cancellable = true)
   private void bonfie$dashOnMousePress(long window, int button, int action, int mods, CallbackInfo ci) {
      if (action == 1 && window == this.field_1779.method_22683().method_4490() && oA.onMouseDash(this.field_1779, button)) {
         ci.cancel();
      }
   }
}
