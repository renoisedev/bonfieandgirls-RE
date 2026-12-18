package ru.bonfiemod.mixin;

import net.minecraft.class_1282;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_8103;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.sS;
import ru.bonfiemod.obf.sX;

@Mixin(class_1309.class)
public abstract class ParadiseFallMixin {
   @Inject(method = "damage", at = @At("RETURN"))
   private void bonfie$rememberRestInterrupted(class_1282 source, float amount, CallbackInfoReturnable<Boolean> callback) {      if ((Boolean)callback.getReturnValue() && amount > 0.0F && ((Object)this) instanceof class_1657 var4 && !var4.method_37908().field_9236) {
         sX.onDamaged(var4);
      }
   }

   @Inject(method = "modifyAppliedDamage", at = @At("RETURN"), cancellable = true)
   private void bonfie$relaxedFall(class_1282 source, float amount, CallbackInfoReturnable<Float> callback) {      class_1309 var4 = (class_1309)(Object)this;
      float var5 = source.method_48789(class_8103.field_42250) && var4.method_6059(sS.RELAXED) ? 0.7F : 1.0F;
      if (!source.method_48789(class_8103.field_42242) && var4 instanceof class_1657 var6 && sX.hasHomeComfort(var6)) {
         var5 *= 0.9F;
      }

      if (var5 < 1.0F) {
         callback.setReturnValue((Float)callback.getReturnValue() * var5);
      }
   }
}
