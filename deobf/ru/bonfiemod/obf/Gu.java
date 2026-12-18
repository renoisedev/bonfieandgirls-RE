package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_3222;

public final class Gu {
   private static final int TAIL_TICKS = 40;
   private static final Map<UUID, Long> UNTIL = new HashMap<>();

   public static boolean watching(class_3222 player) {
      if (player.method_5682() == null) {
         return false;
      } else {
         Long var1 = UNTIL.get(player.method_5667());
         if (var1 == null) {
            return false;
         } else if (player.method_5682().method_3780() <= var1) {
            return true;
         } else {
            UNTIL.remove(player.method_5667());
            return false;
         }
      }
   }

   public static void begin(class_3222 player, int duration) {
      if (player.method_5682() != null) {
         long var2 = (long)player.method_5682().method_3780() + duration + 40L;
         UNTIL.merge(player.method_5667(), var2, Math::max);
      }
   }

   public static void end(class_3222 player) {
      UNTIL.remove(player.method_5667());
   }

   private Gu() {
   }
}
