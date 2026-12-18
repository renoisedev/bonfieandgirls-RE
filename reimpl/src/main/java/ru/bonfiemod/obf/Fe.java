package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Map;
import java.util.Set;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import ru.bonfiemod.chatter.SpeechPriority;
import net.minecraft.class_1657;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.co;

public final class Fe {
   public static final Map<String, Integer> VARIANTS = Map.ofEntries(
      Map.entry("invite", 8),
      Map.entry("invite_hard", 4),
      Map.entry("streak", 8),
      Map.entry("miss", 10),
      Map.entry("broke", 6),
      Map.entry("wrong", 8),
      Map.entry("early", 6),
      Map.entry("win", 8),
      Map.entry("flawless", 5),
      Map.entry("lose", 8),
      Map.entry("quit", 6)
   );
   public static final Map<String, Integer> GIRL_VARIANTS = Map.ofEntries(
      Map.entry("invite", 3),
      Map.entry("invite_hard", 2),
      Map.entry("streak", 3),
      Map.entry("miss", 4),
      Map.entry("broke", 3),
      Map.entry("wrong", 3),
      Map.entry("early", 3),
      Map.entry("win", 3),
      Map.entry("flawless", 2),
      Map.entry("lose", 3),
      Map.entry("quit", 2)
   );
   public static final Set<String> GIRLS = Set.of(
      "bonfie",
      "chiku",
      "fexa",
      "frenni",
      "marie",
      "elora",
      "lucia",
      "rubie",
      "goldie",
      "malo",
      "renamon",
      "roxy",
      "miko",
      "nile",
      "sammy",
      "poppi",
      "celestia",
      "ballora",
      "ffreddy",
      "ffoxy",
      "lolbit",
      "tangle",
      "ankha",
      "vilma",
      "eliza",
      "enni",
      "fluttershy",
      "rorre",
      "tsira",
      "ari",
      "siera",
      "nyx",
      "skelliga",
      "kaboom"
   );

   public static String[] pool(String string, String string2) {
        boolean bl = !"bonfie".equals(string);
        int n = (bl ? GIRL_VARIANTS : VARIANTS).getOrDefault(string2, 0);
        Object object = bl ? ("bonfie.pattycake." + ((String)string) + ".") : "bonfie.pattycake.";
        String[] stringArray = new String[n];
        for (int i = 0; i < n; ++i) {
            stringArray[i] = (((String)object) + (string2) + "." + (i + 1));
        }
        return stringArray;
    }

   Fe() {
   }

   public static boolean say(GirlEntity girl, class_3222 player, String event) {
      String[] var3 = pool(girl.girlAssetId(), event);
      if (var3.length == 0) {
         return false;
      } else {
         String var4 = co.pick(girl, "pattycake." + (event), var3);
         return var4 == null
            ? false
            : co.say(
               girl,
               player,
               class_2561.method_43471(var4),
               SpeechPriority.REACTION,
               "pattycake." + (event)
            );
      }
   }
}
