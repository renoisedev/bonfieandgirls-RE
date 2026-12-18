package ru.bonfiemod.client.mixin;

import net.minecraft.class_310;
import net.minecraft.class_543;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.At.Shift;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.py;

@Mixin(class_310.class)
public abstract class StartupWindowMixin {
   @ModifyArg(
      method = "<init>",
      at = @At(
         value = "INVOKE",
         target = "Lnet/minecraft/client/util/WindowProvider;createWindow(Lnet/minecraft/client/WindowSettings;Ljava/lang/String;Ljava/lang/String;)Lnet/minecraft/client/util/Window;"
      ),
      index = 0
   )
   private class_543 bonfie$firstFullscreenWindow(class_543 original) {
      return py.wasAppliedThisLaunch() ? new class_543(original.field_3285, original.field_3284, original.field_3282, original.field_3286, true) : original;
   }

   @Inject(
      method = "<init>",
      at = @At(value = "FIELD", target = "Lnet/minecraft/client/MinecraftClient;window:Lnet/minecraft/client/util/Window;", opcode = 181, shift = Shift.AFTER)
   )
   private void bonfie$saveFullscreenAfterWindow(CallbackInfo ci) {
      py.windowCreated(() -> ((class_310)this).field_1690.method_1640());
   }
}
