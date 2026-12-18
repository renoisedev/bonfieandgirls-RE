package ru.bonfiemod.obf;

import java.util.Objects;

public final class Ar {
   public static final float ROD_AXIS_OFF = 0.4F;
   public static final int[] TICKS = new int[]{50, 46, 46, 46, 100, 38, 68, 40, 14, 32, 120, 46, 46};
   public static final int CHOP = 0;
   public static final int MINE = 1;
   public static final int SHEAR = 7;
   public static final String[] GIRLS = new String[]{
      "bonfie",
      "marie",
      "rubie",
      "fexa",
      "chiku",
      "frenni",
      "elora",
      "goldie",
      "sammy",
      "poppi",
      "ballora",
      "celestia",
      "ffoxy",
      "ffreddy",
      "lolbit",
      "lucia",
      "malo",
      "miko",
      "nile",
      "tangle",
      "renamon",
      "roxy",
      "bonfie_overhaul",
      "ankha",
      "fluttershy",
      "vilma",
      "eliza",
      "enni",
      "rorre",
      "tsira",
      "ari",
      "siera"
   };
   public static final float[] ROD_CRANK_PIVOT = new float[]{1.3F, 10.75F, -3.4F};
   public static final int[] PROP_TO = new int[]{50, 46, 46, 46, 100, 38, 0, 40, 14, 32, 0, 46, 46};
   public static final int DIG_WALL = 11;
   public static final int FISH = 4;
   public static final String[][] CLIPS = new String[][]{
      {
            "animation.girl.gather_chop_bonfie",
            "animation.girl.gather_mine_bonfie",
            "animation.girl.gather_mine_low_bonfie",
            "animation.girl.gather_dig_bonfie",
            "animation.girl.gather_fish_bonfie",
            "animation.girl.gather_fish_cast_bonfie",
            "animation.girl.gather_pick_bonfie",
            "animation.girl.gather_shear_bonfie",
            "animation.girl.gather_fish_hook_bonfie",
            "animation.girl.gather_fish_reel_bonfie",
            "animation.girl.gather_treasure_bonfie",
            "animation.girl.gather_dig_wall_bonfie",
            "animation.girl.gather_dig_high_bonfie"
      },
      {
            "animation.girl.gather_chop_marie",
            "animation.girl.gather_mine_marie",
            "animation.girl.gather_mine_low_marie",
            "animation.girl.gather_dig_marie",
            "animation.girl.gather_fish_marie",
            "animation.girl.gather_fish_cast_marie",
            "animation.girl.gather_pick_marie",
            "animation.girl.gather_shear_marie",
            "animation.girl.gather_fish_hook_marie",
            "animation.girl.gather_fish_reel_marie",
            null,
            "animation.girl.gather_dig_wall_marie",
            "animation.girl.gather_dig_high_marie"
      },
      {
            "animation.girl.gather_chop_rubie",
            "animation.girl.gather_mine_rubie",
            "animation.girl.gather_mine_low_rubie",
            "animation.girl.gather_dig_rubie",
            "animation.girl.gather_fish_rubie",
            "animation.girl.gather_fish_cast_rubie",
            "animation.girl.gather_pick_rubie",
            "animation.girl.gather_shear_rubie",
            "animation.girl.gather_fish_hook_rubie",
            "animation.girl.gather_fish_reel_rubie",
            null,
            "animation.girl.gather_dig_wall_rubie",
            "animation.girl.gather_dig_high_rubie"
      },
      {
            "animation.girl.gather_chop_fexa",
            "animation.girl.gather_mine_fexa",
            "animation.girl.gather_mine_low_fexa",
            "animation.girl.gather_dig_fexa",
            "animation.girl.gather_fish_fexa",
            "animation.girl.gather_fish_cast_fexa",
            "animation.girl.gather_pick_fexa",
            "animation.girl.gather_shear_fexa",
            "animation.girl.gather_fish_hook_fexa",
            "animation.girl.gather_fish_reel_fexa",
            null,
            "animation.girl.gather_dig_wall_fexa",
            "animation.girl.gather_dig_high_fexa"
      },
      {
            "animation.girl.gather_chop_chiku",
            "animation.girl.gather_mine_chiku",
            "animation.girl.gather_mine_low_chiku",
            "animation.girl.gather_dig_chiku",
            "animation.girl.gather_fish_chiku",
            "animation.girl.gather_fish_cast_chiku",
            "animation.girl.gather_pick_chiku",
            "animation.girl.gather_shear_chiku",
            "animation.girl.gather_fish_hook_chiku",
            "animation.girl.gather_fish_reel_chiku",
            null,
            "animation.girl.gather_dig_wall_chiku",
            "animation.girl.gather_dig_high_chiku"
      },
      {
            "animation.girl.gather_chop_frenni",
            "animation.girl.gather_mine_frenni",
            "animation.girl.gather_mine_low_frenni",
            "animation.girl.gather_dig_frenni",
            "animation.girl.gather_fish_frenni",
            "animation.girl.gather_fish_cast_frenni",
            "animation.girl.gather_pick_frenni",
            "animation.girl.gather_shear_frenni",
            "animation.girl.gather_fish_hook_frenni",
            "animation.girl.gather_fish_reel_frenni",
            null,
            "animation.girl.gather_dig_wall_frenni",
            "animation.girl.gather_dig_high_frenni"
      },
      {
            "animation.girl.gather_chop_elora",
            "animation.girl.gather_mine_elora",
            "animation.girl.gather_mine_low_elora",
            "animation.girl.gather_dig_elora",
            "animation.girl.gather_fish_elora",
            "animation.girl.gather_fish_cast_elora",
            "animation.girl.gather_pick_elora",
            "animation.girl.gather_shear_elora",
            "animation.girl.gather_fish_hook_elora",
            "animation.girl.gather_fish_reel_elora",
            null,
            "animation.girl.gather_dig_wall_elora",
            "animation.girl.gather_dig_high_elora"
      },
      {
            "animation.girl.gather_chop_goldie",
            "animation.girl.gather_mine_goldie",
            "animation.girl.gather_mine_low_goldie",
            "animation.girl.gather_dig_goldie",
            "animation.girl.gather_fish_goldie",
            "animation.girl.gather_fish_cast_goldie",
            "animation.girl.gather_pick_goldie",
            "animation.girl.gather_shear_goldie",
            "animation.girl.gather_fish_hook_goldie",
            "animation.girl.gather_fish_reel_goldie",
            null,
            "animation.girl.gather_dig_wall_goldie",
            "animation.girl.gather_dig_high_goldie"
      },
      {
            "animation.girl.gather_chop_sammy",
            "animation.girl.gather_mine_sammy",
            "animation.girl.gather_mine_low_sammy",
            "animation.girl.gather_dig_sammy",
            "animation.girl.gather_fish_sammy",
            "animation.girl.gather_fish_cast_sammy",
            "animation.girl.gather_pick_sammy",
            "animation.girl.gather_shear_sammy",
            "animation.girl.gather_fish_hook_sammy",
            "animation.girl.gather_fish_reel_sammy",
            null,
            "animation.girl.gather_dig_wall_sammy",
            "animation.girl.gather_dig_high_sammy"
      },
      {
            "animation.girl.gather_chop_poppi",
            "animation.girl.gather_mine_poppi",
            "animation.girl.gather_mine_low_poppi",
            "animation.girl.gather_dig_poppi",
            "animation.girl.gather_fish_poppi",
            "animation.girl.gather_fish_cast_poppi",
            "animation.girl.gather_pick_poppi",
            "animation.girl.gather_shear_poppi",
            "animation.girl.gather_fish_hook_poppi",
            "animation.girl.gather_fish_reel_poppi",
            null,
            "animation.girl.gather_dig_wall_poppi",
            "animation.girl.gather_dig_high_poppi"
      },
      {
            "animation.girl.gather_chop_ballora",
            "animation.girl.gather_mine_ballora",
            "animation.girl.gather_mine_low_ballora",
            "animation.girl.gather_dig_ballora",
            "animation.girl.gather_fish_ballora",
            "animation.girl.gather_fish_cast_ballora",
            "animation.girl.gather_pick_ballora",
            "animation.girl.gather_shear_ballora",
            "animation.girl.gather_fish_hook_ballora",
            "animation.girl.gather_fish_reel_ballora",
            null,
            "animation.girl.gather_dig_wall_ballora",
            "animation.girl.gather_dig_high_ballora"
      },
      {
            "animation.girl.gather_chop_celestia",
            "animation.girl.gather_mine_celestia",
            "animation.girl.gather_mine_low_celestia",
            "animation.girl.gather_dig_celestia",
            "animation.girl.gather_fish_celestia",
            "animation.girl.gather_fish_cast_celestia",
            "animation.girl.gather_pick_celestia",
            "animation.girl.gather_shear_celestia",
            "animation.girl.gather_fish_hook_celestia",
            "animation.girl.gather_fish_reel_celestia",
            null,
            "animation.girl.gather_dig_wall_celestia",
            "animation.girl.gather_dig_high_celestia"
      },
      {
            "animation.girl.gather_chop_ffoxy",
            "animation.girl.gather_mine_ffoxy",
            "animation.girl.gather_mine_low_ffoxy",
            "animation.girl.gather_dig_ffoxy",
            "animation.girl.gather_fish_ffoxy",
            "animation.girl.gather_fish_cast_ffoxy",
            "animation.girl.gather_pick_ffoxy",
            "animation.girl.gather_shear_ffoxy",
            "animation.girl.gather_fish_hook_ffoxy",
            "animation.girl.gather_fish_reel_ffoxy",
            null,
            "animation.girl.gather_dig_wall_ffoxy",
            "animation.girl.gather_dig_high_ffoxy"
      },
      {
            "animation.girl.gather_chop_ffreddy",
            "animation.girl.gather_mine_ffreddy",
            "animation.girl.gather_mine_low_ffreddy",
            "animation.girl.gather_dig_ffreddy",
            "animation.girl.gather_fish_ffreddy",
            "animation.girl.gather_fish_cast_ffreddy",
            "animation.girl.gather_pick_ffreddy",
            "animation.girl.gather_shear_ffreddy",
            "animation.girl.gather_fish_hook_ffreddy",
            "animation.girl.gather_fish_reel_ffreddy",
            null,
            "animation.girl.gather_dig_wall_ffreddy",
            "animation.girl.gather_dig_high_ffreddy"
      },
      {
            "animation.girl.gather_chop_lolbit",
            "animation.girl.gather_mine_lolbit",
            "animation.girl.gather_mine_low_lolbit",
            "animation.girl.gather_dig_lolbit",
            "animation.girl.gather_fish_lolbit",
            "animation.girl.gather_fish_cast_lolbit",
            "animation.girl.gather_pick_lolbit",
            "animation.girl.gather_shear_lolbit",
            "animation.girl.gather_fish_hook_lolbit",
            "animation.girl.gather_fish_reel_lolbit",
            null,
            "animation.girl.gather_dig_wall_lolbit",
            "animation.girl.gather_dig_high_lolbit"
      },
      {
            "animation.girl.gather_chop_lucia",
            "animation.girl.gather_mine_lucia",
            "animation.girl.gather_mine_low_lucia",
            "animation.girl.gather_dig_lucia",
            "animation.girl.gather_fish_lucia",
            "animation.girl.gather_fish_cast_lucia",
            "animation.girl.gather_pick_lucia",
            "animation.girl.gather_shear_lucia",
            "animation.girl.gather_fish_hook_lucia",
            "animation.girl.gather_fish_reel_lucia",
            null,
            "animation.girl.gather_dig_wall_lucia",
            "animation.girl.gather_dig_high_lucia"
      },
      {
            "animation.girl.gather_chop_malo",
            "animation.girl.gather_mine_malo",
            "animation.girl.gather_mine_low_malo",
            "animation.girl.gather_dig_malo",
            "animation.girl.gather_fish_malo",
            "animation.girl.gather_fish_cast_malo",
            "animation.girl.gather_pick_malo",
            "animation.girl.gather_shear_malo",
            "animation.girl.gather_fish_hook_malo",
            "animation.girl.gather_fish_reel_malo",
            null,
            "animation.girl.gather_dig_wall_malo",
            "animation.girl.gather_dig_high_malo"
      },
      {
            "animation.girl.gather_chop_miko",
            "animation.girl.gather_mine_miko",
            "animation.girl.gather_mine_low_miko",
            "animation.girl.gather_dig_miko",
            "animation.girl.gather_fish_miko",
            "animation.girl.gather_fish_cast_miko",
            "animation.girl.gather_pick_miko",
            "animation.girl.gather_shear_miko",
            "animation.girl.gather_fish_hook_miko",
            "animation.girl.gather_fish_reel_miko",
            null,
            "animation.girl.gather_dig_wall_miko",
            "animation.girl.gather_dig_high_miko"
      },
      {
            "animation.girl.gather_chop_nile",
            "animation.girl.gather_mine_nile",
            "animation.girl.gather_mine_low_nile",
            "animation.girl.gather_dig_nile",
            "animation.girl.gather_fish_nile",
            "animation.girl.gather_fish_cast_nile",
            "animation.girl.gather_pick_nile",
            "animation.girl.gather_shear_nile",
            "animation.girl.gather_fish_hook_nile",
            "animation.girl.gather_fish_reel_nile",
            null,
            "animation.girl.gather_dig_wall_nile",
            "animation.girl.gather_dig_high_nile"
      },
      {
            "animation.girl.gather_chop_tangle",
            "animation.girl.gather_mine_tangle",
            "animation.girl.gather_mine_low_tangle",
            "animation.girl.gather_dig_tangle",
            "animation.girl.gather_fish_tangle",
            "animation.girl.gather_fish_cast_tangle",
            "animation.girl.gather_pick_tangle",
            "animation.girl.gather_shear_tangle",
            "animation.girl.gather_fish_hook_tangle",
            "animation.girl.gather_fish_reel_tangle",
            null,
            "animation.girl.gather_dig_wall_tangle",
            "animation.girl.gather_dig_high_tangle"
      },
      {
            "animation.girl.gather_chop_renamon",
            "animation.girl.gather_mine_renamon",
            "animation.girl.gather_mine_low_renamon",
            "animation.girl.gather_dig_renamon",
            "animation.girl.gather_fish_renamon",
            "animation.girl.gather_fish_cast_renamon",
            "animation.girl.gather_pick_renamon",
            "animation.girl.gather_shear_renamon",
            "animation.girl.gather_fish_hook_renamon",
            "animation.girl.gather_fish_reel_renamon",
            null,
            "animation.girl.gather_dig_wall_renamon",
            "animation.girl.gather_dig_high_renamon"
      },
      {
            "animation.girl.gather_chop_roxy",
            "animation.girl.gather_mine_roxy",
            "animation.girl.gather_mine_low_roxy",
            "animation.girl.gather_dig_roxy",
            "animation.girl.gather_fish_roxy",
            "animation.girl.gather_fish_cast_roxy",
            "animation.girl.gather_pick_roxy",
            "animation.girl.gather_shear_roxy",
            "animation.girl.gather_fish_hook_roxy",
            "animation.girl.gather_fish_reel_roxy",
            null,
            "animation.girl.gather_dig_wall_roxy",
            "animation.girl.gather_dig_high_roxy"
      },
      {
            "animation.girl.gather_chop_bonfie_overhaul",
            "animation.girl.gather_mine_bonfie_overhaul",
            "animation.girl.gather_mine_low_bonfie_overhaul",
            "animation.girl.gather_dig_bonfie_overhaul",
            "animation.girl.gather_fish_bonfie_overhaul",
            "animation.girl.gather_fish_cast_bonfie_overhaul",
            "animation.girl.gather_pick_bonfie_overhaul",
            "animation.girl.gather_shear_bonfie_overhaul",
            "animation.girl.gather_fish_hook_bonfie_overhaul",
            "animation.girl.gather_fish_reel_bonfie_overhaul",
            null,
            "animation.girl.gather_dig_wall_bonfie_overhaul",
            "animation.girl.gather_dig_high_bonfie_overhaul"
      },
      {
            "animation.girl.gather_chop_ankha",
            "animation.girl.gather_mine_ankha",
            "animation.girl.gather_mine_low_ankha",
            "animation.girl.gather_dig_ankha",
            "animation.girl.gather_fish_ankha",
            "animation.girl.gather_fish_cast_ankha",
            "animation.girl.gather_pick_ankha",
            "animation.girl.gather_shear_ankha",
            "animation.girl.gather_fish_hook_ankha",
            "animation.girl.gather_fish_reel_ankha",
            null,
            "animation.girl.gather_dig_wall_ankha",
            "animation.girl.gather_dig_high_ankha"
      },
      {
            "animation.girl.gather_chop_fluttershy",
            "animation.girl.gather_mine_fluttershy",
            "animation.girl.gather_mine_low_fluttershy",
            "animation.girl.gather_dig_fluttershy",
            "animation.girl.gather_fish_fluttershy",
            "animation.girl.gather_fish_cast_fluttershy",
            "animation.girl.gather_pick_fluttershy",
            "animation.girl.gather_shear_fluttershy",
            "animation.girl.gather_fish_hook_fluttershy",
            "animation.girl.gather_fish_reel_fluttershy",
            null,
            "animation.girl.gather_dig_wall_fluttershy",
            "animation.girl.gather_dig_high_fluttershy"
      },
      {
            "animation.girl.gather_chop_vilma",
            "animation.girl.gather_mine_vilma",
            "animation.girl.gather_mine_low_vilma",
            "animation.girl.gather_dig_vilma",
            "animation.girl.gather_fish_vilma",
            "animation.girl.gather_fish_cast_vilma",
            "animation.girl.gather_pick_vilma",
            "animation.girl.gather_shear_vilma",
            "animation.girl.gather_fish_hook_vilma",
            "animation.girl.gather_fish_reel_vilma",
            null,
            "animation.girl.gather_dig_wall_vilma",
            "animation.girl.gather_dig_high_vilma"
      },
      {
            "animation.girl.gather_chop_eliza",
            "animation.girl.gather_mine_eliza",
            "animation.girl.gather_mine_low_eliza",
            "animation.girl.gather_dig_eliza",
            "animation.girl.gather_fish_eliza",
            "animation.girl.gather_fish_cast_eliza",
            "animation.girl.gather_pick_eliza",
            "animation.girl.gather_shear_eliza",
            "animation.girl.gather_fish_hook_eliza",
            "animation.girl.gather_fish_reel_eliza",
            null,
            "animation.girl.gather_dig_wall_eliza",
            "animation.girl.gather_dig_high_eliza"
      },
      {
            "animation.girl.gather_chop_enni",
            "animation.girl.gather_mine_enni",
            "animation.girl.gather_mine_low_enni",
            "animation.girl.gather_dig_enni",
            "animation.girl.gather_fish_enni",
            "animation.girl.gather_fish_cast_enni",
            "animation.girl.gather_pick_enni",
            "animation.girl.gather_shear_enni",
            "animation.girl.gather_fish_hook_enni",
            "animation.girl.gather_fish_reel_enni",
            null,
            "animation.girl.gather_dig_wall_enni",
            "animation.girl.gather_dig_high_enni"
      },
      {
            "animation.girl.gather_chop_rorre",
            "animation.girl.gather_mine_rorre",
            "animation.girl.gather_mine_low_rorre",
            "animation.girl.gather_dig_rorre",
            "animation.girl.gather_fish_rorre",
            "animation.girl.gather_fish_cast_rorre",
            "animation.girl.gather_pick_rorre",
            "animation.girl.gather_shear_rorre",
            "animation.girl.gather_fish_hook_rorre",
            "animation.girl.gather_fish_reel_rorre",
            null,
            "animation.girl.gather_dig_wall_rorre",
            "animation.girl.gather_dig_high_rorre"
      },
      {
            "animation.girl.gather_chop_tsira",
            "animation.girl.gather_mine_tsira",
            "animation.girl.gather_mine_low_tsira",
            "animation.girl.gather_dig_tsira",
            "animation.girl.gather_fish_tsira",
            "animation.girl.gather_fish_cast_tsira",
            "animation.girl.gather_pick_tsira",
            "animation.girl.gather_shear_tsira",
            "animation.girl.gather_fish_hook_tsira",
            "animation.girl.gather_fish_reel_tsira",
            null,
            "animation.girl.gather_dig_wall_tsira",
            "animation.girl.gather_dig_high_tsira"
      },
      {
            "animation.girl.gather_chop_ari",
            "animation.girl.gather_mine_ari",
            "animation.girl.gather_mine_low_ari",
            "animation.girl.gather_dig_ari",
            "animation.girl.gather_fish_ari",
            "animation.girl.gather_fish_cast_ari",
            "animation.girl.gather_pick_ari",
            "animation.girl.gather_shear_ari",
            "animation.girl.gather_fish_hook_ari",
            "animation.girl.gather_fish_reel_ari",
            null,
            "animation.girl.gather_dig_wall_ari",
            "animation.girl.gather_dig_high_ari"
      },
      {
            "animation.girl.gather_chop_siera",
            "animation.girl.gather_mine_siera",
            "animation.girl.gather_mine_low_siera",
            "animation.girl.gather_dig_siera",
            "animation.girl.gather_fish_siera",
            "animation.girl.gather_fish_cast_siera",
            "animation.girl.gather_pick_siera",
            "animation.girl.gather_shear_siera",
            "animation.girl.gather_fish_hook_siera",
            "animation.girl.gather_fish_reel_siera",
            null,
            "animation.girl.gather_dig_wall_siera",
            "animation.girl.gather_dig_high_siera"
      }
   };
   public static final float[] TOOL_AXIS_OFF = new float[]{0.9F, 0.9F, 0.9F, 1.0F};
   public static final float ROD_GRIP_Y = 8.5F;
   public static final float[][] TOOL_GRIP = new float[][]{{0.0F, 12.0F, 0.0F}, {0.0F, 12.0F, 0.0F}, {0.0F, 44.0F, 0.0F}, {0.0F, 2.0F, 0.0F}};
   public static final int TOOL_PICKAXE = 1;
   public static final int FISH_REEL = 9;
   public static final String[] TOOLS = new String[]{"axe", "pickaxe", "shovel", "shears"};
   public static final float[] TOOL_SCALE = new float[]{0.5F, 0.45F, 0.6F, 0.45F};
   public static final int DIG_HIGH = 12;
   public static final int[][] BEATS = new int[][]{
      {12, 33}, {12, 31}, {12, 31}, {9}, new int[0], {24}, {16, 40}, {6, 17, 29}, {3}, new int[0], {19, 24, 34, 39, 52, 60, 66, 72, 95}, {9}, {10}
   };
   public static final int FISH_CAST = 5;
   public static final float ROD_SCALE = 1.15F;
   public static final double[] STANDOFF = new double[]{0.9375, 0.9375, 0.9375, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.0, 0.9375, 1.625};
   public static final int[] PROP_FROM = new int[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};
   public static final double SHEEP_FLANK = 0.5625;
   public static final int TOOL_SHEARS = 3;
   public static final int TOOL_AXE = 0;
   public static final double STAND_IN = 0.0;
   public static final int TOOL_SHOVEL = 2;
   public static final String[] PROP = new String[]{
      "iron_axe",
      "iron_pickaxe",
      "iron_pickaxe",
      "iron_shovel",
      "fishing_rod",
      "fishing_rod",
      "",
      "shears",
      "fishing_rod",
      "fishing_rod",
      "",
      "iron_shovel",
      "iron_shovel"
   };
   public static final int MINE_LOW = 2;
   public static final int PICK = 6;
   public static final float[] ROD_KNOB = new float[]{1.85F, 9.9F, -3.4F};
   public static final int DIG = 3;
   public static final int FISH_HOOK = 8;
   public static final float ROD_GRIP_ANGLE = 40.0F;
   public static final float[][] TOOL_BASIS = new float[][]{
      {0.0F, 1.0F, 0.0F, 0.34202F, 0.0F, -0.939693F, -0.939693F, 0.0F, -0.34202F},
      {0.0F, 1.0F, 0.0F, 0.34202F, 0.0F, -0.939693F, -0.939693F, 0.0F, -0.34202F},
      {-0.730278F, 0.62932F, -0.2658F, 0.34202F, 0.0F, -0.939693F, -0.591368F, -0.777146F, -0.21524F},
      {0.0F, 1.0F, 0.0F, 0.173648F, 0.0F, -0.984808F, -0.984808F, 0.0F, -0.173648F}
   };
   public static final double SHEEP_AT = 0.921875;
   public static final int TREASURE = 10;

   public static String clip(String girl, int kind) {
      for (int var2 = 0; var2 < GIRLS.length; var2++) {
         if (GIRLS[var2].equals(girl)) {
            return CLIPS[var2][kind];
         }
      }

      String var3 = zn.fallback(girl);
      return !Objects.equals(var3, girl) ? clip(var3, kind) : null;
   }

   public static boolean isBeat(int kind, int tickInLoop) {
      int var2 = Math.floorMod(tickInLoop, TICKS[kind]);

      for (int var6 : BEATS[kind]) {
         if (var6 == var2) {
            return true;
         }
      }

      return false;
   }

   private Ar() {
   }

   public static boolean propShown(int kind, int tickInLoop) {
      int var2 = PROP_FROM[kind];
      int var3 = PROP_TO[kind];
      int var4 = Math.floorMod(tickInLoop, TICKS[kind]);
      if (var2 == var3) {
         return false;
      } else {
         return var2 < var3 ? var4 >= var2 && var4 < var3 : var4 >= var2 || var4 < var3;
      }
   }
}
