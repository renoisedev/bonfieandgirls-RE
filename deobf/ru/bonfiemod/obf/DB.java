package ru.bonfiemod.obf;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import net.minecraft.class_1799;
import net.minecraft.class_3222;
import ru.bonfiemod.minigame.StakeItem;

public final class DB {
   private static final Map<UUID, StakeItem> BETS = new HashMap<>();

   public static void forgetPlayer(UUID player) {
      BETS.remove(player);
   }

   public static void set(class_3222 player, StakeItem item) {
      if (item == null) {
         BETS.remove(player.method_5667());
      } else {
         BETS.put(player.method_5667(), item);
      }
   }

   public static StakeItem get(class_3222 player) {
      return BETS.get(player.method_5667());
   }

   public static void take(class_3222 player, StakeItem stake, int amount) {
      int var3 = amount;

      for (int var4 = 0; var4 < player.method_31548().method_5439() && var3 > 0; var4++) {
         class_1799 var5 = player.method_31548().method_5438(var4);
         if (var5.method_31574(stake.getItem())) {
            int var6 = Math.min(var3, var5.method_7947());
            var5.method_7934(var6);
            var3 -= var6;
         }
      }
   }

   public static int count(class_3222 player, StakeItem stake) {
      int var2 = 0;

      for (int var3 = 0; var3 < player.method_31548().method_5439(); var3++) {
         class_1799 var4 = player.method_31548().method_5438(var3);
         if (var4.method_31574(stake.getItem())) {
            var2 += var4.method_7947();
         }
      }

      return var2;
   }

   private DB() {
   }

   public static void give(class_3222 player, StakeItem stake, int amount) {
      int var3 = amount;

      while (var3 > 0) {
         class_1799 var4 = new class_1799(stake.getItem());
         int var5 = Math.min(var3, var4.method_7914());
         var4.method_7939(var5);
         var3 -= var5;
         if (!player.method_31548().method_7394(var4)) {
            player.method_7328(var4, false);
         }
      }
   }

   public static StakeItem claim(class_3222 player) {
      return BETS.remove(player.method_5667());
   }
}
