package ru.bonfiemod.client.mixin;

import net.minecraft.class_1306;
import net.minecraft.class_1309;
import net.minecraft.class_1657;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_811;
import net.minecraft.class_989;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.tL;

@Mixin(class_989.class)
public abstract class HandHoldingItemMixin {
   @Inject(method = "renderItem", at = @At("HEAD"), cancellable = true)
   private void bonfie$occupiedHand(
      class_1309 entity, class_1799 stack, class_811 mode, class_1306 arm, class_4587 poses, class_4597 buffers, int light, CallbackInfo ci
   ) {
      if (arm == class_1306.field_6183 && entity instanceof class_1657 var9) {
         GirlEntity var10 = tL.partner(var9);
         if (var10 != null && var10.isHandInHand()) {
            ci.cancel();
         }
      }
   }
}
