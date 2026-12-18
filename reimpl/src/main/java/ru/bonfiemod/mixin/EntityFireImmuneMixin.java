package ru.bonfiemod.mixin;

import net.minecraft.class_1297;
import net.minecraft.class_1309;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.sS;

@Mixin(class_1297.class)
public abstract class EntityFireImmuneMixin {
   @Inject(method = "isFireImmune", at = @At("RETURN"), cancellable = true)
   private void bonfie$ringFire(CallbackInfoReturnable<Boolean> cir) {      if (!(Boolean)cir.getReturnValue()) {
         if (((Object)this) instanceof class_1309 var3 && var3.method_6059(sS.RING_KNOWLEDGE)) {
            cir.setReturnValue(true);
         }
      }
   }
}
