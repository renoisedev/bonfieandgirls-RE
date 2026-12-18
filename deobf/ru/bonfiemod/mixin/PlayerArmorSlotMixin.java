package ru.bonfiemod.mixin;

import net.minecraft.class_1304;
import net.minecraft.class_1799;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import ru.bonfiemod.obf.Ce;
import ru.bonfiemod.obf.Cv;

@Mixin(targets = "net.minecraft.screen.PlayerScreenHandler$1")
public abstract class PlayerArmorSlotMixin {
   @Shadow
   @Final
   private class_1304 field_7834;

   @Inject(method = "canInsert", at = @At("HEAD"), cancellable = true)
   private void bonfie$acceptHeadwear(class_1799 stack, CallbackInfoReturnable<Boolean> cir) {
      if (this.field_7834 == class_1304.field_6169 && (stack.method_7909() instanceof Cv || stack.method_7909() instanceof Ce)) {
         cir.setReturnValue(true);
      }
   }
}
