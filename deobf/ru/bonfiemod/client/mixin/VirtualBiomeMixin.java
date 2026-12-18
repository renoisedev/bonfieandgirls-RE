package ru.bonfiemod.client.mixin;

import net.minecraft.class_1959;
import net.minecraft.class_2338;
import net.minecraft.class_310;
import net.minecraft.class_4763;
import net.minecraft.class_1959.class_1963;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.qW;

@Mixin(value = class_1959.class, priority = 1500)
public abstract class VirtualBiomeMixin {
   private static final int MARKER_GRASS = 5884221;
   private static final int MARKER_FOLIAGE = 3193612;
   @Shadow
   @Final
   private class_4763 field_22039;

   private boolean bonfie$virtual() {
      return this.field_22039.method_30812().orElse(0) == 5884221 && this.field_22039.method_30811().orElse(0) == 3193612;
   }

   @Inject(method = "getGrassColorAt", at = @At("HEAD"), cancellable = true)
   private void bonfie$grass(double x, double z, CallbackInfoReturnable<Integer> cir) {
      if (this.bonfie$virtual()) {
         Integer var6 = qW.grassColor();
         if (var6 != null) {
            cir.setReturnValue(var6);
         }
      }
   }

   @Inject(method = "getFoliageColor", at = @At("HEAD"), cancellable = true)
   private void bonfie$foliage(CallbackInfoReturnable<Integer> cir) {
      if (this.bonfie$virtual()) {
         Integer var2 = qW.foliageColor();
         if (var2 != null) {
            cir.setReturnValue(var2);
         }
      }
   }

   @Inject(method = "getPrecipitation", at = @At("HEAD"), cancellable = true)
   private void bonfie$snow(class_2338 pos, CallbackInfoReturnable<class_1963> cir) {
      if (this.bonfie$virtual() && class_310.method_1551().method_18854()) {
         if (qW.snowing()) {
            cir.setReturnValue(class_1963.field_9383);
         }
      }
   }
}
