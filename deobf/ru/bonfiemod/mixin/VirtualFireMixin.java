package ru.bonfiemod.mixin;

import net.minecraft.class_1937;
import net.minecraft.class_2338;
import net.minecraft.class_2358;
import net.minecraft.class_4538;
import net.minecraft.class_5819;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.HY;
import ru.bonfiemod.obf.Ib;
import ru.bonfiemod.obf.In;

@Mixin(class_2358.class)
public abstract class VirtualFireMixin {
   @Inject(method = "trySpreadingFire", at = @At("HEAD"), cancellable = true)
   private void bonfie$noBurn(class_1937 world, class_2338 pos, int spreadFactor, class_5819 random, int currentAge, CallbackInfo ci) {
      if (In.isVirtual(world) && !HY.allows(world, Ib.ALLOW_FIRE)) {
         ci.cancel();
      }
   }

   @Inject(method = "getBurnChance(Lnet/minecraft/world/WorldView;Lnet/minecraft/util/math/BlockPos;)I", at = @At("HEAD"), cancellable = true)
   private void bonfie$noSpread(class_4538 view, class_2338 pos, CallbackInfoReturnable<Integer> cir) {
      if (view instanceof class_1937 var4 && In.isVirtual(var4) && !HY.allows(var4, Ib.ALLOW_FIRE)) {
         cir.setReturnValue(0);
      }
   }
}
