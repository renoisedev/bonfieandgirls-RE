package ru.bonfiemod.client.mixin;

import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.cT;
import ru.bonfiemod.obf.dO;
import ru.bonfiemod.obf.dX;
import ru.bonfiemod.obf.dh;
import ru.bonfiemod.obf.ei;
import ru.bonfiemod.obf.fM;
import ru.bonfiemod.obf.ni;
import ru.bonfiemod.obf.oM;
import ru.bonfiemod.obf.oP;

@Mixin(class_310.class)
public abstract class GameMenuEscapeMixin {
   @Inject(method = "openPauseMenu", at = @At("HEAD"), cancellable = true)
   private void bonfie$cutsceneEscape(boolean pauseOnly, CallbackInfo ci) {      if (!pauseOnly) {
         class_310 var3 = (class_310)(Object)this;
         if (dh.isActive()) {
            dh.stop(var3);
            ci.cancel();
         } else if (ni.isActive()) {
            ni.stop(var3, true);
            ci.cancel();
         } else if (dX.isActive()) {
            dX.stop(var3, true);
            ci.cancel();
         } else if (ei.isActive()) {
            ei.stop(var3, true);
            ci.cancel();
         } else if (fM.active()) {
            fM.stop(var3);
            ci.cancel();
         } else if (cT.introActive()) {
            cT.skipIntro();
            ci.cancel();
         } else if (dO.active()) {
            dO.skip(var3);
            ci.cancel();
         } else if (oM.active()) {
            oM.skip(var3);
            ci.cancel();
         } else {
            if (oP.active()) {
               oP.stop(var3, true);
               ci.cancel();
            }
         }
      }
   }
}
