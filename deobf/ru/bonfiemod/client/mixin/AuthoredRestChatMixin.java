package ru.bonfiemod.client.mixin;

import net.minecraft.class_332;
import net.minecraft.class_338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.cv;

@Mixin(class_338.class)
public abstract class AuthoredRestChatMixin {
   @Inject(method = "render", at = @At("HEAD"), cancellable = true)
   private void bonfie$hideTransitionChat(class_332 context, int currentTick, int mouseX, int mouseY, CallbackInfo ci) {
      if (cv.transitionActive()) {
         ci.cancel();
      }
   }
}
