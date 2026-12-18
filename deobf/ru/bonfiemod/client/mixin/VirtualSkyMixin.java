package ru.bonfiemod.client.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_4184;
import net.minecraft.class_4587;
import net.minecraft.class_638;
import net.minecraft.class_761;
import org.joml.Matrix4f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.HX;
import ru.bonfiemod.obf.qW;
import ru.bonfiemod.obf.qZ;

@Mixin(class_761.class)
public abstract class VirtualSkyMixin {
   @Shadow
   private class_638 field_4085;

   @ModifyConstant(
      method = "renderSky(Lnet/minecraft/client/util/math/MatrixStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/render/Camera;ZLjava/lang/Runnable;)V",
      constant = @Constant(floatValue = 30.0F)
   )
   private float bonfie$sunSize(float size) {
      HX var2 = qW.here();
      return var2 == null ? size : qZ.sunSize(var2);
   }

   @ModifyConstant(
      method = "renderSky(Lnet/minecraft/client/util/math/MatrixStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/render/Camera;ZLjava/lang/Runnable;)V",
      constant = @Constant(floatValue = 20.0F)
   )
   private float bonfie$moonSize(float size) {
      HX var2 = qW.here();
      return var2 == null ? size : qZ.moonSize(var2);
   }

   @Inject(
      method = "renderSky(Lnet/minecraft/client/util/math/MatrixStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/render/Camera;ZLjava/lang/Runnable;)V",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderTexture(ILnet/minecraft/util/Identifier;)V", ordinal = 0)
   )
   private void bonfie$tintSun(
      class_4587 matrices, Matrix4f projection, float tickDelta, class_4184 camera, boolean thickFog, Runnable fogCallback, CallbackInfo ci
   ) {
      HX var8 = qW.here();
      if (var8 != null) {
         this.tint(qZ.sunColor(var8), tickDelta);
      }
   }

   @Inject(
      method = "renderSky(Lnet/minecraft/client/util/math/MatrixStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/render/Camera;ZLjava/lang/Runnable;)V",
      at = @At(value = "INVOKE", target = "Lcom/mojang/blaze3d/systems/RenderSystem;setShaderTexture(ILnet/minecraft/util/Identifier;)V", ordinal = 1)
   )
   private void bonfie$tintMoon(
      class_4587 matrices, Matrix4f projection, float tickDelta, class_4184 camera, boolean thickFog, Runnable fogCallback, CallbackInfo ci
   ) {
      HX var8 = qW.here();
      if (var8 != null) {
         this.tint(qZ.moonColor(var8), tickDelta);
      }
   }

   private void tint(int color, float tickDelta) {
      float var3 = 1.0F - this.field_4085.method_8430(tickDelta);
      RenderSystem.setShaderColor((color >> 16 & 0xFF) / 255.0F, (color >> 8 & 0xFF) / 255.0F, (color & 0xFF) / 255.0F, var3);
   }

   @WrapOperation(
      method = "renderSky(Lnet/minecraft/client/util/math/MatrixStack;Lorg/joml/Matrix4f;FLnet/minecraft/client/render/Camera;ZLjava/lang/Runnable;)V",
      at = @At(value = "INVOKE", target = "Lnet/minecraft/client/world/ClientWorld;method_23787(F)F")
   )
   private float bonfie$stars(class_638 clientWorld, float tickDelta, Operation<Float> original) {
      float var4 = (Float)original.call(new Object[]{clientWorld, tickDelta});
      HX var5 = qW.here();
      return var5 == null ? var4 : qZ.stars(var5, var4);
   }
}
