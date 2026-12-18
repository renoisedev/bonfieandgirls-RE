package ru.bonfiemod.obf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.class_2477;
import ru.bonfiemod.obf.GirlEntity;

public final class ao {
   static final int MAX_INDEX = 40;
   static final Map<String, List<String>> CACHE = new ConcurrentHashMap<>();
   public static final int COUNT = 5;
   static final String[] FAMILIES = new String[]{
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

   ao() {
   }

   public static String forGirl(GirlEntity girl) {
      List<java.lang.String> var1 = CACHE.computeIfAbsent(girl.girlAssetId(), ao::collect);
      if (var1.isEmpty()) {
         return "";
      } else {
         ArrayList<java.lang.String> var2 = new ArrayList(var1);
         Collections.shuffle(var2, (Random)ThreadLocalRandom.current());
         List var6 = var2.subList(0, Math.min(5, var2.size()));
         StringBuilder var3 = new StringBuilder(
            "How you really talk — a few of your own lines from other moments. They show your voice: rhythm, wording, humour. Never quote them, never reuse their topics, and still answer in the player's language:"
         );

         for (String var5 : (Iterable<String>)(var6)) {
            var3.append("\n- ").append(var5);
         }

         return var3.toString();
      }
   }

   static List<String> collect(String string) {
        class_2477 class_24772 = class_2477.method_10517();
        ArrayList<String> arrayList = new ArrayList<String>();
        for (String string2 : FAMILIES) {
            for (int i = 0; i < 40; ++i) {
                String string3;
                String callSite = (((String)string2) + (string) + "." + (i));
                if (!class_24772.method_4678((String)((Object)callSite)) || (string3 = class_24772.method_48307((String)((Object)callSite)).trim()).isEmpty() || string3.contains("%") || string3.length() > 200) continue;
                arrayList.add(string3);
            }
        }
        return List.copyOf(arrayList);
    }
}
