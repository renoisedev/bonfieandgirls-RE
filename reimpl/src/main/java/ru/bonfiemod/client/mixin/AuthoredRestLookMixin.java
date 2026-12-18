package ru.bonfiemod.client.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.AuthoredRestPlayer;

@Mixin(class_1297.class)
public abstract class AuthoredRestLookMixin {
   @Inject(method = "changeLookDirection", at = @At("HEAD"), cancellable = true)
   private void bonfie$rotateRestCamera(double horizontal, double vertical, CallbackInfo info) {      if ((Object)(Object)this == class_310.method_1551().field_1724 && AuthoredRestPlayer.rotateView(horizontal, vertical)) {
         info.cancel();
      }
   }
}
