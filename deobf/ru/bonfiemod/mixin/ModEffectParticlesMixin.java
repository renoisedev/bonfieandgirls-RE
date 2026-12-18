package ru.bonfiemod.mixin;

import net.minecraft.class_1291;
import net.minecraft.class_1293;
import net.minecraft.class_2960;
import net.minecraft.class_7923;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(class_1293.class)
public abstract class ModEffectParticlesMixin {
   @Shadow
   public abstract class_1291 method_5579();

   @Inject(method = "shouldShowParticles", at = @At("HEAD"), cancellable = true)
   private void bonfie$hideModParticles(CallbackInfoReturnable<Boolean> cir) {
      class_2960 var2 = class_7923.field_41174.method_10221(this.method_5579());
      if (var2 != null && "bonfie".equals(var2.method_12836())) {
         cir.setReturnValue(false);
      }
   }
}
