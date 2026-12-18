package ru.bonfiemod.mixin;

import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.Ii;

@Mixin(class_1657.class)
public abstract class VirtualKeepInventoryMixin {
   @Inject(method = "dropInventory", at = @At("HEAD"), cancellable = true)
   private void bonfie$keep(CallbackInfo ci) {      class_1657 var2 = (class_1657)(Object)this;
      if (!var2.method_37908().field_9236 && Ii.keepInventory(var2.method_37908())) {
         ci.cancel();
      }
   }

   @Inject(method = "getXpToDrop", at = @At("HEAD"), cancellable = true)
   private void bonfie$keepXp(CallbackInfoReturnable<Integer> cir) {      class_1657 var2 = (class_1657)(Object)this;
      if (!var2.method_37908().field_9236 && Ii.keepInventory(var2.method_37908())) {
         cir.setReturnValue(0);
      }
   }
}
