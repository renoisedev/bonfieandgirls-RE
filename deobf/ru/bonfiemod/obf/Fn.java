package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.EnumMap;
import java.util.List;
import java.util.Map.Entry;
import ru.bonfiemod.profile.PlayerAction;

public final class Fn {
   private static final int WINDOW = 20;
   private static final int MIN_OCCURRENCES = 2;
   private static final double THRESHOLD = 0.7;
   private static final int MAX_PATTERN = 3;

   public static Fm predict(Fl log) {
      List var1 = log.recent(20);
      if (var1.size() < 3) {
         return null;
      } else {
         for (int var2 = 3; var2 >= 1; var2--) {
            if (var1.size() > var2) {
               Fm var3 = predictForLength(var1, var2);
               if (var3 != null) {
                  return var3;
               }
            }
         }

         return null;
      }
   }

   public static String promptLine(Fm prediction) {
      return prediction == null
         ? ""
         : StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001\u0002","You have a hunch he is about to: "," (just a guess from his habits — you may hint at it with a question, never state it as fact, and drop it if he is doing something else).">(
            prediction.action().getId()
         );
   }

   private Fn() {
   }

   private static Fm predictForLength(List<Fk> window, int len) {
      int var2 = window.size();
      EnumMap var3 = new EnumMap<>(PlayerAction.class);
      int var4 = 0;

      for (int var5 = 0; var5 + len < var2; var5++) {
         boolean var6 = true;

         for (int var7 = 0; var7 < len; var7++) {
            if (((Fk)window.get(var5 + var7)).action() != ((Fk)window.get(var2 - len + var7)).action()) {
               var6 = false;
               break;
            }
         }

         if (var6) {
            var4++;
            var3.merge(((Fk)window.get(var5 + len)).action(), 1, Integer::sum);
         }
      }

      if (var4 < 2) {
         return null;
      } else {
         PlayerAction var9 = null;
         int var10 = 0;

         for (Entry var8 : var3.entrySet()) {
            if ((Integer)var8.getValue() > var10) {
               var10 = (Integer)var8.getValue();
               var9 = (PlayerAction)var8.getKey();
            }
         }

         if (var9 == null) {
            return null;
         } else {
            double var12 = (double)var10 / var4;
            return var12 > 0.7 ? new Fm(var9, var12) : null;
         }
      }
   }
}
