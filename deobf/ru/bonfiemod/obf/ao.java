package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_2477;

public final class ao {
   private static final int MAX_INDEX = 40;
   private static final Map<String, List<String>> CACHE = new ConcurrentHashMap<>();
   public static final int COUNT = 5;
   private static final String[] FAMILIES = new String[]{
      "bonfie.ride.story.",
      "bonfie.night.wake.",
      "bonfie.sleep.invite.",
      "bonfie.sleep.settle.",
      "bonfie.durability.pain.",
      "bonfie.room.kitchen.",
      "bonfie.room.bedroom.",
      "bonfie.room.library.",
      "bonfie.room.living.",
      "bonfie.room.garden.",
      "bonfie.room.workshop.",
      "bonfie.room.warehouse.",
      "bonfie.room.smeltery.",
      "bonfie.room.farm."
   };

   private ao() {
   }

   public static String forGirl(GirlEntity girl) {
      List var1 = CACHE.computeIfAbsent(girl.girlAssetId(), ao::collect);
      if (var1.isEmpty()) {
         return "";
      } else {
         ArrayList var2 = new ArrayList(var1);
         Collections.shuffle(var2, (Random)ThreadLocalRandom.current());
         List var6 = var2.subList(0, Math.min(5, var2.size()));
         StringBuilder var3 = new StringBuilder(
            "How you really talk — a few of your own lines from other moments. They show your voice: rhythm, wording, humour. Never quote them, never reuse their topics, and still answer in the player's language:"
         );

         for (String var5 : var6) {
            var3.append("\n- ").append(var5);
         }

         return var3.toString();
      }
   }

   private static List<String> collect(String girlId) {
      class_2477 var1 = class_2477.method_10517();
      ArrayList var2 = new ArrayList();

      for (String var6 : FAMILIES) {
         for (int var7 = 0; var7 < 40; var7++) {
            String var8 = var6 + girlId + var7;
            if (var1.method_4678(var8)) {
               String var9 = var1.method_48307(var8).trim();
               if (!var9.isEmpty() && !var9.contains("%") && var9.length() <= 200) {
                  var2.add(var9);
               }
            }
         }
      }

      return List.copyOf(var2);
   }
}
