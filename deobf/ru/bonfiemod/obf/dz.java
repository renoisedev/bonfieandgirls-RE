package ru.bonfiemod.obf;

import net.minecraft.class_1109;
import net.minecraft.class_2398;
import net.minecraft.class_310;
import net.minecraft.class_3417;
import net.minecraft.class_5819;

public final class dz {
   private static final int TOTEM_TICKS = 60;
   private static int left;

   public static void begin() {
      left = 60;
      class_310 var0 = class_310.method_1551();
      if (var0.method_1483() != null) {
         var0.method_1483().method_4873(class_1109.method_4757(class_3417.field_15195, 0.68F, 1.15F));
         var0.method_1483().method_4873(class_1109.method_4757(class_3417.field_15195, 0.92F, 0.85F));
         var0.method_1483().method_4873(class_1109.method_4757(class_3417.field_14709, 0.55F, 0.7F));
      }
   }

   public static void tick() {
      if (left > 0) {
         left--;
         class_310 var0 = class_310.method_1551();
         if (var0.field_1724 != null && var0.field_1687 != null) {
            class_5819 var1 = var0.field_1687.field_9229;
            double var2 = var0.field_1724.method_23317();
            double var4 = var0.field_1724.method_23323(0.5);
            double var6 = var0.field_1724.method_23321();

            for (int var8 = 0; var8 < 10; var8++) {
               var0.field_1687
                  .method_8406(
                     class_2398.field_11220,
                     var2 + (var1.method_43058() - 0.5) * 1.6,
                     var4 + var1.method_43058() * 1.8,
                     var6 + (var1.method_43058() - 0.5) * 1.6,
                     (var1.method_43058() - 0.5) * 0.4,
                     var1.method_43058() * 0.35,
                     (var1.method_43058() - 0.5) * 0.4
                  );
            }
         }
      }
   }

   private dz() {
   }
}
