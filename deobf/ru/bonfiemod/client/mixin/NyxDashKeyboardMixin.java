package ru.bonfiemod.client.mixin;

import net.minecraft.class_309;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.oA;

@Mixin(class_309.class)
public abstract class NyxDashKeyboardMixin {
   @Shadow
   @Final
   private class_310 field_1678;

   @Inject(method = "onKey", at = @At("HEAD"), cancellable = true)
   private void bonfie$dashOnKeyPress(long window, int key, int scanCode, int action, int mods, CallbackInfo ci) {
      if (action != 0 && window == this.field_1678.method_22683().method_4490() && oA.onKeyboardDash(this.field_1678, key, scanCode, action == 1)) {
         ci.cancel();
      }
   }
}
