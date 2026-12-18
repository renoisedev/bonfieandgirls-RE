package ru.bonfiemod.mixin;

import net.minecraft.class_1560;
import net.minecraft.class_1657;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.xN;

@Mixin(class_1560.class)
public abstract class EndermanStareMixin {
   @Inject(method = "isPlayerStaring", at = @At("HEAD"), cancellable = true)
   private void bonfie$queenCalms(class_1657 player, CallbackInfoReturnable<Boolean> cir) {
      if (xN.calmsEndermenFor(player)) {
         cir.setReturnValue(false);
      }
   }
}
