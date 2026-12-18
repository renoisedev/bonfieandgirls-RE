package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.ArrayList;
import java.util.List;

public final class GH {
   private static final double CHEEK = 0.95;
   private static final double HUG = 0.85;
   private static final List<GF> SCRIPTS = new ArrayList<>();
   public static final String HAND = "hand:";
   public static final String ALWAYS_SUFFIX = "+intro";
   private static final double KNEEL = 1.0;
   private static final double PAT = 1.1;

   private static GB player(int t, String clip) {
      return new GB(t, GD.PLAYER, clip, 0.0F, 0.0F, 0);
   }

   private static GA act(int min, GB... beats) {
      return new GA(min, List.of(beats));
   }

   public static List<GF> all() {
      return SCRIPTS;
   }

   public static int beatsEnd(GA act) {
      int var1 = act.minTicks();

      for (GB var3 : act.beats()) {
         int var4 = var3.kind() == GD.SHOT ? Math.max(var3.dur(), 0) : 0;
         var1 = Math.max(var1, var3.tick() + var4 + 10);
      }

      return var1;
   }

   private static GB cut(int t, GG shot, float side, float b) {
      return shot(t, shot, side, b, 0);
   }

   private static void add(byte girl, int scene, String id, int accent, double stand, GA... acts) {
      SCRIPTS.add(new GF(girl, scene, id, accent, stand, List.of(acts)));
   }

   private static GB cut(int t, GG shot, float side) {
      return shot(t, shot, side, 0.0F, 0);
   }

   private GH() {
   }

   static {
      byte var0 = 2;
      boolean var1 = false;
      boolean var2 = true;
      byte var3 = 3;
      byte var4 = 4;
      byte var5 = 5;
      byte var6 = 6;
      byte var7 = 7;
      add(
         (byte)2,
         1,
         "bonfie",
         12946431,
         1.6,
         act(
            120,
            cut(0, GG.WIDE, 1.0F, 14.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            fx(0, GC.PETALS, 1.0F, 2400),
            face(4, "BLUSH", 200),
            gesture(16, "bonfie_shy_hide"),
            shot(70, GG.OVER_PLAYER, -1.0F, 0.0F, 40),
            blush(70, 200)
         ),
         act(
            140,
            cut(0, GG.GIRL_CLOSE, 1.0F, 0.18F),
            gesture(8, "common_hand_on_heart"),
            face(8, "THOUGHTFUL", 120),
            fx(30, GC.HEARTBEAT, 1.0F, 90),
            fx(40, GC.CAPTION, 0.0F, 120),
            shot(100, GG.OVER_GIRL, 1.0F, 0.0F, 50),
            player(104, "prelude_hand_heart")
         ),
         act(
            150,
            cut(0, GG.HANDS, -1.0F),
            hand(0, "bonfie"),
            handGirl(2),
            handPlayer(2, "bonfie"),
            face(10, "HAPPY", 160),
            fx(36, GC.SPARKLE, 1.0F, 120),
            shot(70, GG.SIDE, -1.0F, 0.0F, 50),
            blush(70, 200),
            gesture(118, "bonfie_shy_sway")
         ),
         act(
            170,
            cut(0, GG.GIRL_EYES, 1.0F),
            face(0, "FLIRT", 220),
            fx(10, GC.TINT, 0.7F, 260),
            stage(28, 0.85),
            cut(28, GG.ORBIT, 1.0F, 120.0F),
            gesture(30, "her_hug_long"),
            player(30, "her_hug_long"),
            fx(50, GC.HEART_BURST, 1.0F, 40),
            fx(52, GC.SHAKE, 0.25F, 16),
            fx(70, GC.HEARTS, 1.2F, 140),
            blush(40, 240),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)2,
         2,
         "bonfie",
         12946431,
         1.6,
         act(
            120,
            cut(0, GG.LOW_GIRL, 1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            gesture(14, "bonfie_reach_up"),
            face(14, "HAPPY", 160),
            fx(20, GC.SPARKLE, 1.0F, 140),
            shot(60, GG.WIDE, -1.0F, -16.0F, 60)
         ),
         act(
            140,
            cut(0, GG.GIRL_CLOSE, -1.0F, 0.15F),
            face(4, "SURPRISE", 50),
            gesture(8, "bonfie_shy_sway"),
            blush(20, 220),
            face(60, "LAUGH", 60),
            gesture(64, "laugh"),
            shot(90, GG.OVER_GIRL, -1.0F, 0.0F, 40)
         ),
         act(
            200,
            cut(0, GG.GIRL_CLOSE, 1.0F, 0.1F),
            gesture(6, "common_hand_on_heart"),
            fx(10, GC.HEARTBEAT, 1.2F, 110),
            fx(24, GC.CAPTION, 0.0F, 120),
            cut(72, GG.HANDS, 1.0F),
            hand(72, "bonfie"),
            handGirl(74),
            handPlayer(74, "bonfie"),
            face(80, "BLUSH", 160),
            shot(130, GG.OVER_PLAYER, 1.0F, 0.0F, 40)
         ),
         act(
            170,
            cut(0, GG.HIGH, 1.0F),
            face(0, "FLIRT", 220),
            stage(20, 0.85),
            cut(20, GG.ORBIT, -1.0F, -140.0F),
            gesture(22, "her_hug_long"),
            player(22, "her_hug_long"),
            fx(40, GC.FLASH, 0.6F, 16),
            fx(42, GC.HEART_BURST, 1.2F, 40),
            fx(44, GC.SHAKE, 0.35F, 18),
            fx(60, GC.PETALS, 1.5F, 200),
            fx(70, GC.HEARTS, 1.0F, 120),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)2,
         3,
         "bonfie",
         12946431,
         1.6,
         act(
            120,
            cut(0, GG.GIRL_EYES, -1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.GLITCH, 1.0F, 26),
            fx(10, GC.TITLE, 0.0F, 0),
            face(6, "SURPRISE", 60),
            fx(30, GC.CAPTION, 0.0F, 140),
            gesture(40, "think_pose"),
            shot(50, GG.GIRL_CLOSE, -1.0F, 0.2F, 60)
         ),
         act(
            140,
            cut(0, GG.SIDE, 1.0F),
            gesture(6, "bonfie_cheek_poke"),
            face(6, "SLY_GAZE", 160),
            fx(20, GC.SPARKLE, 0.8F, 120),
            shot(80, GG.OVER_PLAYER, 1.0F, 0.0F, 40),
            gesture(84, "wink")
         ),
         act(
            140,
            cut(0, GG.GIRL_CLOSE, 1.0F, 0.12F),
            blush(0, 260),
            face(0, "BLUSH", 140),
            gesture(10, "bonfie_shy_hide"),
            fx(20, GC.TINT, 0.5F, 140),
            shot(80, GG.PLAYER_CLOSE, 1.0F, 0.0F, 30),
            stage(80, 0.95),
            player(84, "prelude_cheek"),
            cut(100, GG.PROFILE_CLOSE, 1.0F),
            gesture(100, "common_cheek_squint"),
            face(100, "SLY_GAZE", 120)
         ),
         act(
            160,
            cut(0, GG.OVER_PLAYER, -1.0F),
            face(0, "FLIRT", 200),
            gesture(10, "air_kiss"),
            fx(30, GC.HEART_BURST, 1.0F, 40),
            fx(32, GC.HEARTBEAT, 1.4F, 80),
            shot(60, GG.ORBIT, 1.0F, 90.0F, 120),
            gesture(70, "bonfie_draw_heart"),
            fx(90, GC.HEARTS, 1.3F, 120),
            fx(140, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)0,
         1,
         "rubie",
         16732014,
         1.6,
         act(
            110,
            cut(0, GG.LOW_GIRL, -1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            gesture(10, "rubie_knuckle_crack"),
            face(10, "SQUINT_STRONG", 80),
            fx(40, GC.SHAKE, 0.15F, 10),
            shot(60, GG.GIRL_CLOSE, -1.0F, 0.2F, 30),
            face(60, "SLY_GAZE", 100)
         ),
         act(
            140,
            cut(0, GG.SIDE, -1.0F),
            gesture(6, "rubie_eye_roll"),
            face(6, "EYE_ROLL", 56),
            gesture(70, "rubie_fix_ears"),
            blush(70, 200),
            face(70, "BLUSH", 120),
            shot(80, GG.OVER_PLAYER, -1.0F, 0.0F, 40)
         ),
         act(
            170,
            cut(0, GG.HANDS, 1.0F),
            hand(0, "rubie"),
            handGirl(2),
            handPlayer(2, "rubie"),
            fx(6, GC.CAPTION, 0.0F, 120),
            fx(10, GC.HEARTBEAT, 1.0F, 100),
            shot(60, GG.OVER_GIRL, 1.0F, 0.0F, 40),
            face(60, "THOUGHTFUL", 80),
            gesture(118, "rubie_shrug")
         ),
         act(
            170,
            cut(0, GG.GIRL_EYES, -1.0F),
            face(0, "SQUINT_STRONG", 40),
            face(40, "BLUSH", 200),
            stage(40, 1.1),
            cut(40, GG.SIDE, 1.0F),
            gesture(42, "pat_me_scene"),
            player(42, "pat_me"),
            fx(70, GC.HEARTS, 0.9F, 140),
            shot(80, GG.ORBIT, 1.0F, 70.0F, 90),
            blush(60, 240),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)0,
         2,
         "rubie",
         16732014,
         1.6,
         act(
            110,
            cut(0, GG.WIDE, -1.0F, 18.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            gesture(8, "rubie_tap_foot"),
            face(8, "EYE_ROLL", 50),
            shot(56, GG.GIRL_CLOSE, 1.0F, 0.15F, 30),
            face(60, "SLY_GAZE", 100)
         ),
         act(
            130,
            cut(0, GG.OVER_PLAYER, 1.0F),
            gesture(6, "rubie_shrug"),
            face(30, "SURPRISE", 40),
            blush(30, 200),
            fx(32, GC.SHAKE, 0.2F, 10),
            gesture(60, "laugh"),
            face(60, "LAUGH", 60),
            shot(80, GG.SIDE, 1.0F, 0.0F, 40)
         ),
         act(
            130,
            cut(0, GG.LOW_GIRL, 1.0F),
            gesture(6, "rubie_finger_guns"),
            face(6, "SLY_GAZE", 100),
            fx(20, GC.CAPTION, 0.0F, 110),
            fx(24, GC.GLITCH, 0.6F, 14),
            shot(60, GG.PLAYER_CLOSE, -1.0F, 0.0F, 30),
            player(64, "prelude_hand_heart")
         ),
         act(
            170,
            cut(0, GG.GIRL_EYES, 1.0F),
            face(0, "FLIRT", 220),
            gesture(4, "wink"),
            stage(36, 0.85),
            cut(36, GG.ORBIT, -1.0F, -160.0F),
            gesture(38, "her_hug_long"),
            player(38, "her_hug_long"),
            fx(50, GC.SHAKE, 0.45F, 20),
            fx(50, GC.FLASH, 0.5F, 12),
            fx(54, GC.HEART_BURST, 1.3F, 40),
            fx(80, GC.HEARTS, 1.1F, 120),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)0,
         3,
         "rubie",
         16732014,
         1.6,
         act(
            110,
            cut(0, GG.HIGH, 1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            gesture(10, "rubie_bunny_hop"),
            face(10, "HAPPY", 80),
            shot(50, GG.GIRL_CLOSE, 1.0F, 0.15F, 40),
            face(60, "SLY_GAZE", 100)
         ),
         act(
            140,
            cut(0, GG.GIRL_EYES, 1.0F),
            fx(0, GC.GLITCH, 0.8F, 18),
            face(4, "SURPRISE", 50),
            fx(20, GC.CAPTION, 0.0F, 120),
            fx(24, GC.HEARTBEAT, 1.2F, 100),
            shot(40, GG.SIDE, -1.0F, 0.0F, 50),
            gesture(60, "rubie_fix_ears"),
            blush(60, 200)
         ),
         act(
            190,
            cut(0, GG.OVER_GIRL, -1.0F),
            gesture(4, "rubie_peace_sign"),
            face(4, "HAPPY", 100),
            cut(58, GG.HANDS, -1.0F),
            hand(58, "rubie"),
            handGirl(60),
            handPlayer(60, "rubie"),
            shot(110, GG.OVER_PLAYER, -1.0F, 0.0F, 40),
            face(110, "BLUSH", 120)
         ),
         act(
            170,
            cut(0, GG.LOW_GIRL, -1.0F),
            face(0, "SLY_GAZE", 60),
            gesture(4, "wink"),
            stage(40, 1.0),
            cut(40, GG.HIGH, -1.0F),
            gesture(42, "pet_kneel_long"),
            player(42, "pet"),
            face(60, "BLUSH", 200),
            blush(60, 240),
            fx(70, GC.HEARTS, 1.0F, 140),
            shot(90, GG.ORBIT, -1.0F, -80.0F, 80),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)1,
         1,
         "marie",
         9419007,
         1.8,
         act(
            110,
            cut(0, GG.SIDE, 1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            gesture(8, "marie_check_pulse"),
            face(8, "THOUGHTFUL", 80),
            fx(30, GC.CAPTION, 0.0F, 120),
            shot(60, GG.OVER_GIRL, 1.0F, 0.0F, 40),
            player(66, "prelude_hand_heart")
         ),
         act(
            140,
            cut(0, GG.GIRL_CLOSE, 1.0F, 0.15F),
            face(0, "SAD", 80),
            gesture(10, "marie_tie_adjust"),
            fx(40, GC.HEARTBEAT, 0.8F, 100),
            face(90, "BLUSH", 120),
            blush(90, 160)
         ),
         act(
            140,
            cut(0, GG.WIDE, -1.0F, 12.0F),
            gesture(6, "marie_roll_sleeves"),
            face(6, "NEUTRAL", 60),
            fx(20, GC.GLITCH, 0.5F, 14),
            shot(70, GG.LOW_GIRL, -1.0F, 0.0F, 50),
            gesture(80, "marie_tie_adjust"),
            face(80, "SLY_GAZE", 140)
         ),
         act(
            170,
            cut(0, GG.GIRL_EYES, -1.0F),
            face(0, "FLIRT", 220),
            fx(8, GC.TINT, 0.5F, 220),
            gesture(10, "marie_neck_stretch"),
            shot(40, GG.ORBIT, -1.0F, -120.0F, 130),
            gesture(80, "gift_soft"),
            gesture(110, "wink"),
            fx(110, GC.HEART_BURST, 0.9F, 40),
            fx(120, GC.PETALS, 1.0F, 200),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)1,
         2,
         "marie",
         9419007,
         1.6,
         act(
            110,
            cut(0, GG.OVER_PLAYER, 1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            gesture(8, "marie_hands_hips"),
            face(8, "NEUTRAL", 80),
            shot(60, GG.GIRL_CLOSE, 1.0F, 0.1F, 40),
            gesture(70, "think_pose")
         ),
         act(
            140,
            cut(0, GG.SIDE, -1.0F),
            face(0, "THOUGHTFUL", 100),
            fx(20, GC.CAPTION, 0.0F, 120),
            fx(24, GC.HEARTBEAT, 1.0F, 100),
            gesture(40, "marie_check_pulse"),
            blush(80, 200),
            face(90, "BLUSH", 120),
            shot(90, GG.GIRL_EYES, -1.0F, 0.0F, 40)
         ),
         act(
            150,
            cut(0, GG.HANDS, 1.0F),
            hand(0, "marie"),
            handGirl(2),
            handPlayer(2, "marie"),
            face(10, "HAPPY", 120),
            shot(70, GG.OVER_GIRL, 1.0F, 0.0F, 40),
            gesture(118, "nod_smile")
         ),
         act(
            170,
            cut(0, GG.GIRL_CLOSE, -1.0F, 0.2F),
            face(0, "BLUSH", 60),
            stage(30, 1.0),
            cut(30, GG.HIGH, 1.0F),
            gesture(32, "pet_kneel_long"),
            player(32, "pet"),
            face(50, "PET", 200),
            blush(50, 240),
            fx(60, GC.TINT, 0.5F, 200),
            shot(80, GG.ORBIT, 1.0F, 90.0F, 90),
            fx(80, GC.HEARTS, 0.8F, 120),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)1,
         3,
         "marie",
         9419007,
         1.6,
         act(
            120,
            cut(0, GG.GIRL_EYES, 1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.GLITCH, 1.2F, 30),
            fx(14, GC.TITLE, 0.0F, 0),
            face(4, "SURPRISE", 50),
            fx(40, GC.CAPTION, 0.0F, 140),
            gesture(50, "marie_check_pulse"),
            shot(60, GG.SIDE, 1.0F, 0.0F, 50)
         ),
         act(
            140,
            cut(0, GG.OVER_PLAYER, -1.0F),
            face(0, "THOUGHTFUL", 80),
            gesture(10, "marie_tie_adjust"),
            fx(30, GC.HEARTBEAT, 1.2F, 110),
            face(80, "SLY_GAZE", 120),
            shot(80, GG.GIRL_CLOSE, -1.0F, 0.2F, 40)
         ),
         act(
            150,
            cut(0, GG.HANDS, -1.0F),
            hand(0, "marie"),
            handGirl(2),
            handPlayer(2, "marie"),
            face(8, "BLUSH", 140),
            blush(8, 220),
            fx(40, GC.GLITCH, 0.4F, 10),
            fx(42, GC.SPARKLE, 1.0F, 100),
            shot(70, GG.PROFILE_CLOSE, -1.0F, 0.0F, 40)
         ),
         act(
            170,
            cut(0, GG.LOW_GIRL, 1.0F),
            face(0, "FLIRT", 220),
            gesture(4, "marie_hands_hips"),
            stage(50, 0.85),
            cut(50, GG.ORBIT, 1.0F, 150.0F),
            gesture(52, "her_hug_long"),
            player(52, "her_hug_long"),
            fx(66, GC.SHAKE, 0.3F, 16),
            fx(68, GC.HEART_BURST, 1.1F, 40),
            fx(90, GC.HEARTS, 1.0F, 110),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)3,
         1,
         "elora",
         16757575,
         1.6,
         act(
            110,
            cut(0, GG.WIDE, 1.0F, -14.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            gesture(10, "elora_hip_sway"),
            face(10, "SLY_GAZE", 120),
            fx(20, GC.PETALS, 0.8F, 2400),
            shot(70, GG.GIRL_CLOSE, 1.0F, 0.15F, 40)
         ),
         act(
            140,
            cut(0, GG.OVER_PLAYER, 1.0F),
            gesture(6, "common_squint_look"),
            face(6, "SQUINT_STRONG", 70),
            shot(70, GG.GIRL_EYES, 1.0F, 0.0F, 40),
            face(80, "SLY_GAZE", 100)
         ),
         act(
            200,
            cut(0, GG.SIDE, -1.0F),
            gesture(6, "elora_twirl_lock"),
            fx(10, GC.CAPTION, 0.0F, 110),
            face(20, "HAPPY", 100),
            cut(72, GG.HANDS, -1.0F),
            hand(72, "elora"),
            handGirl(74),
            handPlayer(74, "elora"),
            blush(100, 200),
            shot(110, GG.OVER_GIRL, -1.0F, 0.0F, 40)
         ),
         act(
            170,
            cut(0, GG.GIRL_CLOSE, -1.0F, 0.2F),
            gesture(4, "common_cheek_squint"),
            face(4, "SLY_GAZE", 100),
            stage(100, 1.1),
            cut(100, GG.SIDE, 1.0F),
            gesture(102, "pat_me_scene"),
            player(102, "pat_me"),
            face(110, "PET", 160),
            fx(110, GC.HEARTS, 0.8F, 100),
            fx(110, GC.TINT, 0.4F, 120),
            fx(160, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)3,
         2,
         "elora",
         16757575,
         1.6,
         act(
            110,
            cut(0, GG.LOW_GIRL, 1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            gesture(10, "elora_hair_flip"),
            face(10, "EYE_ROLL", 56),
            shot(60, GG.GIRL_CLOSE, 1.0F, 0.12F, 40),
            face(70, "SLY_GAZE", 100)
         ),
         act(
            140,
            cut(0, GG.OVER_GIRL, 1.0F),
            gesture(6, "elora_fan_self"),
            face(6, "HAPPY", 80),
            shot(60, GG.SIDE, 1.0F, 0.0F, 40),
            gesture(70, "elora_pout"),
            face(70, "FLIRT", 100)
         ),
         act(
            140,
            cut(0, GG.GIRL_EYES, -1.0F),
            gesture(4, "elora_lip_trace"),
            face(4, "SQUINT_STRONG", 70),
            fx(10, GC.TINT, 0.5F, 160),
            fx(30, GC.CAPTION, 0.0F, 110),
            shot(70, GG.OVER_PLAYER, -1.0F, 0.0F, 40),
            gesture(80, "elora_finger_beckon"),
            player(90, "prelude_hand_heart")
         ),
         act(
            170,
            cut(0, GG.PROFILE_CLOSE, 1.0F),
            face(0, "FLIRT", 220),
            gesture(6, "elora_shoulder_kiss"),
            shot(40, GG.ORBIT, 1.0F, 140.0F, 120),
            gesture(70, "blow_kiss"),
            fx(90, GC.HEART_BURST, 1.2F, 40),
            fx(92, GC.HEARTBEAT, 1.4F, 70),
            fx(94, GC.SHAKE, 0.2F, 12),
            fx(100, GC.HEARTS, 1.1F, 100),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)3,
         3,
         "elora",
         16757575,
         1.6,
         act(
            110,
            cut(0, GG.WIDE, -1.0F, 16.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            gesture(8, "elora_hip_sway"),
            face(8, "SLY_GAZE", 100),
            shot(70, GG.LOW_GIRL, -1.0F, 0.0F, 40)
         ),
         act(
            140,
            cut(0, GG.GIRL_CLOSE, -1.0F, 0.15F),
            face(0, "SAD", 90),
            gesture(10, "think_pose"),
            shot(80, GG.SIDE, -1.0F, 0.0F, 40),
            face(90, "BLUSH", 120),
            blush(90, 200)
         ),
         act(
            140,
            cut(0, GG.GIRL_EYES, 1.0F),
            fx(0, GC.GLITCH, 0.6F, 14),
            face(4, "SURPRISE", 40),
            fx(10, GC.CAPTION, 0.0F, 120),
            fx(14, GC.HEARTBEAT, 1.3F, 110),
            gesture(20, "elora_heart_hands"),
            face(20, "HAPPY", 100),
            cut(82, GG.HANDS, 1.0F),
            hand(82, "elora"),
            handGirl(84),
            handPlayer(84, "elora"),
            shot(130, GG.OVER_GIRL, 1.0F, 0.0F, 40)
         ),
         act(
            170,
            cut(0, GG.OVER_PLAYER, 1.0F),
            face(0, "FLIRT", 220),
            gesture(4, "elora_finger_beckon"),
            stage(50, 0.85),
            cut(50, GG.ORBIT, -1.0F, -150.0F),
            gesture(52, "her_hug_long"),
            player(52, "her_hug_long"),
            fx(66, GC.HEART_BURST, 1.1F, 40),
            fx(68, GC.SHAKE, 0.25F, 14),
            fx(80, GC.PETALS, 1.3F, 200),
            fx(90, GC.HEARTS, 1.0F, 110),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)4,
         1,
         "frenni",
         16755021,
         1.6,
         act(
            120,
            cut(0, GG.WIDE, 1.0F, 12.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            fx(0, GC.PETALS, 0.8F, 2400),
            gesture(10, "frenni_wave_slow"),
            face(10, "BLUSH", 160),
            blush(10, 200),
            shot(70, GG.GIRL_CLOSE, 1.0F, 0.15F, 40),
            gesture(80, "frenni_pillow_hands")
         ),
         act(
            150,
            cut(0, GG.SIDE, 1.0F),
            gesture(6, "frenni_hug_self"),
            face(6, "THOUGHTFUL", 100),
            fx(20, GC.TINT, 0.4F, 160),
            shot(80, GG.OVER_PLAYER, 1.0F, 0.0F, 40),
            face(90, "HAPPY", 100)
         ),
         act(
            220,
            cut(0, GG.GIRL_EYES, -1.0F),
            fx(4, GC.CAPTION, 0.0F, 120),
            fx(10, GC.HEARTBEAT, 1.0F, 100),
            gesture(10, "frenni_honey_paw"),
            face(10, "BLUSH", 140),
            blush(10, 220),
            cut(96, GG.HANDS, -1.0F),
            hand(96, "frenni"),
            handGirl(98),
            handPlayer(98, "frenni"),
            shot(150, GG.SIDE, -1.0F, 0.0F, 40)
         ),
         act(
            170,
            cut(0, GG.OVER_GIRL, -1.0F),
            face(0, "FLIRT", 60),
            gesture(4, "frenni_sway"),
            stage(46, 0.85),
            cut(46, GG.ORBIT, 1.0F, 130.0F),
            gesture(48, "her_hug_long"),
            player(48, "her_hug_long"),
            face(60, "BLUSH", 200),
            blush(60, 240),
            fx(62, GC.HEART_BURST, 1.0F, 40),
            fx(80, GC.HEARTS, 1.2F, 120),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)4,
         2,
         "frenni",
         16755021,
         1.6,
         act(
            130,
            cut(0, GG.WIDE, -1.0F, 10.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            fx(0, GC.PETALS, 0.6F, 2400),
            gesture(12, "frenni_pillow_hands"),
            face(12, "THOUGHTFUL", 120),
            shot(70, GG.GIRL_CLOSE, -1.0F, 0.15F, 40),
            blush(70, 180)
         ),
         act(
            150,
            cut(0, GG.SIDE, -1.0F),
            gesture(6, "frenni_sway"),
            face(6, "HAPPY", 120),
            fx(20, GC.TINT, 0.45F, 160),
            fx(40, GC.CAPTION, 0.0F, 120),
            shot(90, GG.OVER_PLAYER, -1.0F, 0.0F, 40)
         ),
         act(
            200,
            cut(0, GG.GIRL_EYES, 1.0F),
            face(0, "BLUSH", 160),
            blush(0, 240),
            fx(8, GC.HEARTBEAT, 1.1F, 110),
            gesture(10, "common_hand_on_heart"),
            cut(90, GG.HANDS, 1.0F),
            hand(90, "frenni"),
            handGirl(92),
            handPlayer(92, "frenni"),
            shot(150, GG.SIDE, 1.0F, 0.0F, 40)
         ),
         act(
            170,
            cut(0, GG.OVER_GIRL, 1.0F),
            face(0, "FLIRT", 80),
            gesture(4, "frenni_honey_paw"),
            stage(46, 0.85),
            cut(46, GG.ORBIT, -1.0F, -130.0F),
            gesture(48, "her_hug_long"),
            player(48, "her_hug_long"),
            face(60, "BLUSH", 200),
            blush(60, 240),
            fx(62, GC.HEART_BURST, 1.0F, 40),
            fx(80, GC.HEARTS, 1.2F, 120),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)4,
         3,
         "frenni",
         16755021,
         1.6,
         act(
            130,
            cut(0, GG.LOW_GIRL, 1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            fx(0, GC.PETALS, 0.7F, 2400),
            gesture(10, "frenni_sway"),
            face(10, "FLIRT", 100),
            shot(70, GG.GIRL_CLOSE, 1.0F, 0.15F, 40),
            blush(70, 180)
         ),
         act(
            150,
            cut(0, GG.OVER_GIRL, -1.0F),
            gesture(6, "frenni_honey_paw"),
            face(6, "HAPPY", 100),
            fx(20, GC.TINT, 0.45F, 160),
            fx(40, GC.CAPTION, 0.0F, 120),
            shot(90, GG.SIDE, -1.0F, 0.0F, 40),
            face(100, "BLUSH", 120),
            blush(100, 200)
         ),
         act(
            200,
            cut(0, GG.GIRL_EYES, -1.0F),
            face(0, "BLUSH", 160),
            blush(0, 240),
            fx(8, GC.HEARTBEAT, 1.2F, 110),
            gesture(10, "common_hand_on_heart"),
            cut(90, GG.HANDS, -1.0F),
            hand(90, "frenni"),
            handGirl(92),
            handPlayer(92, "frenni"),
            shot(150, GG.OVER_PLAYER, -1.0F, 0.0F, 40)
         ),
         act(
            170,
            cut(0, GG.PROFILE_CLOSE, 1.0F),
            face(0, "FLIRT", 80),
            gesture(4, "blow_kiss"),
            stage(46, 0.85),
            cut(46, GG.ORBIT, 1.0F, 140.0F),
            gesture(48, "her_hug_long"),
            player(48, "her_hug_long"),
            face(60, "BLUSH", 200),
            blush(60, 240),
            fx(62, GC.HEART_BURST, 1.1F, 40),
            fx(64, GC.SHAKE, 0.2F, 12),
            fx(80, GC.HEARTS, 1.2F, 120),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)4,
         4,
         "frenni",
         16755021,
         1.6,
         act(
            130,
            cut(0, GG.WIDE, 1.0F, 10.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            fx(0, GC.PETALS, 0.5F, 2400),
            gesture(10, "frenni_pillow_hands"),
            face(10, "HAPPY", 120),
            shot(70, GG.GIRL_CLOSE, 1.0F, 0.15F, 40),
            blush(70, 160)
         ),
         act(
            150,
            cut(0, GG.SIDE, 1.0F),
            gesture(6, "frenni_sway"),
            face(6, "THOUGHTFUL", 100),
            fx(20, GC.TINT, 0.5F, 160),
            fx(40, GC.CAPTION, 0.0F, 120),
            shot(90, GG.OVER_PLAYER, 1.0F, 0.0F, 40),
            face(100, "BLUSH", 120),
            blush(100, 200)
         ),
         act(
            200,
            cut(0, GG.GIRL_EYES, 1.0F),
            face(0, "BLUSH", 160),
            blush(0, 240),
            fx(8, GC.HEARTBEAT, 1.0F, 110),
            gesture(10, "frenni_honey_paw"),
            cut(90, GG.HANDS, 1.0F),
            hand(90, "frenni"),
            handGirl(92),
            handPlayer(92, "frenni"),
            shot(150, GG.SIDE, 1.0F, 0.0F, 40)
         ),
         act(
            170,
            cut(0, GG.OVER_GIRL, -1.0F),
            face(0, "FLIRT", 80),
            gesture(4, "frenni_hug_self"),
            stage(46, 0.85),
            cut(46, GG.ORBIT, -1.0F, -140.0F),
            gesture(48, "her_hug_long"),
            player(48, "her_hug_long"),
            face(60, "BLUSH", 200),
            blush(60, 240),
            fx(62, GC.HEART_BURST, 1.0F, 40),
            fx(80, GC.HEARTS, 1.2F, 120),
            fx(150, GC.BARS, 0.14F, 30)
         )
      );
      add(
         (byte)5,
         1,
         "celestia",
         13476351,
         1.65,
         act(
            125,
            cut(0, GG.WIDE, 1.0F, 14.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            face(8, "THOUGHTFUL", 120),
            gesture(12, "celestia_crown_adjust"),
            fx(26, GC.SPARKLE, 0.7F, 130),
            shot(68, GG.GIRL_CLOSE, 1.0F, 0.14F, 44)
         ),
         act(
            140,
            cut(0, GG.OVER_PLAYER, -1.0F),
            face(6, "HAPPY", 145),
            gesture(10, "celestia_regal_hands"),
            fx(30, GC.CAPTION, 0.0F, 110),
            shot(74, GG.OVER_GIRL, -1.0F, 0.0F, 45),
            player(82, "prelude_hand_heart")
         ),
         act(
            145,
            cut(0, GG.GIRL_EYES, 1.0F),
            face(4, "FLIRT", 155),
            gesture(12, "celestia_beckon"),
            fx(26, GC.PETALS, 0.7F, 150),
            shot(56, GG.ORBIT, 1.0F, 48.0F, 62),
            fx(80, GC.TINT, 0.45F, 105),
            fx(120, GC.BARS, 0.14F, 25)
         )
      );
      add(
         (byte)5,
         2,
         "celestia",
         13476351,
         1.65,
         act(
            125,
            cut(0, GG.LOW_GIRL, -1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            face(8, "SLY_GAZE", 125),
            gesture(12, "celestia_glove"),
            shot(66, GG.SIDE, 1.0F, 0.0F, 48)
         ),
         act(
            140,
            cut(0, GG.GIRL_CLOSE, -1.0F, 0.16F),
            face(6, "THOUGHTFUL", 130),
            gesture(10, "celestia_regal_hands"),
            fx(28, GC.CAPTION, 0.0F, 100),
            shot(70, GG.PLAYER_CLOSE, -1.0F, 0.0F, 48),
            player(82, "prelude_hand_heart")
         ),
         act(
            145,
            cut(0, GG.OVER_PLAYER, 1.0F),
            face(4, "HAPPY", 155),
            gesture(12, "celestia_beckon"),
            fx(24, GC.HEARTBEAT, 0.8F, 100),
            shot(56, GG.ORBIT, -1.0F, -52.0F, 62),
            fx(84, GC.SPARKLE, 0.8F, 90),
            fx(120, GC.BARS, 0.14F, 25)
         )
      );
      add(
         (byte)5,
         3,
         "celestia",
         13476351,
         1.65,
         act(
            120,
            cut(0, GG.HIGH, 1.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            face(8, "HAPPY", 120),
            gesture(12, "celestia_hair_sweep"),
            shot(64, GG.GIRL_CLOSE, -1.0F, 0.1F, 44)
         ),
         act(
            140,
            cut(0, GG.SIDE, -1.0F),
            face(6, "SLY_GAZE", 135),
            gesture(10, "celestia_glove"),
            fx(28, GC.CAPTION, 0.0F, 100),
            shot(74, GG.OVER_GIRL, 1.0F, 0.0F, 44),
            player(84, "prelude_hand_heart")
         ),
         act(
            145,
            cut(0, GG.GIRL_EYES, 1.0F),
            face(4, "FLIRT", 145),
            gesture(12, "celestia_regal_hands"),
            fx(26, GC.SPARKLE, 0.65F, 130),
            shot(60, GG.WIDE, -1.0F, 18.0F, 58),
            fx(84, GC.TINT, 0.4F, 85),
            fx(120, GC.BARS, 0.14F, 25)
         )
      );
      add(
         (byte)6,
         1,
         "fexa",
         15893860,
         1.6,
         act(
            120,
            cut(0, GG.WIDE, -1.0F, -18.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            face(6, "SLY_GAZE", 115),
            gesture(10, "fexa_salute"),
            shot(64, GG.GIRL_CLOSE, 1.0F, 0.16F, 42)
         ),
         act(
            135,
            cut(0, GG.OVER_GIRL, -1.0F),
            player(10, "prelude_hand_heart"),
            face(18, "THOUGHTFUL", 70),
            shot(40, GG.SIDE, 1.0F, 0.0F, 38),
            fx(48, GC.CAPTION, 0.0F, 105),
            gesture(80, "fexa_ear_flick"),
            face(82, "HAPPY", 85)
         ),
         act(
            150,
            cut(0, GG.GIRL_CLOSE, 1.0F, 0.12F),
            face(6, "FLIRT", 150),
            gesture(12, "fexa_coin_flip"),
            fx(24, GC.SPARKLE, 0.85F, 100),
            shot(72, GG.ORBIT, 1.0F, 68.0F, 56),
            fx(104, GC.HEARTS, 0.7F, 88),
            fx(125, GC.BARS, 0.14F, 25)
         )
      );
      add(
         (byte)7,
         1,
         "chiku",
         16763733,
         1.6,
         act(
            120,
            cut(0, GG.WIDE, 1.0F, 12.0F),
            fx(0, GC.BARS, 0.1F, 30),
            fx(0, GC.TITLE, 0.0F, 0),
            face(6, "HAPPY", 130),
            gesture(12, "chiku_wipe_apron"),
            shot(62, GG.GIRL_CLOSE, -1.0F, 0.12F, 42)
         ),
         act(
            135,
            cut(0, GG.OVER_PLAYER, 1.0F),
            gesture(10, "chiku_clap"),
            face(12, "LAUGH", 80),
            fx(28, GC.SPARKLE, 0.75F, 110),
            fx(44, GC.CAPTION, 0.0F, 100),
            shot(74, GG.OVER_GIRL, 1.0F, 0.0F, 44),
            player(84, "prelude_hand_heart")
         ),
         act(
            145,
            cut(0, GG.SIDE, -1.0F),
            face(4, "BLUSH", 155),
            blush(6, 155),
            gesture(12, "common_hand_on_heart"),
            fx(30, GC.PETALS, 0.65F, 130),
            shot(60, GG.ORBIT, -1.0F, -48.0F, 60),
            fx(88, GC.HEARTS, 0.75F, 90),
            fx(120, GC.BARS, 0.14F, 25)
         )
      );
   }

   private static GB handGirl(int t) {
      return gesture(t, "prelude_take_hand");
   }

   private static GB face(int t, String emotion, int dur) {
      return new GB(t, GD.FACE, emotion, 0.0F, 0.0F, dur);
   }

   private static GB stage(int t, double distance) {
      return new GB(t, GD.STAGE, "", (float)distance, 0.0F, 0);
   }

   private static GB handPlayer(int t, String girlId) {
      return player(t, GO.playerClip(girlId));
   }

   private static GB blush(int t, int dur) {
      return new GB(t, GD.BLUSH, "", 0.0F, 0.0F, dur);
   }

   public static GF find(byte girl, int scene) {
      for (GF var3 : SCRIPTS) {
         if (var3.girl() == girl && var3.scene() == scene) {
            return var3;
         }
      }

      return null;
   }

   private static GB shot(int t, GG shot, float side, float b, int dur) {
      return new GB(t, GD.SHOT, shot.name(), side, b, dur);
   }

   private static GB hand(int t, String girlId) {
      return new GB(
         t,
         GD.STAGE,
         StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0002\u0001","hand:">(girlId),
         (float)GO.distance(girlId),
         0.0F,
         0
      );
   }

   private static GB gesture(int t, String clip) {
      return new GB(t, GD.GESTURE, clip, 0.0F, 0.0F, 0);
   }

   private static GB fx(int t, GC fx, float a, int dur) {
      return new GB(t, GD.FX, fx.name(), a, 0.0F, dur);
   }
}
