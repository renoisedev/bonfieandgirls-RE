package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_3222;

public final class cj {
   private static final Map<UUID, Integer> BEAT_UNTIL = new HashMap<>();
   private static final Map<UUID, Integer> HOLD_UNTIL = new HashMap<>();
   private static final int BEAT_GRACE = 60;

   public static void hold(class_3222 player, int ticks) {
      if (player.method_5682() != null) {
         int var2 = player.method_5682().method_3780() + Math.max(0, ticks);
         Integer var3 = HOLD_UNTIL.get(player.method_5667());
         if (var3 == null || var3 < var2) {
            HOLD_UNTIL.put(player.method_5667(), var2);
         }
      }
   }

   public static void beat(class_3222 player) {
      if (player.method_5682() != null) {
         BEAT_UNTIL.put(player.method_5667(), player.method_5682().method_3780() + 60);
      }
   }

   private static boolean alive(Map<UUID, Integer> map, UUID id, int now) {
      Integer var3 = (Integer)map.get(id);
      if (var3 == null) {
         return false;
      } else if (now >= var3) {
         map.remove(id);
         return false;
      } else {
         return true;
      }
   }

   public static boolean isBusy(class_3222 player) {
      if (player.method_5682() == null) {
         return false;
      } else {
         int var1 = player.method_5682().method_3780();
         return alive(BEAT_UNTIL, player.method_5667(), var1) || alive(HOLD_UNTIL, player.method_5667(), var1);
      }
   }

   private cj() {
   }

   public static void release(class_3222 player) {
      HOLD_UNTIL.remove(player.method_5667());
   }

   public static void free(class_3222 player) {
      BEAT_UNTIL.remove(player.method_5667());
   }
}
