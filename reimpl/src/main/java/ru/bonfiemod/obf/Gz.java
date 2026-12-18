package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.class_3222;
import ru.bonfiemod.memory.MemoryKind;
import ru.bonfiemod.obf.GA;
import ru.bonfiemod.obf.GC;
import ru.bonfiemod.obf.GE;
import ru.bonfiemod.obf.GG;
import ru.bonfiemod.obf.GK;
import ru.bonfiemod.obf.GirlEntity;
import ru.bonfiemod.obf.Gw;
import ru.bonfiemod.obf.Gx;
import ru.bonfiemod.obf.Gy;
import ru.bonfiemod.obf.HI;
import ru.bonfiemod.obf.HK;
import ru.bonfiemod.obf.ci;

public final class Gz {
   static final GG[] RECALL_SHOTS = new GG[]{GG.PROFILE_CLOSE, GG.ORBIT, GG.WIDE};
   public static final int MAX_RECALLS = 3;
   public static final int MEMORY_AFTER = 3;
   static final double KNEEL = 1.0;
   static final double HUG = 0.85;
   static final String[] RECALL_FACES = new String[]{"HAPPY", "LAUGH", "PET"};
   static final double STAND = 1.5;
   static final Map<String, Gx> GIRLS = new LinkedHashMap<>();
   public static final int LINES = 6;

   static GA plead(Gx g, float s) {
      Gw var2 = new Gw(170);
      var2.fx(0, GC.DESATURATE, 0.3F, 200);
      switch (g.temper()) {
         case TENDER:
            var2.cut(0, GG.GIRL_EYES, -s).cry(0, 320).fx(10, GC.HEARTBEAT, 1.4F, 200);
            int var8 = var2.gesture(4, "cry");
            if (g.kneels()) {
               var2.stage(var8, 1.0).cut(var8, GG.HIGH, -s);
               int var4 = var2.gesture(var8, "pet_kneel_long");
               var2.shot(Math.max(var8 + 40, var4 - 60), GG.OVER_PLAYER, -s, 0.0F, 50);
            } else {
               var2.cut(var8, GG.PROFILE_CLOSE, -s);
               var2.gesture(var8 + 2, "embarrassed");
            }
            break;
         case PROUD:
            var2.cut(0, GG.SIDE, -s).face(0, "SAD", 120).fx(20, GC.HEARTBEAT, 1.2F, 200);
            int var7 = var2.gesture(6, "embarrassed");
            var2.cry(var7, 300).shot(var7, GG.PROFILE_CLOSE, -s, 0.0F, 40);
            var2.gesture(var7 + 4, "common_rub_eyes");
            break;
         case BOLD:
            var2.cut(0, GG.LOW_GIRL, -s).face(0, "ANGRY", 70);
            int var5 = var2.gesture(4, "refuse");
            var2.fx(6, GC.SHAKE, 0.2F, 12).cry(var5, 300).shot(var5, GG.GIRL_CLOSE, -s, 0.2F, 30);
            var5 = var2.gesture(var5 + 4, "cry");
            var2.fx(var5, GC.HEARTBEAT, 1.5F, 180);
            break;
         case MACHINE:
            var2.cut(0, GG.GIRL_EYES, -s).fx(0, GC.GLITCH, 0.6F, 16).cry(6, 300).fx(20, GC.HEARTBEAT, 1.2F, 200);
            int var3 = var2.gesture(8, "head_tilt_right");
            var2.shot(var3, GG.OVER_PLAYER, -s, 0.0F, 40);
            var2.gesture(var3 + 4, "cry");
      }

      return var2.act();
   }

   public static boolean start(GirlEntity girl, class_3222 player) {
      String var2 = ci.girlId(girl);
      if (has(var2)
         && player != null
         && player.method_5805()
         && !player.method_7325()
         && !player.method_6113()
         && player.method_37908() == girl.method_37908()
         && !girl.method_31481()) {
         if (player.method_5765()) {
            player.method_5848();
         }

         girl.method_5772();
         if (girl.method_5765()) {
            girl.method_5848();
         }

         girl.cancelAllTasks(false);
         List<java.lang.String> var3 = recallKeys(girl, var2);
         return GK.startDismantle(girl, player, var2, reel(var2, var3), var3);
      } else {
         return false;
      }
   }

   static GA lastWords(Gx g, float s) {
      Gw var2 = new Gw(200);
      var2.cut(0, GG.GIRL_CLOSE, -s, 0.3F)
         .fx(0, GC.DESATURATE, 0.9F, 260)
         .fx(0, GC.POWER_FADE, 0.6F, 240)
         .slowHeartbeat(0, 0.6F, 44, 900)
         .face(0, "SAD", 400)
         .cry(0, 400)
         .fx(70, GC.GLITCH, 0.4F, 10)
         .fx(110, GC.SPARKS, 0.5F, 60)
         .fx(150, GC.GLITCH, 0.6F, 14);
      int var3 = var2.gesture(24, g.farewell());
      var2.shot(var3, GG.GIRL_EYES, -s, 0.0F, 70);
      return var2.act();
   }

   static List<String> recallKeys(GirlEntity girl, String key) {
      ArrayList<java.lang.String> var2 = new ArrayList();

      for (HI var4 : HK.pickRecalls(girl, 3)) {
         MemoryKind var5 = MemoryKind.byId(var4.kind());
         if (var5 != null) {
            var2.add(var5.lineKey(key, var4.variant()));
         }
      }

      return var2;
   }

   public static List<String> girls() {
      return Collections.unmodifiableList(new ArrayList<>(GIRLS.keySet()));
   }

   static GA accept(Gx g, float s) {
      Gw var2 = new Gw(190);
      var2.cut(0, GG.GIRL_CLOSE, -s, 0.1F).fx(0, GC.SEPIA, 0.0F, 20).fx(0, GC.DESATURATE, 0.5F, 80).cry(0, 400);

      String var3 = switch (g.temper()) {
         case TENDER -> "nod_smile";
         case PROUD -> "common_hand_on_heart";
         case BOLD -> "embarrassed";
         case MACHINE -> "head_tilt_left";
      };
      int var4 = var2.gesture(6, var3);
      var2.stage(var4 + 2, 0.85).cut(var4 + 2, GG.ORBIT, s, 60.0F * s);
      int var5 = var2.gesture(var4 + 4, "her_hug_long");
      var2.player(var4 + 4, "her_hug_long").face(var4 + 20, "PET", 200).slowHeartbeat(var4 + 10, 0.8F, 26, 700);
      if (g.temper() == Gy.BOLD) {
         var2.fx(var4 + 8, GC.SHAKE, 0.25F, 14);
      }

      var2.shot(Math.max(var4 + 60, var5 - 50), GG.PROFILE_CLOSE, s, 0.0F, 60);
      return var2.act();
   }

   public static String captionKey(String girl) {
      return "bonfie.dismantle." + (girl) + ".caption";
   }

   public static String cancelKey(String girl) {
      return "bonfie.dismantle." + (girl) + ".cancel";
   }

   public static String lineKey(String string, int n) {
        return ("bonfie.dismantle." + ((String)string) + "." + ((int)n));
    }

   static GA recall(Gx g, float s, int i) {
      Gw var3 = new Gw(130);
      float var4 = i % 2 == 0 ? s : -s;
      GG var5 = RECALL_SHOTS[i % RECALL_SHOTS.length];
      float var6 = var5 == GG.ORBIT ? 50.0F * var4 : (var5 == GG.WIDE ? 10.0F * var4 : 0.0F);
      var3.cut(0, var5, var4, var6)
         .fx(0, GC.SEPIA, 0.8F, 600)
         .fx(0, GC.DESATURATE, 0.1F, 30)
         .fx(0, GC.SPARKLE, 0.5F, 160)
         .face(4, RECALL_FACES[i % RECALL_FACES.length], 160);
      var3.gesture(14, g.mem().get(i % g.mem().size()));
      return var3.act();
   }

   static GA realise(Gx g, float s) {
      Gw var2 = new Gw(150);
      var2.cut(0, GG.WIDE, s, 8.0F).fx(0, GC.BARS, 0.12F, 40).fx(0, GC.TITLE, 0.0F, 0).fx(0, GC.DESATURATE, 0.15F, 240);
      int var3 = var2.gesture(10, g.sig());
      var2.face(var3, "SURPRISE", 50).shot(var3, GG.GIRL_CLOSE, s, 0.15F, 40);
      switch (g.temper()) {
         case TENDER:
            var3 = var2.gesture(var3 + 8, "look_around");
            break;
         case PROUD:
            var3 = var2.gesture(var3 + 8, "refuse");
            break;
         case BOLD:
            var2.face(var3 + 4, "LAUGH", 30);
            var3 = var2.gesture(var3 + 6, "laugh");
            break;
         case MACHINE:
            var2.fx(var3, GC.GLITCH, 0.5F, 12);
            var3 = var2.gesture(var3 + 8, "head_tilt_left");
      }

      var2.face(var3, "FEAR", 140).fx(var3, GC.HEARTBEAT, 1.1F, 160).shot(var3 + 30, GG.GIRL_EYES, s, 0.0F, 40);
      return var2.act();
   }

   static void girl(String id, int accent, Gy temper, String sig, String think, String fail, String farewell, boolean kneels, String... mem) {
      GIRLS.put(id, new Gx(id, accent, temper, sig, think, fail, farewell, List.of(mem), kneels));
   }

   public static boolean has(String girl) {
      return GIRLS.containsKey(girl);
   }

   static {
      Gy var0 = Gy.TENDER;
      Gy var1 = Gy.PROUD;
      Gy var2 = Gy.BOLD;
      Gy var3 = Gy.MACHINE;
      girl(
         "bonfie",
         12946431,
         var0,
         "bonfie_shy_sway",
         "common_hand_on_heart",
         "shiver",
         "bonfie_curtsy",
         true,
         "bonfie_draw_heart",
         "bonfie_twirl",
         "bonfie_sparkle_jump"
      );
      girl("chiku", 16767306, var0, "chiku_wipe_apron", "common_hand_on_heart", "shiver", "wave_return", true, "chiku_clap", "chiku_spin", "chiku_dinner_call");
      girl("fexa", 16734780, var2, "fexa_swagger", "fexa_spyglass", "shiver", "fexa_salute", true, "fexa_coin_flip", "fexa_x_marks", "laugh");
      girl(
         "frenni",
         16755021,
         var0,
         "frenni_sway",
         "frenni_honey_paw",
         "frenni_sleepy",
         "frenni_wave_slow",
         true,
         "frenni_paws_wave",
         "frenni_smell_flower",
         "frenni_bee_wave"
      );
      girl(
         "marie",
         9419007,
         var1,
         "marie_tie_adjust",
         "marie_check_gear",
         "marie_check_pulse",
         "common_hand_on_heart",
         true,
         "marie_roll_sleeves",
         "marie_hands_hips",
         "nod_smile"
      );
      girl(
         "elora",
         16757575,
         var1,
         "elora_hair_flip",
         "elora_twirl_lock",
         "shiver",
         "blow_kiss",
         true,
         "elora_heart_hands",
         "elora_fan_self",
         "elora_finger_wave"
      );
      girl("lucia", 8113002, var0, "lucia_straps", "lucia_map", "shiver", "wave_return", true, "lucia_found_it", "lucia_point_road", "lucia_whistle");
      girl(
         "rubie",
         16732014,
         var2,
         "rubie_knuckle_crack",
         "rubie_kick_pebble",
         "shiver",
         "rubie_shrug",
         true,
         "rubie_finger_guns",
         "rubie_bunny_hop",
         "rubie_peace_sign"
      );
      girl(
         "goldie",
         16765803,
         var3,
         "goldie_smooth_skirt",
         "goldie_study_hand",
         "goldie_power_dip",
         "goldie_mech_bow",
         true,
         "goldie_small_wave",
         "goldie_tilt_stare",
         "goldie_point_detail"
      );
      girl(
         "malo", 15263984, var3, "malo_sway_still", "malo_hold_photo", "malo_flicker", "malo_reach_out", true, "malo_camera", "malo_finger_frame", "malo_peek"
      );
      girl(
         "renamon",
         7317759,
         var1,
         "renamon_arms_crossed",
         "renamon_meditate",
         "shiver",
         "renamon_bow",
         true,
         "renamon_kata",
         "renamon_brush_leaf",
         "renamon_point_sky"
      );
      girl("roxy", 11554047, var2, "roxy_glasses_push", "roxy_mirror", "shiver", "roxy_mic_drop", true, "roxy_air_guitar", "roxy_victory", "roxy_point_fan");
      girl(
         "miko",
         16740238,
         var1,
         "miko_fan_cover",
         "miko_read_book",
         "shiver",
         "miko_shrine_bow",
         true,
         "miko_gohei_wave",
         "miko_kitsune_sign",
         "miko_chin_smirk"
      );
      girl("nile", 14725194, var1, "nile_chin_up", "nile_ankh", "shiver", "nile_royal_wave", true, "nile_cat_stretch", "nile_pharaoh_pose", "nile_snap");
      girl(
         "sammy",
         16747069,
         var2,
         "sammy_scarf_trick",
         "sammy_card_fan",
         "sammy_rest_sigh",
         "sammy_stage_bow",
         true,
         "sammy_juggle",
         "sammy_ta_da",
         "sammy_magic_trick"
      );
      girl("poppi", 5951999, var2, "poppi_ready_set", "poppi_stopwatch", "shiver", "wave_return", true, "poppi_champion", "poppi_score", "poppi_rhythm_tap");
      girl(
         "celestia",
         16110202,
         var1,
         "celestia_crown_adjust",
         "celestia_orb",
         "celestia_sigh",
         "celestia_regal_hands",
         false,
         "celestia_hair_sweep",
         "celestia_beckon",
         "celestia_inspect_nails"
      );
      girl(
         "ballora",
         11701503,
         var1,
         "ballora_third_position",
         "ballora_listen",
         "ballora_feel_air",
         "ballora_reverence",
         true,
         "ballora_pirouette",
         "ballora_swan_arms",
         "ballora_arabesque"
      );
      girl(
         "ffreddy",
         13208138,
         var2,
         "ffreddy_bow_tie",
         "ffreddy_puppet_whisper",
         "shiver",
         "ffreddy_hat_tip",
         true,
         "ffreddy_jazz_hands",
         "ffreddy_belly_laugh",
         "ffreddy_cane_twirl"
      );
      girl(
         "ffoxy",
         16742981,
         var2,
         "ffoxy_star_pose",
         "ffoxy_curtain_peek",
         "ffoxy_statue",
         "ffoxy_lights_out",
         true,
         "ffoxy_peekaboo",
         "ffoxy_tada_reveal",
         "ffoxy_bow_flourish"
      );
      girl(
         "lolbit",
         11951359,
         var3,
         "lolbit_stand_by",
         "lolbit_count_coins",
         "lolbit_buffering",
         "lolbit_stuck_wave",
         true,
         "lolbit_lol",
         "lolbit_thumbs_up",
         "lolbit_present"
      );
      girl(
         "tangle",
         13158616,
         var3,
         "tangle_knot",
         "tangle_listen_button",
         "tangle_static_glitch",
         "wave_return",
         true,
         "tangle_button_juggle",
         "tangle_tickle_button",
         "tangle_triple_stretch"
      );
      girl("ankha", 4178870, var1, "fix_hair", "common_hand_on_heart", "shiver", "wave_return", true, "common_catch_butterfly", "smell_flower", "laugh");
      girl("eliza", 10120447, var3, "fix_dress", "think_pose", "shiver", "common_hand_on_heart", true, "common_ok_sign", "laugh", "wave");
      girl(
         "enni",
         16752445,
         var0,
         "common_hands_behind",
         "common_hand_on_heart",
         "shiver",
         "wave_return",
         true,
         "common_catch_butterfly",
         "common_shade_eyes",
         "laugh"
      );
      girl("fluttershy", 16770698, var0, "embarrassed", "common_hand_on_heart", "shiver", "wave", true, "smell_flower", "common_catch_butterfly", "nod_smile");
      girl("rorre", 9399295, var1, "fix_hair", "think_pose", "shiver", "common_hand_on_heart", true, "stargaze", "nod_smile", "common_ok_sign");
      girl("tsira", 16734751, var2, "common_eye_roll", "warm_hands", "shiver", "wave_return", true, "laugh", "common_ok_sign", "wave");
      girl("ari", 5734287, var1, "ari_ready", "ari_listen", "shiver", "ari_relax", false, "ari_moonward", "ari_signal", "ari_warmth");
      girl("siera", 7360680, var1, "siera_steady", "siera_heart", "shiver", "siera_reassure", false, "siera_strength", "siera_watch", "siera_invite");
      girl(
         "femmi",
         13352098,
         var1,
         "femmi_camp_check",
         "femmi_stone_listen",
         "shiver",
         "femmi_ridge_greeting",
         false,
         "femmi_trail_guard",
         "femmi_flock_call",
         "femmi_quarry_rhythm"
      );
      girl(
         "makima",
         10702139,
         var1,
         "makima_adjust_tie",
         "makima_survey",
         "shiver",
         "makima_quiet_smile",
         false,
         "makima_contract",
         "makima_order",
         "makima_formation"
      );
      girl("nyx", 12421821, var1, "think_pose", "common_hand_on_heart", "shiver", "nod_smile", false, "stargaze", "smell_flower", "common_hands_behind");
      girl(
         "skelliga",
         4767152,
         var1,
         "common_hands_behind",
         "common_hand_on_heart",
         "shiver",
         "common_hand_on_heart",
         false,
         "think_pose",
         "nod_smile",
         "wave_return"
      );
      girl("kaboom", 8571226, var0, "laugh", "common_hand_on_heart", "shiver", "wave_return", true, "common_catch_butterfly", "common_ok_sign", "laugh");
   }

   static GA archive(Gx g, float s) {
      Gw var2 = new Gw(150);
      var2.cut(0, g.temper() == Gy.PROUD ? GG.SIDE : GG.OVER_GIRL, s)
         .stage(0, 1.5)
         .fx(0, GC.DESATURATE, 0.4F, 160)
         .face(0, "THOUGHTFUL", 160)
         .fx(30, GC.GLITCH, 0.25F, 8);
      int var3 = var2.gesture(8, g.think());
      var2.shot(var3, GG.GIRL_CLOSE, s, 0.25F, 60).face(var3, "PET", 120);
      return var2.act();
   }

   static void add(List<GA> acts, List<String> lines, List<Boolean> memory, GA act, String line, boolean isMemory) {
      acts.add(act);
      lines.add(line);
      memory.add(isMemory);
   }

   static GA lightsOut(float s) {
      Gw var1 = new Gw(190);
      var1.fx(0, GC.DESATURATE, 1.0F, 60)
         .face(10, "SLEEP", 800)
         .fx(10, GC.GLITCH, 0.8F, 8)
         .fx(10, GC.POWER_FADE, 0.85F, 80)
         .fx(30, GC.BARS, 0.16F, 80)
         .shot(36, GG.WIDE, s, 6.0F * s, 90)
         .slowHeartbeat(44, 0.0F, 0, 0)
         .fx(140, GC.SHUTDOWN, 1.0F, 26)
         .fx(168, GC.FADE_OUT, 1.0F, 8);
      return var1.act();
   }

   public static String titleKey(String girl) {
      return "bonfie.dismantle." + (girl) + ".title";
   }

   public static GE reel(String key, List<String> recalls) {
      Gx var2 = GIRLS.get(key);
      if (var2 == null) {
         return null;
      } else {
         int var3 = Math.min(3, recalls == null ? 0 : recalls.size());
         float var4 = (key.hashCode() & 1) == 0 ? 1.0F : -1.0F;
         ArrayList<GA> var5 = new ArrayList();
         ArrayList<java.lang.String> var6 = new ArrayList();
         ArrayList<java.lang.Boolean> var7 = new ArrayList();
         add(var5, var6, var7, realise(var2, var4), lineKey(key, 1), false);
         add(var5, var6, var7, plead(var2, var4), lineKey(key, 2), false);
         add(var5, var6, var7, archive(var2, var4), lineKey(key, 3), false);

         for (int var8 = 0; var8 < var3; var8++) {
            add(var5, var6, var7, recall(var2, var4, var8), (String)recalls.get(var8), true);
         }

         add(var5, var6, var7, accept(var2, var4), lineKey(key, 4), false);
         add(var5, var6, var7, failing(var2, var4), lineKey(key, 5), false);
         add(var5, var6, var7, lastWords(var2, var4), lineKey(key, 6), false);
         add(var5, var6, var7, lightsOut(var4), null, false);
         return new GE(List.copyOf(var5), Collections.unmodifiableList(var6), titleKey(key), captionKey(key), var2.accent(), 1.5, List.copyOf(var7), true);
      }
   }

   static GA failing(Gx g, float s) {
      Gw var2 = new Gw(180);
      boolean var3 = g.temper() == Gy.MACHINE;
      var2.cut(0, GG.GIRL_EYES, s)
         .stage(0, 1.5)
         .fx(0, GC.DESATURATE, 0.7F, 200)
         .fx(0, GC.POWER_FADE, 0.35F, 140)
         .fx(10, GC.SPARKS, var3 ? 1.4F : 1.0F, 220)
         .fx(20, GC.CAPTION, 0.0F, 170)
         .fx(24, GC.GLITCH, 0.7F, 16)
         .face(0, "FEAR", 90)
         .cry(90, 300);
      int var4 = var2.gesture(8, g.fail());
      if (!"shiver".equals(g.fail())) {
         var2.gesture(var4 + 4, "shiver");
      }

      var2.shot(80, g.temper() == Gy.PROUD ? GG.SIDE : GG.LOW_GIRL, -s, 0.0F, 60);
      if (var3) {
         var2.fx(120, GC.GLITCH, 1.0F, 20).fx(122, GC.SHAKE, 0.2F, 10);
      }

      return var2.act();
   }

   Gz() {
   }
}
