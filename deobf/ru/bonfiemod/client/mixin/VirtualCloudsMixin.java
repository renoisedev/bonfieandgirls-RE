package ru.bonfiemod.client.mixin;

import net.minecraft.class_2960;
import net.minecraft.class_315;
import net.minecraft.class_4063;
import net.minecraft.class_761;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Redirect;
import ru.bonfiemod.obf.HX;
import ru.bonfiemod.obf.qW;
import ru.bonfiemod.obf.qZ;

@Mixin(value = class_761.class, priority = 1500)
public abstract class VirtualCloudsMixin {
   @Redirect(
      method = "renderClouds(Lnet/minecraft/client/util/math/MatrixStack;Lorg/joml/Matrix4f;FDDD)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/option/GameOptions;getCloudRenderModeValue()Lnet/minecraft/client/option/CloudRenderMode;"),
      require = 0
   )
   private class_4063 bonfie$cloudMode(class_315 options) {
      class_4063 var2 = options.method_1632();
      HX var3 = qW.here();
      if (var3 == null) {
         return var2;
      } else {
         int var4 = qZ.cloudKind(var3);
         return var4 == 2 ? class_4063.field_18163 : var2;
      }
   }

   @ModifyConstant(
      method = "renderClouds(Lnet/minecraft/client/util/math/MatrixStack;Lorg/joml/Matrix4f;FDDD)V",
      constant = @Constant(floatValue = 0.03F),
      require = 0
   )
   private float bonfie$cloudSpeed(float speed) {
      HX var2 = qW.here();
      return var2 == null ? speed : speed * qZ.cloudSpeed(var2);
   }

   @ModifyArg(
      method = "renderClouds(Lnet/minecraft/client/util/math/MatrixStack;Lorg/joml/Matrix4f;FDDD)V",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderTexture(ILnet/minecraft/util/Identifier;)V"),
      index = 1,
      require = 0
   )
   private class_2960 bonfie$cloudTexture(class_2960 texture) {
      HX var2 = qW.here();
      return var2 == null ? texture : qZ.cloudTexture(var2, texture);
   }
}
