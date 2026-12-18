package ru.bonfiemod.client.mixin;

import net.minecraft.class_1268;
import net.minecraft.class_1306;
import net.minecraft.class_1799;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_742;
import net.minecraft.class_759;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.HandHoldingPlayerArm;
import ru.bonfiemod.obf.dw;

@Mixin(class_759.class)
public abstract class HandHoldingFirstPersonMixin {
   @Inject(method = "renderFirstPersonItem", at = @At("HEAD"), cancellable = true)
   private void bonfie$occupiedHand(
      class_742 player,
      float delta,
      float pitch,
      class_1268 hand,
      float swing,
      class_1799 stack,
      float equip,
      class_4587 poses,
      class_4597 buffers,
      int light,
      CallbackInfo ci
   ) {
      if (dw.nyxRiderHandsShown(player)) {
         ci.cancel();
      } else {
         class_1306 var12 = hand == class_1268.field_5808 ? player.method_6068() : player.method_6068().method_5928();
         if (var12 == class_1306.field_6183 && HandHoldingPlayerArm.active(player)) {
            ci.cancel();
         } else if (HandHoldingPlayerArm.ownBodyShown(player)) {
            ci.cancel();
         }
      }
   }
}
