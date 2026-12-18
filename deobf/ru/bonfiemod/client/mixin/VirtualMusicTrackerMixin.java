package ru.bonfiemod.client.mixin;

import net.minecraft.class_1113;
import net.minecraft.class_1142;
import net.minecraft.class_310;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.px;

@Mixin(class_1142.class)
public abstract class VirtualMusicTrackerMixin {
   @Shadow
   @Final
   private class_310 field_5575;
   @Shadow
   private class_1113 field_5574;

   @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
   private void bonfie$quietInVirtual(CallbackInfo ci) {
      boolean var2 = this.field_5575.field_1687 == null && !cI.isVanillaTitle();
      if (px.isPlaying() || var2) {
         if (this.field_5574 != null) {
            this.field_5575.method_1483().method_4870(this.field_5574);
            this.field_5574 = null;
         }

         ci.cancel();
      }
   }
}
