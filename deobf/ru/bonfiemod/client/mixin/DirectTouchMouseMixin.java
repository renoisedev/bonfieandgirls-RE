package ru.bonfiemod.client.mixin;

import net.minecraft.class_312;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.cv;
import ru.bonfiemod.obf.dH;
import ru.bonfiemod.obf.dx;

@Mixin(class_312.class)
public abstract class DirectTouchMouseMixin {
   @Shadow
   private double field_1789;
   @Shadow
   private double field_1787;

   @Inject(method = "updateMouse", at = @At("HEAD"))
   private void bonfie$moveTouchedPart(CallbackInfo ci) {
      if (!cv.active()) {
         if (dx.active()) {
            this.field_1789 = 0.0;
         }

         if (dx.watching()) {
            this.field_1787 = 0.0;
         }

         if (dH.mouseDelta(this.field_1789, this.field_1787)) {
            this.field_1789 = 0.0;
            this.field_1787 = 0.0;
         }
      }
   }
}
