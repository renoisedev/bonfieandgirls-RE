package ru.bonfiemod.client.mixin;

import net.minecraft.class_3610;
import net.minecraft.class_3611;
import net.minecraft.class_775;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.EV;

@Mixin(class_775.class)
public abstract class ParadiseFluidRendererMixin {
   @Inject(method = "isSameFluid", at = @At("HEAD"), cancellable = true)
   private static void bonfie$connectedWater(class_3610 first, class_3610 second, CallbackInfoReturnable<Boolean> cir) {
      if (EV.visuallyConnected(first.method_15772(), second.method_15772())) {
         cir.setReturnValue(true);
      }
   }

   @Redirect(
      method = "getFluidHeight(Lnet/minecraft/world/BlockRenderView;Lnet/minecraft/fluid/Fluid;Lnet/minecraft/util/math/BlockPos;Lnet/minecraft/block/BlockState;Lnet/minecraft/fluid/FluidState;)F",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/fluid/Fluid;matchesType(Lnet/minecraft/fluid/Fluid;)Z")
   )
   private boolean bonfie$continuousWaterHeight(class_3611 first, class_3611 second) {
      return EV.visuallyConnected(first, second) || first.method_15780(second);
   }
}
