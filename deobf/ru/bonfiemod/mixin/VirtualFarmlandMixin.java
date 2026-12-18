package ru.bonfiemod.mixin;

import net.minecraft.class_2338;
import net.minecraft.class_2344;
import net.minecraft.class_2680;
import net.minecraft.class_3218;
import net.minecraft.class_5819;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.In;

@Mixin(class_2344.class)
public abstract class VirtualFarmlandMixin {
   @Inject(method = "randomTick", at = @At("HEAD"), cancellable = true)
   private void bonfie$alwaysWet(class_2680 state, class_3218 world, class_2338 pos, class_5819 random, CallbackInfo ci) {
      if (In.isVirtual(world)) {
         if ((Integer)state.method_11654(class_2344.field_11009) < 7) {
            world.method_8652(pos, (class_2680)state.method_11657(class_2344.field_11009, 7), 2);
         }

         ci.cancel();
      }
   }
}
