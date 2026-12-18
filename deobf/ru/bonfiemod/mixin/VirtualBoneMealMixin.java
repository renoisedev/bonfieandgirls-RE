package ru.bonfiemod.mixin;

import net.minecraft.class_1752;
import net.minecraft.class_1799;
import net.minecraft.class_1937;
import net.minecraft.class_2338;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.HY;
import ru.bonfiemod.obf.Ib;
import ru.bonfiemod.obf.In;

@Mixin(class_1752.class)
public abstract class VirtualBoneMealMixin {
   @Inject(method = "useOnFertilizable", at = @At("HEAD"), cancellable = true)
   private static void bonfie$noGrowth(class_1799 stack, class_1937 world, class_2338 pos, CallbackInfoReturnable<Boolean> cir) {
      if (In.isVirtual(world) && !HY.allows(world, Ib.ALLOW_GROWTH)) {
         cir.setReturnValue(false);
      }
   }
}
