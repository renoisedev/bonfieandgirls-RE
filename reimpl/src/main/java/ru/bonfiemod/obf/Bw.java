package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Map;
import net.minecraft.class_2561;
import net.minecraft.class_3222;
import ru.bonfiemod.chatter.SpeechPriority;
import net.minecraft.class_1657;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.co;

public final class Bw {
   public static final Map<String, Integer> VARIANTS = Map.ofEntries(
      Map.entry("invite", 8),
      Map.entry("invite_hard", 4),
      Map.entry("round_player", 8),
      Map.entry("round_player_again", 5),
      Map.entry("round_girl", 8),
      Map.entry("round_girl_again", 5),
      Map.entry("round_draw", 6),
      Map.entry("early", 6),
      Map.entry("late", 6),
      Map.entry("player_win", 6),
      Map.entry("player_flawless", 4),
      Map.entry("draw", 5),
      Map.entry("girl_win", 6),
      Map.entry("quit", 5)
   );
   public static final Map<String, Integer> GIRL_VARIANTS = Map.ofEntries(
      Map.entry("invite", 3),
      Map.entry("invite_hard", 2),
      Map.entry("round_player", 3),
      Map.entry("round_player_again", 2),
      Map.entry("round_girl", 3),
      Map.entry("round_girl_again", 2),
      Map.entry("round_draw", 3),
      Map.entry("early", 2),
      Map.entry("late", 2),
      Map.entry("player_win", 3),
      Map.entry("player_flawless", 2),
      Map.entry("draw", 2),
      Map.entry("girl_win", 3),
      Map.entry("quit", 2)
   );

   public static String[] pool(String string, String string2) {
        boolean bl = !"bonfie".equals(string);
        int n = (bl ? GIRL_VARIANTS : VARIANTS).getOrDefault(string2, 0);
        Object object = bl ? ("bonfie.hand_rps." + ((String)string) + ".") : "bonfie.hand_rps.";
        String[] stringArray = new String[n];
        for (int i = 0; i < n; ++i) {
            stringArray[i] = (((String)object) + (string2) + "." + (i + 1));
        }
        return stringArray;
    }

   public static boolean say(GirlEntity girl, class_3222 player, String event) {
      String[] var3 = pool(girl.girlAssetId(), event);
      if (var3.length == 0) {
         return false;
      } else {
         String var4 = co.pick(girl, "hand_rps." + (event), var3);
         return var4 == null
            ? false
            : co.say(
               girl,
               player,
               class_2561.method_43471(var4),
               SpeechPriority.REACTION,
               "hand_rps." + (event)
            );
      }
   }

   Bw() {
   }
}
