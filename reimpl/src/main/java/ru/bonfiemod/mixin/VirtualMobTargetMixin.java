package ru.bonfiemod.mixin;

import net.minecraft.class_1308;
import net.minecraft.class_1309;
import net.minecraft.class_1569;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.In;

@Mixin(class_1308.class)
public abstract class VirtualMobTargetMixin {
   @Inject(method = "setTarget", at = @At("HEAD"), cancellable = true)
   private void bonfie$peacefulTarget(class_1309 target, CallbackInfo ci) {      class_1308 var3 = (class_1308)(Object)this;
      if (target instanceof class_1657 && var3 instanceof class_1569 && In.isVirtual(var3.method_37908())) {
         ci.cancel();
      }
   }
}
