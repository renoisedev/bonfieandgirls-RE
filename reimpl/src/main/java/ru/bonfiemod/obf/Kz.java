package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.class_2246;
import net.minecraft.class_2248;
import net.minecraft.class_2338;
import net.minecraft.class_2465;
import net.minecraft.class_2680;
import net.minecraft.class_5281;
import net.minecraft.class_2338.class_2339;
import net.minecraft.class_2350.class_2351;

public final class Kz {
   static Map<class_2248, class_2248> map;

   public static class_2248 of(class_2248 log) {
      class_2248 var1 = table().get(log);
      return var1 == null ? log : var1;
   }

   public static class_2680 of(class_2680 log) {
      class_2248 var1 = table().get(log.method_26204());
      if (var1 == null) {
         return log;
      } else {
         class_2680 var2 = var1.method_9564();
         return log.method_28498(class_2465.field_11459)
            ? (class_2680)var2.method_11657(class_2465.field_11459, (class_2351)log.method_11654(class_2465.field_11459))
            : var2;
      }
   }

   static Map<class_2248, class_2248> table() {
      if (map != null) {
         return map;
      } else {
         HashMap<net.minecraft.class_2248, net.minecraft.class_2248> var0 = new HashMap();
         var0.put(class_2246.field_10431, class_2246.field_10126);
         var0.put(class_2246.field_10511, class_2246.field_10307);
         var0.put(class_2246.field_10037, class_2246.field_10155);
         var0.put(class_2246.field_10010, class_2246.field_10178);
         var0.put(class_2246.field_42729, class_2246.field_42733);
         var0.put(class_2246.field_37545, class_2246.field_37549);
         var0.put(class_2246.field_10306, class_2246.field_10303);
         var0.put(class_2246.field_10533, class_2246.field_9999);
         var0.put(class_2246.field_10519, class_2246.field_10250);
         var0.put(class_2246.field_10366, class_2246.field_10204);
         var0.put(class_2246.field_10436, class_2246.field_10558);
         var0.put(class_2246.field_10244, class_2246.field_10374);
         var0.put(class_2246.field_42732, class_2246.field_42730);
         var0.put(class_2246.field_37548, class_2246.field_37550);
         var0.put(class_2246.field_10254, class_2246.field_10084);
         var0.put(class_2246.field_10622, class_2246.field_10103);

         for (KH var2 : KI.ALL) {
            var0.put(var2.log, var2.wood);
            var0.put(var2.strippedLog, var2.strippedWood);
         }

         map = var0;
         return var0;
      }
   }

   Kz() {
   }

   public static void convert(class_5281 world, class_2338 base, int radius, int height) {
      class_2339 var4 = new class_2339();

      for (int var5 = -radius; var5 <= radius; var5++) {
         for (int var6 = -radius; var6 <= radius; var6++) {
            for (int var7 = -1; var7 <= height; var7++) {
               var4.method_10103(base.method_10263() + var5, base.method_10264() + var7, base.method_10260() + var6);
               class_2680 var8 = world.method_8320(var4);
               class_2248 var9 = table().get(var8.method_26204());
               if (var9 != null) {
                  world.method_8652(var4, of(var8), 2);
               }
            }
         }
      }
   }
}
