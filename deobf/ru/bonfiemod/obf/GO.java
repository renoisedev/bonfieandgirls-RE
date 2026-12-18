package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;

public final class GO {
   public static final String GIRL_CLIP = "prelude_take_hand";
   public static final int LENGTH_TICKS = 112;

   public static double distance(String girlId) {
      return switch (girlId) {
         case "bonfie" -> 0.7076;
         case "rubie" -> 0.8798;
         case "marie" -> 0.8095;
         case "elora" -> 0.6982;
         case "frenni" -> 0.7644;
         case "bonfie_overhaul" -> 0.8374;
         default -> 1.2;
      };
   }

   public static String playerClip(String girlId) {
      return StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","prelude_take_hand_">(girlId);
   }

   private GO() {
   }
}
