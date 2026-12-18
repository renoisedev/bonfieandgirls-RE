package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Map;
import java.util.Set;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;

public final class xD {
   private static final Map<String, String> LOOPS = Map.ofEntries(
      Map.entry("animation.bonfie.lap_sit", "animation.ari.fit_loop_lap_sit"),
      Map.entry("animation.bonfie.lap_stand", "animation.ari.fit_loop_lap_stand"),
      Map.entry("animation.bonfie.lap_hold", "animation.ari.fit_loop_lap_hold"),
      Map.entry("animation.bonfie.cook", "animation.ari.fit_loop_legacy_cook"),
      Map.entry("animation.bonfie.hand_walk", "animation.ari.fit_loop_locomotion_hand_walk"),
      Map.entry("animation.bonfie.idle_left", "animation.ari.fit_loop_locomotion_idle_left"),
      Map.entry("animation.bonfie.idle_right", "animation.ari.fit_loop_locomotion_idle_right"),
      Map.entry("animation.bonfie.lean_side", "animation.ari.fit_lean_side__ari"),
      Map.entry("animation.bonfie.lie_belly_down", "animation.ari.fit_loop_lie_belly_down"),
      Map.entry("animation.bonfie.lie_belly_kick", "animation.ari.fit_loop_lie_belly_kick"),
      Map.entry("animation.bonfie.lie_belly_up", "animation.ari.fit_loop_lie_belly_up"),
      Map.entry("animation.bonfie.move", "animation.ari.fit_loop_locomotion_move"),
      Map.entry("animation.bonfie.ride_move", "animation.ari.fit_loop_locomotion_ride_move"),
      Map.entry("animation.bonfie.ride_run", "animation.ari.fit_loop_locomotion_ride_run"),
      Map.entry("animation.bonfie.run", "animation.ari.fit_loop_locomotion_run"),
      Map.entry("animation.novel.angry", "animation.ari.fit_loop_angry"),
      Map.entry("animation.novel.crying", "animation.ari.fit_loop_crying"),
      Map.entry("animation.novel.cute", "animation.ari.fit_loop_cute"),
      Map.entry("animation.novel.flirt", "animation.ari.fit_loop_flirt"),
      Map.entry("animation.novel.happy", "animation.ari.fit_loop_happy"),
      Map.entry("animation.novel.passionate", "animation.ari.fit_loop_passionate"),
      Map.entry("animation.novel.shy", "animation.ari.fit_loop_shy"),
      Map.entry("animation.novel.surprised", "animation.ari.fit_loop_surprised"),
      Map.entry("animation.novel.thoughtful", "animation.ari.fit_loop_thoughtful")
   );
   private static final Set<String> FIT = Set.of(
      "bang",
      "belly_rub__ari",
      "blow_kiss__ari",
      "bunny_paws",
      "common_catch_butterfly__ari",
      "common_cheek_squint__ari",
      "common_hand_on_heart__ari",
      "common_hands_behind__ari",
      "common_rub_eyes__ari",
      "common_yawn__ari",
      "cook__ari",
      "cry__ari",
      "eat__ari",
      "eat_cake__ari",
      "embarrassed",
      "feed_pet__ari",
      "fix_dress__ari",
      "hand_flex__ari",
      "handshake__ari",
      "harvest__ari",
      "her_hug",
      "her_hug_final",
      "her_hug_long",
      "hit_left",
      "hit_right",
      "join_greeting",
      "join_greeting2",
      "jump",
      "kiss__ari",
      "laugh__ari",
      "lean__ari",
      "lean_side__ari",
      "look_around__ari",
      "novel_touch_chest",
      "novel_touch_hands",
      "novel_touch_legs",
      "pet__ari",
      "pet_kneel",
      "pet_kneel_long",
      "pickup_item__ari",
      "refuse__ari",
      "scratch_self",
      "shiver__ari",
      "sit",
      "smell_flower",
      "smelt__ari",
      "software",
      "sort_items__ari",
      "stargaze__ari",
      "stretch",
      "stretch2",
      "think_pose__ari",
      "throw_potion",
      "warm_hands__ari",
      "punch_attack"
   );

   public static String loop(String clip) {
      return LOOPS.getOrDefault(clip, clip);
   }

   public static String rename(String anim) {
      return FIT.contains(anim) ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_afit">(anim) : anim;
   }

   private xD() {
   }

   public static <T extends GeoAnimatable> AnimationController<T> withClips(AnimationController<T> c) {
      return c.triggerableAnim("bang_afit", RawAnimation.begin().thenPlay("animation.ari.fit_bang"))
         .triggerableAnim("belly_rub__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_belly_rub__ari"))
         .triggerableAnim("blow_kiss__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_blow_kiss__ari"))
         .triggerableAnim("bunny_paws_afit", RawAnimation.begin().thenPlay("animation.ari.fit_bunny_paws"))
         .triggerableAnim("common_catch_butterfly__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_common_catch_butterfly__ari"))
         .triggerableAnim("common_cheek_squint__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_common_cheek_squint__ari"))
         .triggerableAnim("common_hand_on_heart__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_common_hand_on_heart__ari"))
         .triggerableAnim("common_hands_behind__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_common_hands_behind__ari"))
         .triggerableAnim("common_rub_eyes__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_common_rub_eyes__ari"))
         .triggerableAnim("common_yawn__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_common_yawn__ari"))
         .triggerableAnim("cook__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_cook__ari"))
         .triggerableAnim("cry__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_cry__ari"))
         .triggerableAnim("eat__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_eat__ari"))
         .triggerableAnim("eat_cake__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_eat_cake__ari"))
         .triggerableAnim("embarrassed_afit", RawAnimation.begin().thenPlay("animation.ari.fit_embarrassed"))
         .triggerableAnim("feed_pet__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_feed_pet__ari"))
         .triggerableAnim("fix_dress__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_fix_dress__ari"))
         .triggerableAnim("hand_flex__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_hand_flex__ari"))
         .triggerableAnim("handshake__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_handshake__ari"))
         .triggerableAnim("harvest__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_harvest__ari"))
         .triggerableAnim("her_hug_afit", RawAnimation.begin().thenPlay("animation.ari.fit_her_hug"))
         .triggerableAnim("her_hug_final_afit", RawAnimation.begin().thenPlay("animation.ari.fit_her_hug_final"))
         .triggerableAnim("her_hug_long_afit", RawAnimation.begin().thenPlay("animation.ari.fit_her_hug_long"))
         .triggerableAnim("hit_left_afit", RawAnimation.begin().thenPlay("animation.ari.fit_hit_left"))
         .triggerableAnim("hit_right_afit", RawAnimation.begin().thenPlay("animation.ari.fit_hit_right"))
         .triggerableAnim("join_greeting_afit", RawAnimation.begin().thenPlay("animation.ari.fit_join_greeting"))
         .triggerableAnim("join_greeting2_afit", RawAnimation.begin().thenPlay("animation.ari.fit_join_greeting2"))
         .triggerableAnim("jump_afit", RawAnimation.begin().thenPlay("animation.ari.fit_jump"))
         .triggerableAnim("kiss__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_kiss__ari"))
         .triggerableAnim("laugh__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_laugh__ari"))
         .triggerableAnim("lean__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_lean__ari"))
         .triggerableAnim("lean_side__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_lean_side__ari"))
         .triggerableAnim("look_around__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_look_around__ari"))
         .triggerableAnim("novel_touch_chest_afit", RawAnimation.begin().thenPlay("animation.ari.fit_novel_touch_chest"))
         .triggerableAnim("novel_touch_hands_afit", RawAnimation.begin().thenPlay("animation.ari.fit_novel_touch_hands"))
         .triggerableAnim("novel_touch_legs_afit", RawAnimation.begin().thenPlay("animation.ari.fit_novel_touch_legs"))
         .triggerableAnim("pet__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_pet__ari"))
         .triggerableAnim("pet_kneel_afit", RawAnimation.begin().thenPlay("animation.ari.fit_pet_kneel"))
         .triggerableAnim("pet_kneel_long_afit", RawAnimation.begin().thenPlay("animation.ari.fit_pet_kneel_long"))
         .triggerableAnim("pickup_item__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_pickup_item__ari"))
         .triggerableAnim("refuse__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_refuse__ari"))
         .triggerableAnim("scratch_self_afit", RawAnimation.begin().thenPlay("animation.ari.fit_scratch_self"))
         .triggerableAnim("shiver__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_shiver__ari"))
         .triggerableAnim("sit_afit", RawAnimation.begin().thenPlay("animation.ari.fit_sit"))
         .triggerableAnim("smell_flower_afit", RawAnimation.begin().thenPlay("animation.ari.fit_smell_flower"))
         .triggerableAnim("smelt__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_smelt__ari"))
         .triggerableAnim("software_afit", RawAnimation.begin().thenPlay("animation.ari.fit_software"))
         .triggerableAnim("sort_items__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_sort_items__ari"))
         .triggerableAnim("stargaze__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_stargaze__ari"))
         .triggerableAnim("stretch_afit", RawAnimation.begin().thenPlay("animation.ari.fit_stretch"))
         .triggerableAnim("stretch2_afit", RawAnimation.begin().thenPlay("animation.ari.fit_stretch2"))
         .triggerableAnim("think_pose__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_think_pose__ari"))
         .triggerableAnim("throw_potion_afit", RawAnimation.begin().thenPlay("animation.ari.fit_throw_potion"))
         .triggerableAnim("warm_hands__ari_afit", RawAnimation.begin().thenPlay("animation.ari.fit_warm_hands__ari"))
         .triggerableAnim("punch_attack_afit", RawAnimation.begin().thenPlay("animation.ari.fit_hit_right"));
   }
}
