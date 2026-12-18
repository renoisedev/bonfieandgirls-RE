package ru.bonfiemod.obf;

import com.mojang.blaze3d.platform.GlStateManager;
import com.mojang.blaze3d.systems.RenderSystem;
import java.lang.reflect.Method;
import java.util.function.BooleanSupplier;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_276;
import net.minecraft.class_279;
import net.minecraft.class_283;
import net.minecraft.class_284;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.lwjgl.opengl.GL11;
import org.slf4j.LoggerFactory;
import ru.bonfiemod.client.mixin.PostEffectProcessorAccessor;

@Environment(EnvType.CLIENT)
public final class oQ {
   private static final class_2960 CHAIN = new class_2960("bonfie", "shaders/post/scene_focus.json");
   private static int width = -1;
   private static boolean failed;
   private static boolean depthBroken;
   private static class_279 processor;
   private static boolean captured;
   private static BooleanSupplier irisCheck;
   private static int height = -1;

   public static void render(float tickDelta, double focus, boolean all, int strength) {
      class_310 var5 = class_310.method_1551();
      class_279 var6 = processor(var5);
      if (var6 != null && captured) {
         captured = false;
         class_276 var7 = var5.method_1522();
         resize(var6, var7);

         for (class_283 var9 : ((PostEffectProcessorAccessor)var6).bonfie$passes()) {
            set(var9, "FocusFar", (float)focus + 1.0F);
            set(var9, "FocusNear", (float)Math.max(0.3, focus - 2.2));
            set(var9, "Far", var5.field_1773.method_32796());
            set(var9, "Radius", Math.max(2.0F, Math.max(8.0F, height / 60.0F) * strength / 100.0F));
            set(var9, "Everything", all ? 0.6F : 0.0F);
         }

         var6.method_1258(tickDelta);
         var7.method_1235(false);
         RenderSystem.enableDepthTest();
      }
   }

   private static void resize(class_279 fx, class_276 main) {
      if (main.field_1482 != width || main.field_1481 != height) {
         width = main.field_1482;
         height = main.field_1481;
         fx.method_1259(width, height);
      }
   }

   private oQ() {
   }

   private static class_279 processor(class_310 client) {
      if (processor == null && !failed) {
         try {
            processor = new class_279(client.method_1531(), client.method_1478(), client.method_1522(), CHAIN);
            height = -1;
            width = -1;
         } catch (Exception var2) {
            failed = true;
            LoggerFactory.getLogger("bonfie").warn("Размытие сцены не загрузилось, сцена идёт без него", var2);
         }

         return processor;
      } else {
         return processor;
      }
   }

   public static void close() {
      if (processor != null) {
         processor.close();
      }

      processor = null;
      failed = false;
      depthBroken = false;
      captured = false;
      height = -1;
      width = -1;
   }

   private static void set(class_283 pass, String name, float value) {
      class_284 var3 = pass.method_1295().method_1271(name);
      if (var3 != null) {
         var3.method_1251(value);
      }
   }

   public static void captureDepth() {
      if (!depthBroken) {
         class_310 var0 = class_310.method_1551();
         int var1 = GL11.glGetInteger(36006);
         int var2 = GL11.glGetInteger(36010);
         int[] var3 = new int[4];
         GL11.glGetIntegerv(2978, var3);

         try {
            class_279 var4 = processor(var0);
            if (var4 == null) {
               return;
            }

            class_276 var5 = var0.method_1522();
            resize(var4, var5);
            class_276 var6 = var4.method_1264("depthcopy");
            if (var6 == null) {
               return;
            }

            int var7 = 0;

            while (var7 < 32 && GL11.glGetError() != 0) {
               var7++;
            }

            var6.method_29329(var5);
            var7 = GL11.glGetError();
            if (var7 == 0) {
               captured = true;
               return;
            }

            depthBroken = true;
            captured = false;
            LoggerFactory.getLogger("bonfie").warn("Размытие сцены выключено: глубину кадра не скопировать (GL 0x{})", Integer.toHexString(var7));
         } finally {
            GlStateManager._glBindFramebuffer(36008, var2);
            GlStateManager._glBindFramebuffer(36009, var1);
            RenderSystem.viewport(var3[0], var3[1], var3[2], var3[3]);
         }
      }
   }

   public static boolean shaderPackActive() {
      if (irisCheck == null) {
         try {
            Class var0 = Class.forName("net.irisshaders.iris.api.v0.IrisApi");
            Object var1 = var0.getMethod("getInstance").invoke(null);
            Method var2 = var0.getMethod("isShaderPackInUse");
            irisCheck = () -> {
               try {
                  return (Boolean)var2.invoke(var1);
               } catch (ReflectiveOperationException var3x) {
                  return false;
               }
            };
         } catch (LinkageError | ReflectiveOperationException var3) {
            irisCheck = () -> false;
         }
      }

      return irisCheck.getAsBoolean();
   }
}
