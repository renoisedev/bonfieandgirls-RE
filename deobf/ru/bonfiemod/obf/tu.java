package ru.bonfiemod.obf;

public final class tu {
   public static final String[] IDLE = new String[]{
      "animation.bonfie.duck_idle_bonfie",
      "animation.bonfie.duck_idle_chiku",
      "animation.bonfie.duck_idle_fexa",
      "animation.bonfie.duck_idle_frenni",
      "animation.bonfie.duck_idle_marie",
      "animation.bonfie.duck_idle_elora",
      "animation.bonfie.duck_idle_lucia",
      "animation.bonfie.duck_idle_rubie",
      "animation.bonfie.duck_idle_goldie",
      "animation.bonfie.duck_idle_malo",
      "animation.bonfie.duck_idle_renamon",
      "animation.bonfie.duck_idle_roxy",
      "animation.bonfie.duck_idle_miko",
      "animation.bonfie.duck_idle_nile",
      "animation.bonfie.duck_idle_sammy",
      "animation.bonfie.duck_idle_poppi",
      "animation.bonfie.duck_idle_bonfie_overhaul",
      "animation.bonfie.duck_idle_ari",
      "animation.bonfie.duck_idle_siera"
   };
   public static final float[] DESIGN_BPS = new float[]{
      1.82F,
      1.8201F,
      1.82F,
      1.82F,
      1.8993F,
      1.8189F,
      1.8189F,
      1.4974F,
      1.82F,
      1.82F,
      1.9024F,
      1.82F,
      1.8189F,
      1.8182F,
      1.8326F,
      1.653F,
      1.9055F,
      1.9455F,
      2.1414F
   };
   public static final String[] WALK = new String[]{
      "animation.bonfie.duck_walk_bonfie",
      "animation.bonfie.duck_walk_chiku",
      "animation.bonfie.duck_walk_fexa",
      "animation.bonfie.duck_walk_frenni",
      "animation.bonfie.duck_walk_marie",
      "animation.bonfie.duck_walk_elora",
      "animation.bonfie.duck_walk_lucia",
      "animation.bonfie.duck_walk_rubie",
      "animation.bonfie.duck_walk_goldie",
      "animation.bonfie.duck_walk_malo",
      "animation.bonfie.duck_walk_renamon",
      "animation.bonfie.duck_walk_roxy",
      "animation.bonfie.duck_walk_miko",
      "animation.bonfie.duck_walk_nile",
      "animation.bonfie.duck_walk_sammy",
      "animation.bonfie.duck_walk_poppi",
      "animation.bonfie.duck_walk_bonfie_overhaul",
      "animation.bonfie.duck_walk_ari",
      "animation.bonfie.duck_walk_siera"
   };
   public static final String[] RIGS = new String[]{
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
      "bonfie_overhaul",
      "ari",
      "siera"
   };

   public static int index(String rig) {
      for (int var1 = 0; var1 < RIGS.length; var1++) {
         if (RIGS[var1].equals(rig)) {
            return var1;
         }
      }

      return 0;
   }

   public static float designBps(String rig) {
      return DESIGN_BPS[index(rig)];
   }

   public static String walk(String rig) {
      return WALK[index(rig)];
   }

   public static String idle(String rig) {
      return IDLE[index(rig)];
   }

   private tu() {
   }
}
