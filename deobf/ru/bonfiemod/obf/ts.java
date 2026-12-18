package ru.bonfiemod.obf;

public final class ts {
   public static final String[] DOWN = new String[]{
      "animation.bonfie.crawl_down_bonfie",
      "animation.bonfie.crawl_down_chiku",
      "animation.bonfie.crawl_down_fexa",
      "animation.bonfie.crawl_down_frenni",
      "animation.bonfie.crawl_down_marie",
      "animation.bonfie.crawl_down_elora",
      "animation.bonfie.crawl_down_lucia",
      "animation.bonfie.crawl_down_rubie",
      "animation.bonfie.crawl_down_goldie",
      "animation.bonfie.crawl_down_malo",
      "animation.bonfie.crawl_down_renamon",
      "animation.bonfie.crawl_down_roxy",
      "animation.bonfie.crawl_down_miko",
      "animation.bonfie.crawl_down_nile",
      "animation.bonfie.crawl_down_sammy",
      "animation.bonfie.crawl_down_poppi",
      "animation.bonfie.crawl_down_bonfie_overhaul",
      "animation.bonfie.crawl_down_ari",
      "animation.bonfie.crawl_down_siera"
   };
   public static final String[] WALK = new String[]{
      "animation.bonfie.crawl_walk_bonfie",
      "animation.bonfie.crawl_walk_chiku",
      "animation.bonfie.crawl_walk_fexa",
      "animation.bonfie.crawl_walk_frenni",
      "animation.bonfie.crawl_walk_marie",
      "animation.bonfie.crawl_walk_elora",
      "animation.bonfie.crawl_walk_lucia",
      "animation.bonfie.crawl_walk_rubie",
      "animation.bonfie.crawl_walk_goldie",
      "animation.bonfie.crawl_walk_malo",
      "animation.bonfie.crawl_walk_renamon",
      "animation.bonfie.crawl_walk_roxy",
      "animation.bonfie.crawl_walk_miko",
      "animation.bonfie.crawl_walk_nile",
      "animation.bonfie.crawl_walk_sammy",
      "animation.bonfie.crawl_walk_poppi",
      "animation.bonfie.crawl_walk_bonfie_overhaul",
      "animation.bonfie.crawl_walk_ari",
      "animation.bonfie.crawl_walk_siera"
   };
   public static final String[] UP = new String[]{
      "animation.bonfie.crawl_up_bonfie",
      "animation.bonfie.crawl_up_chiku",
      "animation.bonfie.crawl_up_fexa",
      "animation.bonfie.crawl_up_frenni",
      "animation.bonfie.crawl_up_marie",
      "animation.bonfie.crawl_up_elora",
      "animation.bonfie.crawl_up_lucia",
      "animation.bonfie.crawl_up_rubie",
      "animation.bonfie.crawl_up_goldie",
      "animation.bonfie.crawl_up_malo",
      "animation.bonfie.crawl_up_renamon",
      "animation.bonfie.crawl_up_roxy",
      "animation.bonfie.crawl_up_miko",
      "animation.bonfie.crawl_up_nile",
      "animation.bonfie.crawl_up_sammy",
      "animation.bonfie.crawl_up_poppi",
      "animation.bonfie.crawl_up_bonfie_overhaul",
      "animation.bonfie.crawl_up_ari",
      "animation.bonfie.crawl_up_siera"
   };
   public static final float[] DESIGN_BPS = new float[]{
      0.8065F,
      0.8065F,
      0.8065F,
      0.8065F,
      0.9627F,
      0.8065F,
      0.8065F,
      0.6877F,
      0.8065F,
      0.8065F,
      0.9627F,
      0.8065F,
      0.8065F,
      0.8872F,
      0.896F,
      0.8082F,
      0.997F,
      1.0039F,
      1.0079F
   };
   public static final String[] IDLE = new String[]{
      "animation.bonfie.crawl_idle_bonfie",
      "animation.bonfie.crawl_idle_chiku",
      "animation.bonfie.crawl_idle_fexa",
      "animation.bonfie.crawl_idle_frenni",
      "animation.bonfie.crawl_idle_marie",
      "animation.bonfie.crawl_idle_elora",
      "animation.bonfie.crawl_idle_lucia",
      "animation.bonfie.crawl_idle_rubie",
      "animation.bonfie.crawl_idle_goldie",
      "animation.bonfie.crawl_idle_malo",
      "animation.bonfie.crawl_idle_renamon",
      "animation.bonfie.crawl_idle_roxy",
      "animation.bonfie.crawl_idle_miko",
      "animation.bonfie.crawl_idle_nile",
      "animation.bonfie.crawl_idle_sammy",
      "animation.bonfie.crawl_idle_poppi",
      "animation.bonfie.crawl_idle_bonfie_overhaul",
      "animation.bonfie.crawl_idle_ari",
      "animation.bonfie.crawl_idle_siera"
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
   public static final int TRANS_TICKS = 18;

   public static int index(String rig) {
      for (int var1 = 0; var1 < RIGS.length; var1++) {
         if (RIGS[var1].equals(rig)) {
            return var1;
         }
      }

      return 0;
   }

   private ts() {
   }

   public static String walk(String rig) {
      return WALK[index(rig)];
   }

   public static String down(String rig) {
      return DOWN[index(rig)];
   }

   public static String up(String rig) {
      return UP[index(rig)];
   }

   public static float designBps(String rig) {
      return DESIGN_BPS[index(rig)];
   }

   public static String idle(String rig) {
      return IDLE[index(rig)];
   }
}
