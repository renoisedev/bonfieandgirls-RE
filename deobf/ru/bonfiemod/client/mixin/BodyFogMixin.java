package ru.bonfiemod.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import net.minecraft.class_4184;
import net.minecraft.class_6854;
import net.minecraft.class_758;
import net.minecraft.class_758.class_4596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(class_758.class)
public abstract class BodyFogMixin {
   @Inject(method = "applyFog", at = @At("TAIL"))
   private static void bonfie$bodyFogDistance(class_4184 camera, class_4596 fogType, float viewDistance, boolean thickFog, float tickDelta, CallbackInfo ci) {
      if (fogType == class_4596.field_20946) {
         class_310 var6 = class_310.method_1551();
         if (var6.field_1687 != null) {
            class_2960 var7 = var6.field_1687.method_27983().method_29177();
            if ("bonfie".equals(var7.method_12836()) && var7.method_12832().startsWith("body_")) {
               RenderSystem.setShaderFogStart(5.0F);
               RenderSystem.setShaderFogEnd(30.0F);
               RenderSystem.setShaderFogShape(class_6854.field_36350);
            }
         }
      }
   }
}
