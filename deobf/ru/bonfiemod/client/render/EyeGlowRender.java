package ru.bonfiemod.client.render;

import java.lang.reflect.Method;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.function.BooleanSupplier;
import net.minecraft.class_3532;
import ru.bonfiemod.client.render.face.FaceAnimator;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.oQ;
import ru.bonfiemod.obf.zT;

public final class EyeGlowRender {
   private static final Map<GirlEntity, EyeGlowRender.State> STATES = new WeakHashMap<>();
   private static BooleanSupplier optifineShaders;

   private EyeGlowRender() {
   }

   public static float strength(GirlEntity girl, float partialTick) {
      if (zT.enabled(girl) && !shaderPackActive()) {
         EyeGlowRender.State var2 = STATES.computeIfAbsent(girl, unused -> new EyeGlowRender.State());
         float var3 = girl.field_6012 + partialTick;
         float var4 = zT.strength(FaceAnimator.of(girl).shownEmotion(), girl.getFacePower(), girl.getBlushLevel(), 1.0F, 100, 0.0F);
         float var5 = Float.isNaN(var2.time) ? 0.0F : class_3532.method_15363(var3 - var2.time, 0.0F, 10.0F);
         var2.emotional = Float.isNaN(var2.time) ? var4 : class_3532.method_16439(1.0F - (float)Math.exp(-var5 / 4.0F), var2.emotional, var4);
         var2.time = var3;
         float var6 = zT.damageMultiplier(
            girl.method_6032() / Math.max(1.0F, girl.method_6063()), girl.getDurability(), Math.max(0.0F, girl.field_6235 - partialTick)
         );
         return var2.emotional * var6;
      } else {
         return 0.0F;
      }
   }

   public static boolean shaderPackActive() {
      if (oQ.shaderPackActive()) {
         return true;
      } else {
         if (optifineShaders == null) {
            try {
               Method var0 = Class.forName("net.optifine.Config").getMethod("isShaders");
               optifineShaders = () -> {
                  try {
                     return Boolean.TRUE.equals(var0.invoke(null));
                  } catch (RuntimeException | ReflectiveOperationException var2) {
                     return false;
                  }
               };
            } catch (LinkageError | ReflectiveOperationException var1) {
               optifineShaders = () -> false;
            }
         }

         return optifineShaders.getAsBoolean();
      }
   }

   private static final class State {
      float time = Float.NaN;
      float emotional;
   }
}
