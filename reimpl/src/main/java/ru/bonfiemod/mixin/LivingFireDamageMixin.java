package ru.bonfiemod.mixin;

import net.minecraft.class_1282;
import net.minecraft.class_1309;
import net.minecraft.class_8103;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.sS;

@Mixin(class_1309.class)
public abstract class LivingFireDamageMixin {
   @Inject(method = "damage", at = @At("HEAD"), cancellable = true)
   private void bonfie$ringFire(class_1282 source, float amount, CallbackInfoReturnable<Boolean> cir) {      if (source.method_48789(class_8103.field_42246)) {
         class_1309 var4 = (class_1309)(Object)this;
         if (var4.method_6059(sS.RING_KNOWLEDGE)) {
            cir.setReturnValue(false);
         }
      }
   }
}
