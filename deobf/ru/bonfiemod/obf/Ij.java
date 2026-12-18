package ru.bonfiemod.obf;

import net.minecraft.class_1293;
import net.minecraft.class_1294;
import net.minecraft.class_2246;
import net.minecraft.class_2398;
import net.minecraft.class_3218;
import net.minecraft.class_3222;
import net.minecraft.class_2338.class_2339;

public final class Ij {
   public static final double RADIUS = 14.0;

   private static boolean standing(class_3218 world, int x, int ground, int z) {
      class_2339 var4 = new class_2339();

      for (int var5 = ground - 3; var5 <= ground + 6; var5++) {
         if (world.method_8320(var4.method_10103(x, var5, z)).method_27852(class_2246.field_10126)) {
            return true;
         }
      }

      return false;
   }

   private Ij() {
   }

   static void tick(class_3218 world) {
      if (world.method_14178().method_12129() instanceof Ju var1) {
         Kd var12 = var1.terrain();

         for (JS var4 : var12.layout.sacredTrees) {
            if (world.method_8393(var4.x() >> 4, var4.z() >> 4)) {
               int var5 = var12.at(var4.x(), var4.z()).ground;
               if (standing(world, var4.x(), var5, var4.z())) {
                  for (class_3222 var7 : world.method_18456()) {
                     double var8 = var7.method_23317() - (var4.x() + 0.5);
                     double var10 = var7.method_23321() - (var4.z() + 0.5);
                     if (!(var8 * var8 + var10 * var10 > 196.0) && !(Math.abs(var7.method_23318() - var5) > 28.0)) {
                        var7.method_6092(new class_1293(class_1294.field_5924, 100, 0, true, true, true));
                        var7.method_6092(new class_1293(class_1294.field_5922, 1, 0, true, false, false));
                        world.method_14199(class_2398.field_11211, var7.method_23317(), var7.method_23318() + 1.2, var7.method_23321(), 2, 0.4, 0.5, 0.4, 0.0);
                     }
                  }
               }
            }
         }
      }
   }
}
