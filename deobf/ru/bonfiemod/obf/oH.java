package ru.bonfiemod.obf;

import com.mojang.blaze3d.systems.RenderSystem;
import net.fabricmc.api.EnvType;
import net.fabricmc.api.Environment;
import net.minecraft.class_276;
import net.minecraft.class_279;
import net.minecraft.class_283;
import net.minecraft.class_284;
import net.minecraft.class_2960;
import net.minecraft.class_310;
import org.slf4j.LoggerFactory;
import ru.bonfiemod.client.mixin.PostEffectProcessorAccessor;

@Environment(EnvType.CLIENT)
public final class oH {
   private static final class_2960 CHAIN = new class_2960("bonfie", "shaders/post/dismantle_grade.json");
   private static int height = -1;
   private static class_279 processor;
   private static int width = -1;
   private static boolean failed;

   public static void close() {
      if (processor != null) {
         processor.close();
      }

      processor = null;
      failed = false;
      height = -1;
      width = -1;
   }

   private oH() {
   }

   private static class_279 processor(class_310 client) {
      if (processor == null && !failed) {
         try {
            processor = new class_279(client.method_1531(), client.method_1478(), client.method_1522(), CHAIN);
            height = -1;
            width = -1;
         } catch (Exception var2) {
            failed = true;
            LoggerFactory.getLogger("bonfie").warn("Обесцвечивание разборки не загрузилось, катсцена идёт без него", var2);
         }

         return processor;
      } else {
         return processor;
      }
   }

   public static void render(float tickDelta, float saturation) {
      if (!oQ.shaderPackActive()) {
         class_310 var2 = class_310.method_1551();
         class_279 var3 = processor(var2);
         if (var3 != null) {
            class_276 var4 = var2.method_1522();
            if (var4.field_1482 != width || var4.field_1481 != height) {
               width = var4.field_1482;
               height = var4.field_1481;
               var3.method_1259(width, height);
            }

            for (class_283 var6 : ((PostEffectProcessorAccessor)var3).bonfie$passes()) {
               class_284 var7 = var6.method_1295().method_1271("Saturation");
               if (var7 != null) {
                  var7.method_1251(Math.max(0.0F, Math.min(1.0F, saturation)));
               }
            }

            var3.method_1258(tickDelta);
            var4.method_1235(false);
            RenderSystem.enableDepthTest();
         }
      }
   }
}
