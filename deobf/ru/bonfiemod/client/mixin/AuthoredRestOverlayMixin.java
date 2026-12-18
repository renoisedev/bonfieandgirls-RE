package ru.bonfiemod.client.mixin;

import net.minecraft.class_757;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.cv;

@Mixin(class_757.class)
public abstract class AuthoredRestOverlayMixin {
   @Inject(method = "render", at = @At("TAIL"))
   private void bonfie$authoredRestTransition(float tickDelta, long startTime, boolean tick, CallbackInfo ci) {
      cv.renderTransition(tickDelta);
   }
}
