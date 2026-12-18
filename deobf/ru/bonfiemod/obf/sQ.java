package ru.bonfiemod.obf;

import net.minecraft.class_1293;
import net.minecraft.class_1309;

public final class sQ {
   private static final float HASTE_PER_LEVEL = 0.2F;
   private static final float RESIST_PER_LEVEL = 0.2F;

   private static int level(class_1309 entity) {
      class_1293 var1 = entity.method_6112(sS.MECHANICAL_INTERVENTION);
      return var1 == null ? 0 : var1.method_5578() + 1;
   }

   public static float diggingMultiplier(class_1309 entity) {
      int var1 = level(entity);
      if (var1 <= 0) {
         return 1.0F;
      } else {
         float var2 = 1.0F + 0.2F * var1;
         return var2 * var2;
      }
   }

   private sQ() {
   }

   public static float resistDamage(class_1309 entity, float amount) {
      int var2 = level(entity);
      if (var2 <= 0) {
         return amount;
      } else {
         float var3 = Math.max(0.0F, 1.0F - 0.2F * var2);
         return amount * var3;
      }
   }
}
