package ru.bonfiemod.obf;

import java.util.Objects;

public final class Fc {
   public static final int KNEEL_TICKS = 20;
   public static final int RISE_TICKS = 22;

   public static double distancePx(String girl) {
      return switch (girl) {
         case "bonfie" -> 16.0;
         case "bonfie_overhaul" -> 15.0;
         case "chiku" -> 15.0;
         case "elora" -> 16.0;
         case "fexa" -> 15.0;
         case "frenni" -> 16.0;
         case "goldie" -> 17.0;
         case "lucia" -> 16.0;
         case "malo" -> 15.0;
         case "marie" -> 15.0;
         case "miko" -> 16.0;
         case "nile" -> 15.0;
         case "poppi" -> 15.0;
         case "renamon" -> 15.0;
         case "roxy" -> 16.0;
         case "rubie" -> 15.0;
         case "sammy" -> 15.0;
         case "ari" -> 16.0;
         case "siera" -> 16.0;
         default -> {
            String var3 = zn.fallback(girl);
            yield Objects.equals(var3, girl) ? 16.0 : distancePx(var3);
         }
      };
   }

   private Fc() {
   }
}
