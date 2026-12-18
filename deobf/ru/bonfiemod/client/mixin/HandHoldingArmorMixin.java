package ru.bonfiemod.client.mixin;

import net.minecraft.class_1304;
import net.minecraft.class_1309;
import net.minecraft.class_4587;
import net.minecraft.class_4597;
import net.minecraft.class_572;
import net.minecraft.class_742;
import net.minecraft.class_970;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.client.render.HandHoldingPlayerArm;

@Mixin(class_970.class)
public abstract class HandHoldingArmorMixin {
   @Unique
   private boolean bonfie$heldArm;

   @Inject(method = "renderArmor", at = @At("HEAD"))
   private void bonfie$armorPlayer(class_4587 poses, class_4597 buffers, class_1309 entity, class_1304 slot, int light, class_572<?> model, CallbackInfo ci) {
      this.bonfie$heldArm = entity instanceof class_742 var8 && HandHoldingPlayerArm.active(var8);
   }

   @Inject(method = "setVisible", at = @At("TAIL"))
   private void bonfie$splitArmor(class_572<?> model, class_1304 slot, CallbackInfo ci) {
      if (this.bonfie$heldArm) {
         model.field_3401.field_3665 = false;
      }

      if (HandHoldingPlayerArm.hideHead) {
         model.field_3398.field_3665 = false;
         model.field_3394.field_3665 = false;
      }
   }
}
