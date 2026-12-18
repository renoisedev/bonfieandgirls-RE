package ru.bonfiemod.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.class_1294;
import net.minecraft.class_1309;
import net.minecraft.class_4184;
import net.minecraft.class_638;
import net.minecraft.class_6854;
import net.minecraft.class_758;
import net.minecraft.class_758.class_4596;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import ru.bonfiemod.obf.EN;
import ru.bonfiemod.obf.EP;
import ru.bonfiemod.obf.dH;
import ru.bonfiemod.obf.oP;

@Mixin(class_758.class)
public abstract class ParadiseWaterFogMixin {
   @Shadow
   private static float field_4034;
   @Shadow
   private static float field_4033;
   @Shadow
   private static float field_4032;

   private static boolean bonfie$keepSpecialFog(class_4184 camera) {
      return dH.isActive()
         || oP.pinkFog()
         || camera.method_19331() instanceof class_1309 var1 && (var1.method_6059(class_1294.field_5919) || var1.method_6059(class_1294.field_38092));
   }

   @Inject(method = "render", at = @At("TAIL"))
   private static void bonfie$waterColor(class_4184 camera, float tickDelta, class_638 world, int viewDistance, float skyDarkness, CallbackInfo ci) {
      boolean var6 = EN.submergedInMud(camera);
      EP var7 = EN.submergedFamily(camera);
      if ((var7 != null || var6) && !bonfie$keepSpecialFog(camera)) {
         int var8 = var6 ? 4865328 : EN.underwaterColor(var7);
         field_4034 = (var8 >> 16 & 0xFF) / 255.0F;
         field_4033 = (var8 >> 8 & 0xFF) / 255.0F;
         field_4032 = (var8 & 0xFF) / 255.0F;
         RenderSystem.clearColor(field_4034, field_4033, field_4032, 0.0F);
      }
   }

   @Inject(method = "applyFog", at = @At("TAIL"))
   private static void bonfie$waterVisibility(class_4184 camera, class_4596 type, float viewDistance, boolean thickFog, float tickDelta, CallbackInfo ci) {
      if (EN.submergedInMud(camera) && !bonfie$keepSpecialFog(camera)) {
         RenderSystem.setShaderFogColor(field_4034, field_4033, field_4032);
         RenderSystem.setShaderFogStart(0.0F);
         RenderSystem.setShaderFogEnd(Math.min(viewDistance, 4.5F));
         RenderSystem.setShaderFogShape(class_6854.field_36350);
      } else {
         EP var6 = EN.submergedFamily(camera);
         if (var6 != null && !bonfie$keepSpecialFog(camera)) {
            RenderSystem.setShaderFogColor(field_4034, field_4033, field_4032);
            RenderSystem.setShaderFogStart(-4.0F);
            RenderSystem.setShaderFogEnd(Math.min(viewDistance, var6.hot() ? 18.0F : 32.0F));
            RenderSystem.setShaderFogShape(class_6854.field_36350);
         }
      }
   }
}
