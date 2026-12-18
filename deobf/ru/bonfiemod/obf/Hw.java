package ru.bonfiemod.obf;

import java.util.function.BooleanSupplier;
import net.minecraft.class_1657;
import net.minecraft.class_3222;

public final class Hw {
   private static final float HASTE_PER_LEVEL = 0.2F;
   private static BooleanSupplier clientRing = () -> false;

   private static boolean wearsRing(class_1657 player) {
      return player.method_37908().field_9236 ? clientRing.getAsBoolean() : player instanceof class_3222 var1 && Hy.hasRing(var1);
   }

   public static float diggingMultiplier(class_1657 player) {
      if (!wearsRing(player)) {
         return 1.0F;
      } else {
         float var1 = 1.4F;
         return var1 * var1;
      }
   }

   private Hw() {
   }

   public static void setClientProbe(BooleanSupplier probe) {
      clientRing = probe == null ? () -> false : probe;
   }
}
