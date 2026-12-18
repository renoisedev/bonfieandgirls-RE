package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Map;
import java.util.Set;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;

public final class zo {
   private static final Map<String, String> LOOPS = Map.ofEntries(
      Map.entry("animation.bonfie.lap_sit", "animation.siera.fit_loop_lap_sit"),
      Map.entry("animation.bonfie.lap_stand", "animation.siera.fit_loop_lap_stand"),
      Map.entry("animation.bonfie.lap_hold", "animation.siera.fit_loop_lap_hold"),
      Map.entry("animation.bonfie.hand_walk", "animation.siera.fit_loop_locomotion_hand_walk"),
      Map.entry("animation.bonfie.idle_left", "animation.siera.fit_loop_locomotion_idle_left"),
      Map.entry("animation.bonfie.idle_right", "animation.siera.fit_loop_locomotion_idle_right"),
      Map.entry("animation.bonfie.lean_side", "animation.siera.fit_lean_side__siera"),
      Map.entry("animation.bonfie.lie_belly_down", "animation.siera.fit_loop_lie_belly_down"),
      Map.entry("animation.bonfie.lie_belly_kick", "animation.siera.fit_loop_lie_belly_kick"),
      Map.entry("animation.bonfie.lie_belly_up", "animation.siera.fit_loop_lie_belly_up"),
      Map.entry("animation.bonfie.move", "animation.siera.fit_loop_locomotion_move"),
      Map.entry("animation.bonfie.ride_move", "animation.siera.fit_loop_locomotion_ride_move"),
      Map.entry("animation.bonfie.ride_run", "animation.siera.fit_loop_locomotion_ride_run"),
      Map.entry("animation.bonfie.run", "animation.siera.fit_loop_locomotion_run"),
      Map.entry("animation.novel.angry", "animation.siera.fit_loop_angry"),
      Map.entry("animation.novel.crying", "animation.siera.fit_loop_crying"),
      Map.entry("animation.novel.cute", "animation.siera.fit_loop_cute"),
      Map.entry("animation.novel.flirt", "animation.siera.fit_loop_flirt"),
      Map.entry("animation.novel.happy", "animation.siera.fit_loop_happy"),
      Map.entry("animation.novel.passionate", "animation.siera.fit_loop_passionate"),
      Map.entry("animation.novel.sad", "animation.siera.fit_loop_sad"),
      Map.entry("animation.novel.shy", "animation.siera.fit_loop_shy"),
      Map.entry("animation.novel.surprised", "animation.siera.fit_loop_surprised"),
      Map.entry("animation.novel.thoughtful", "animation.siera.fit_loop_thoughtful")
   );
   private static final Set<String> FIT = Set.of(
      "bang",
      "belly_rub__siera",
      "blow_kiss__siera",
      "bunny_paws",
      "common_catch_butterfly__siera",
      "common_hand_on_heart__siera",
      "common_hands_behind__siera",
      "common_pat_pockets__siera",
      "common_rub_eyes__siera",
      "common_shade_eyes__siera",
      "common_yawn__siera",
      "cook__siera",
      "cry__siera",
      "eat__siera",
      "eat_cake__siera",
      "embarrassed",
      "feed_pet__siera",
      "fix_dress__siera",
      "fix_hair__siera",
      "hand_flex__siera",
      "handshake__siera",
      "harvest__siera",
      "her_hug",
      "her_hug_final",
      "her_hug_long",
      "join_greeting",
      "join_greeting2",
      "jump",
      "kiss__siera",
      "laugh__siera",
      "lean__siera",
      "lean_side__siera",
      "look_around__siera",
      "novel_touch_body",
      "novel_touch_chest",
      "novel_touch_hands",
      "novel_touch_legs",
      "pet_kneel",
      "pet_kneel_long",
      "pickup_item__siera",
      "refuse__siera",
      "scratch_self",
      "shiver__siera",
      "siera_heart",
      "siera_reassure",
      "siera_resolve",
      "sit",
      "smell_flower",
      "smelt__siera",
      "software",
      "sort_items__siera",
      "stargaze__siera",
      "stretch2",
      "think_pose__siera",
      "throw_potion",
      "warm_hands__siera",
      "wave",
      "wink__siera"
   );

   public static <T extends GeoAnimatable> AnimationController<T> withClips(AnimationController<T> c) {
      return c.triggerableAnim("bang_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_bang"))
         .triggerableAnim("belly_rub__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_belly_rub__siera"))
         .triggerableAnim("blow_kiss__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_blow_kiss__siera"))
         .triggerableAnim("bunny_paws_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_bunny_paws"))
         .triggerableAnim("common_catch_butterfly__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_common_catch_butterfly__siera"))
         .triggerableAnim("common_hand_on_heart__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_common_hand_on_heart__siera"))
         .triggerableAnim("common_hands_behind__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_common_hands_behind__siera"))
         .triggerableAnim("common_pat_pockets__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_common_pat_pockets__siera"))
         .triggerableAnim("common_rub_eyes__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_common_rub_eyes__siera"))
         .triggerableAnim("common_shade_eyes__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_common_shade_eyes__siera"))
         .triggerableAnim("common_yawn__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_common_yawn__siera"))
         .triggerableAnim("cook__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_cook__siera"))
         .triggerableAnim("cry__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_cry__siera"))
         .triggerableAnim("eat__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_eat__siera"))
         .triggerableAnim("eat_cake__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_eat_cake__siera"))
         .triggerableAnim("embarrassed_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_embarrassed"))
         .triggerableAnim("feed_pet__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_feed_pet__siera"))
         .triggerableAnim("fix_dress__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_fix_dress__siera"))
         .triggerableAnim("fix_hair__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_fix_hair__siera"))
         .triggerableAnim("hand_flex__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_hand_flex__siera"))
         .triggerableAnim("handshake__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_handshake__siera"))
         .triggerableAnim("harvest__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_harvest__siera"))
         .triggerableAnim("her_hug_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_her_hug"))
         .triggerableAnim("her_hug_final_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_her_hug_final"))
         .triggerableAnim("her_hug_long_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_her_hug_long"))
         .triggerableAnim("join_greeting_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_join_greeting"))
         .triggerableAnim("join_greeting2_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_join_greeting2"))
         .triggerableAnim("jump_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_jump"))
         .triggerableAnim("kiss__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_kiss__siera"))
         .triggerableAnim("laugh__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_laugh__siera"))
         .triggerableAnim("lean__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_lean__siera"))
         .triggerableAnim("lean_side__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_lean_side__siera"))
         .triggerableAnim("look_around__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_look_around__siera"))
         .triggerableAnim("novel_touch_body_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_novel_touch_body"))
         .triggerableAnim("novel_touch_chest_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_novel_touch_chest"))
         .triggerableAnim("novel_touch_hands_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_novel_touch_hands"))
         .triggerableAnim("novel_touch_legs_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_novel_touch_legs"))
         .triggerableAnim("pet_kneel_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_pet_kneel"))
         .triggerableAnim("pet_kneel_long_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_pet_kneel_long"))
         .triggerableAnim("pickup_item__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_pickup_item__siera"))
         .triggerableAnim("refuse__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_refuse__siera"))
         .triggerableAnim("scratch_self_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_scratch_self"))
         .triggerableAnim("shiver__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_shiver__siera"))
         .triggerableAnim("siera_heart_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_siera_heart"))
         .triggerableAnim("siera_reassure_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_siera_reassure"))
         .triggerableAnim("siera_resolve_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_siera_resolve"))
         .triggerableAnim("sit_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_sit"))
         .triggerableAnim("smell_flower_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_smell_flower"))
         .triggerableAnim("smelt__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_smelt__siera"))
         .triggerableAnim("software_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_software"))
         .triggerableAnim("sort_items__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_sort_items__siera"))
         .triggerableAnim("stargaze__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_stargaze__siera"))
         .triggerableAnim("stretch2_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_stretch2"))
         .triggerableAnim("think_pose__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_think_pose__siera"))
         .triggerableAnim("throw_potion_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_throw_potion"))
         .triggerableAnim("warm_hands__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_warm_hands__siera"))
         .triggerableAnim("wave_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_wave"))
         .triggerableAnim("wink__siera_sfit", RawAnimation.begin().thenPlay("animation.siera.fit_wink__siera"));
   }

   public static String loop(String clip) {
      return LOOPS.getOrDefault(clip, clip);
   }

   public static String rename(String anim) {
      return FIT.contains(anim) ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_sfit">(anim) : anim;
   }

   private zo() {
   }
}
