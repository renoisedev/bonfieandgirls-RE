package ru.bonfiemod.mixin;

import net.minecraft.class_2338;
import net.minecraft.class_2397;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_5819;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.HY;
import ru.bonfiemod.obf.Ib;
import ru.bonfiemod.obf.In;

@Mixin(class_2397.class)
public abstract class VirtualLeavesMixin {
   @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
   private void bonfie$noDecay(class_2680 state, class_3218 world, class_2338 pos, class_5819 random, CallbackInfo ci) {
      if (In.isVirtual(world) && !HY.allows(world, Ib.ALLOW_LEAF_DECAY)) {
         ci.cancel();
      }
   }
}
