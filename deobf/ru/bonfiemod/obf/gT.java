package ru.bonfiemod.obf;

import net.minecraft.class_1799;
import net.minecraft.class_1802;

public class gT extends iX {
   private static final String[] BONFIE_SHARED = new String[]{"bonfie_twirl", "bonfie_curtsy", "bonfie_reach_up", "bonfie_shy_sway", "bonfie_sparkle_jump"};
   private static final String[] GESTURES = new String[]{
      "wave",
      "wave_return",
      "blow_kiss",
      "air_kiss",
      "wink",
      "nod_smile",
      "think_pose",
      "head_tilt_left",
      "head_tilt_right",
      "warm_hands",
      "fix_hair",
      "fix_dress",
      "stretch",
      "stretch2",
      "shiver",
      "refuse"
   };
   private static final String[] REACTIONS = new String[]{
      "laugh",
      "cry",
      "hug",
      "pet",
      "handshake",
      "kiss",
      "belly_rub",
      "smell_flower",
      "examine_ground",
      "hand_flex",
      "ear_twitch_right",
      "ear_twitch_left",
      "ear_twitch_both",
      "punch_attack"
   };
   private static final String[] FEXA = new String[]{
      "fexa_ear_flick",
      "fexa_prowl",
      "fexa_salute",
      "fexa_swagger",
      "fexa_pounce",
      "fexa_lookout",
      "fexa_coin_flip",
      "fexa_sharpen",
      "fexa_stomp",
      "fexa_knock"
   };
   private static final String[] FRENNI = new String[]{
      "frenni_slow_nod",
      "frenni_hug_self",
      "frenni_sway",
      "frenni_wave_slow",
      "frenni_sleepy",
      "frenni_bee_wave",
      "frenni_berry_pick",
      "frenni_listen",
      "frenni_snow_catch",
      "frenni_moss_touch"
   };
   private static final gS[] CATEGORIES = new gS[]{
      new gS("bonfie.anim_test_screen.1", GESTURES),
      new gS("bonfie.anim_test_screen.2", REACTIONS),
      new gS("bonfie.anim_test_screen.3", gT.ACTIONS),
      new gS("bonfie.anim_test_screen.4", gT.LOOPS),
      new gS("bonfie.anim_test_screen.5", BONFIE_SHARED),
      new gS("bonfie.anim_test_screen.6", gT.CHIKU),
      new gS("bonfie.anim_test_screen.7", FEXA),
      new gS("bonfie.anim_test_screen.8", FRENNI)
   };
   private static final String[] ACTIONS = new String[]{"eat", "eat_cake", "feed_pet", "lean", "look_around", "jump", "pickup_item", "stargaze"};
   private static final String[] CHIKU = new String[]{
      "chiku_bounce", "chiku_taste", "chiku_flap", "chiku_spin", "chiku_peck", "chiku_sniff", "chiku_stir", "chiku_wing_shake", "chiku_tiptoe", "chiku_clap"
   };
   private static final String[] LOOPS = new String[]{"sort_items", "harvest", "smelt", "cook", "lean_side"};

   protected void method_25426() {
      String[] var1 = tA.personal("*");
      this.beginPanel(CATEGORIES.length + 4 + (var1.length > 0 ? 1 : 0), 240);

      for (gS var5 : CATEGORIES) {
         this.row(var5.label(), new class_1799(class_1802.field_8694), b -> this.field_22787.method_1507(new gR(this.entityId, var5.label(), var5.anims())));
      }

      if (var1.length > 0) {
         this.row(
            "bonfie.anim_test_screen.14",
            new class_1799(class_1802.field_8694),
            b -> this.field_22787.method_1507(new gR(this.entityId, "bonfie.anim_test_screen.14", var1))
         );
      }

      this.row("bonfie.emotion_test.title", new class_1799(class_1802.field_8575), b -> this.field_22787.method_1507(new hK(this.entityId)));
      this.row("bonfie.anim_test_sister_face.title", new class_1799(class_1802.field_8537), b -> this.field_22787.method_1507(new gP(this.entityId)));
      this.row("bonfie.anim_test_screen.12", new class_1799(class_1802.field_8694), b -> this.field_22787.method_1507(new gO(this.entityId)));
      this.row("bonfie.anim_test_screen.11", new class_1799(class_1802.field_8449), b -> this.field_22787.method_1507(new gu(this.entityId)));
   }

   public gT(int entityId) {
      super("bonfie.anim_test_screen.9", speakerName(entityId), "bonfie.anim_test_screen.10", entityId);
   }

   @Override
   protected boolean alignPanelToLeft() {
      return true;
   }
}
