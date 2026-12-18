package ru.bonfiemod.client.mixin;

import com.mojang.blaze3d.systems.RenderSystem;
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
import ru.bonfiemod.obf.cI;
import ru.bonfiemod.obf.dC;
import ru.bonfiemod.obf.dH;
import ru.bonfiemod.obf.dr;
import ru.bonfiemod.obf.oP;

@Mixin(class_758.class)
public abstract class TouchModeFogMixin {
   private static final float FOG_RED = 0.72F;
   private static final float FOG_GREEN = 0.4F;
   private static final float FOG_BLUE = 0.55F;
   @Shadow
   private static float field_4034;
   @Shadow
   private static float field_4033;
   @Shadow
   private static float field_4032;

   private static boolean bonfie$touchFog() {
      return dH.isActive() && cI.isTouchFog() || dC.fogActive();
   }

   @Inject(method = "render", at = @At("TAIL"))
   private static void bonfie$touchFogColor(class_4184 camera, float tickDelta, class_638 world, int viewDistance, float skyDarkness, CallbackInfo ci) {
      boolean var6 = dr.fogActive();
      boolean var7 = oP.pinkFog();
      if (var6 || bonfie$touchFog() || var7) {
         field_4034 = var6 ? dr.fogRed() : (var7 ? oP.fogRed() : 0.72F);
         field_4033 = var6 ? dr.fogGreen() : (var7 ? oP.fogGreen() : 0.4F);
         field_4032 = var6 ? dr.fogBlue() : (var7 ? oP.fogBlue() : 0.55F);
         RenderSystem.clearColor(field_4034, field_4033, field_4032, 0.0F);
      }
   }

   @Inject(method = "applyFog", at = @At("TAIL"))
   private static void bonfie$touchFogDistance(class_4184 camera, class_4596 fogType, float viewDistance, boolean thickFog, float tickDelta, CallbackInfo ci) {
      boolean var6 = dr.fogActive();
      boolean var7 = oP.pinkFog();
      if (var6 || var7 || bonfie$touchFog()) {
         boolean var8 = !var7 && dC.fogActive();
         RenderSystem.setShaderFogStart(var6 ? dr.fogStart() : (var7 ? oP.fogStart() : (var8 ? dC.fogStart() : 3.35F)));
         RenderSystem.setShaderFogEnd(var6 ? dr.fogEnd() : (var7 ? oP.fogEnd() : (var8 ? dC.fogEnd() : 5.0F)));
         RenderSystem.setShaderFogShape(class_6854.field_36350);
         RenderSystem.setShaderFogColor(
            var6 ? dr.fogRed() : (var7 ? oP.fogRed() : 0.72F),
            var6 ? dr.fogGreen() : (var7 ? oP.fogGreen() : 0.4F),
            var6 ? dr.fogBlue() : (var7 ? oP.fogBlue() : 0.55F)
         );
      }
   }
}
