package ru.bonfiemod.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_4184;
import net.minecraft.class_5636;
import net.minecraft.class_638;
import net.minecraft.class_758;
import net.minecraft.class_758.class_4596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.HX;
import ru.bonfiemod.obf.Ic;
import ru.bonfiemod.obf.qW;
import ru.bonfiemod.obf.qZ;

@Mixin(class_758.class)
public abstract class VirtualFogMixin {
   @Shadow
   private static float field_4034;
   @Shadow
   private static float field_4033;
   @Shadow
   private static float field_4032;

   @Inject(method = "render", at = @At("TAIL"))
   private static void bonfie$virtualFogColor(class_4184 camera, float tickDelta, class_638 world, int viewDistance, float skyDarkness, CallbackInfo ci) {
      if (camera.method_19334() == class_5636.field_27888) {
         HX var6 = qW.here();
         if (var6 != null) {
            float var7 = qZ.fog(var6);
            if (!(var7 <= 0.01F)) {
               int var8 = Math.round(field_4034 * 255.0F) << 16 | Math.round(field_4033 * 255.0F) << 8 | Math.round(field_4032 * 255.0F);
               float var9 = Math.max(0.12F, world.method_23783(tickDelta));
               int var10 = qZ.fogTint(var6);
               int var11 = Ic.mix(0, var10, var9);
               int var12 = Ic.mix(var8, var11, Math.min(1.0F, var7 * 0.85F));
               field_4034 = (var12 >> 16 & 0xFF) / 255.0F;
               field_4033 = (var12 >> 8 & 0xFF) / 255.0F;
               field_4032 = (var12 & 0xFF) / 255.0F;
               RenderSystem.clearColor(field_4034, field_4033, field_4032, 0.0F);
            }
         }
      }
   }

   @Inject(method = "applyFog", at = @At("TAIL"))
   private static void bonfie$virtualFogDistance(class_4184 camera, class_4596 type, float viewDistance, boolean thickFog, float tickDelta, CallbackInfo ci) {
      if (camera.method_19334() == class_5636.field_27888) {
         HX var6 = qW.here();
         if (var6 != null) {
            float var7 = qZ.fog(var6);
            if (!(var7 <= 0.01F)) {
               float var8 = Math.max(22.0F, viewDistance * (1.0F - 0.86F * var7));
               float var9 = type == class_4596.field_20945 ? 0.0F : var8 * (0.35F - 0.3F * var7);
               RenderSystem.setShaderFogStart(var9);
               RenderSystem.setShaderFogEnd(Math.min(RenderSystem.getShaderFogEnd(), var8));
            }
         }
      }
   }
}
