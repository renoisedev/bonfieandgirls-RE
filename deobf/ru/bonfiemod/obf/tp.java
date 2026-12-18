package ru.bonfiemod.obf;

public final class tp {
   private static final float[] KNEEL_UP = new float[]{
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      0.952F,
      0.884F,
      0.816F,
      0.748F,
      0.681F,
      0.614F,
      0.545F,
      0.477F,
      0.408F,
      0.345F,
      0.285F,
      0.228F,
      0.175F,
      0.126F,
      0.087F,
      0.059F,
      0.033F,
      0.014F,
      0.005F,
      0.003F,
      0.002F,
      0.0F
   };
   private static final float[] KNEEL_DOWN = new float[]{
      0.0F,
      0.002F,
      0.003F,
      0.005F,
      0.021F,
      0.052F,
      0.087F,
      0.128F,
      0.177F,
      0.228F,
      0.285F,
      0.345F,
      0.408F,
      0.477F,
      0.545F,
      0.614F,
      0.681F,
      0.748F,
      0.816F,
      0.884F,
      0.952F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F,
      1.0F
   };
   public static final int MOP_HARD_TICKS = 167;
   public static final int MOP_UP_TICKS = 49;
   public static final int MOP_DOWN_TICKS = 155;

   private tp() {
   }

   public static float crawlBlocksPerSecond(String girl) {
      return switch (girl) {
         case "ari" -> 0.5582F;
         case "siera" -> 0.506F;
         case "bonfie_overhaul" -> 0.5534F;
         case "chiku" -> 0.4515F;
         case "elora" -> 0.449F;
         case "fexa" -> 0.4491F;
         case "frenni" -> 0.4491F;
         case "goldie" -> 0.4491F;
         case "lucia" -> 0.4491F;
         case "malo" -> 0.427F;
         case "marie" -> 0.5417F;
         case "miko" -> 0.4428F;
         case "nile" -> 0.4935F;
         case "poppi" -> 0.4829F;
         case "renamon" -> 0.5293F;
         case "roxy" -> 0.4437F;
         case "rubie" -> 0.4264F;
         case "sammy" -> 0.536F;
         default -> 0.4491F;
      };
   }

   public static float kneelDown(float ticks) {
      return sample(KNEEL_DOWN, ticks);
   }

   public static float mopLift(String girl) {
      return switch (girl) {
         case "ari" -> 0.0F;
         case "siera" -> 0.0F;
         case "bonfie" -> 0.0322F;
         case "bonfie_overhaul" -> 0.0468F;
         case "chiku" -> 0.034F;
         case "elora" -> 0.039F;
         case "fexa" -> 0.039F;
         case "frenni" -> 0.0322F;
         case "goldie" -> 0.0322F;
         case "lucia" -> 0.039F;
         case "malo" -> 0.0444F;
         case "marie" -> 0.0445F;
         case "miko" -> 0.0331F;
         case "nile" -> 0.1545F;
         case "poppi" -> -0.0014F;
         case "renamon" -> 0.0445F;
         case "roxy" -> 0.039F;
         case "rubie" -> 0.2337F;
         case "sammy" -> 0.0097F;
         default -> 0.0322F;
      };
   }

   private static float sample(float[] v, float t) {
      if (t <= 0.0F) {
         return v[0];
      } else {
         int var2 = (int)t;
         if (var2 >= v.length - 1) {
            return v[v.length - 1];
         } else {
            float var3 = t - var2;
            return v[var2] + (v[var2 + 1] - v[var2]) * var3;
         }
      }
   }

   public static String mopRig(String girl) {
      return switch (girl) {
         case "ari" -> "ari";
         case "siera" -> "siera";
         case "bonfie_overhaul" -> "bonfie_overhaul";
         case "marie" -> "marie";
         case "nile" -> "nile";
         case "renamon" -> "renamon";
         case "sammy" -> "sammy";
         default -> "bonfie";
      };
   }

   public static float kneelUp(float ticks) {
      return sample(KNEEL_UP, ticks);
   }
}
