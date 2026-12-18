package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Map;
import java.util.Set;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;

public final class zK {
   private static final Set<String> FIT = Set.of("bunny_paws", "eat_cake", "lean_side", "novel_touch_chest", "think_pose");
   private static final Map<String, String> LOOPS = Map.ofEntries(
      Map.entry("animation.bonfie.lean_side", "animation.tangle.fit_lean_side"),
      Map.entry("animation.novel.flirt", "animation.tangle.fit_loop_flirt"),
      Map.entry("animation.novel.happy", "animation.tangle.fit_loop_happy"),
      Map.entry("animation.novel.passionate", "animation.tangle.fit_loop_passionate"),
      Map.entry("animation.novel.shy", "animation.tangle.fit_loop_shy"),
      Map.entry("animation.novel.surprised", "animation.tangle.fit_loop_surprised")
   );

   public static String loop(String clip) {
      return LOOPS.getOrDefault(clip, clip);
   }

   private zK() {
   }

   public static <T extends GeoAnimatable> AnimationController<T> withClips(AnimationController<T> c) {
      return c.triggerableAnim("bunny_paws_tfit", RawAnimation.begin().thenPlay("animation.tangle.fit_bunny_paws"))
         .triggerableAnim("eat_cake_tfit", RawAnimation.begin().thenPlay("animation.tangle.fit_eat_cake"))
         .triggerableAnim("lean_side_tfit", RawAnimation.begin().thenPlay("animation.tangle.fit_lean_side"))
         .triggerableAnim("novel_touch_chest_tfit", RawAnimation.begin().thenPlay("animation.tangle.fit_novel_touch_chest"))
         .triggerableAnim("think_pose_tfit", RawAnimation.begin().thenPlay("animation.tangle.fit_think_pose"));
   }

   public static String rename(String anim) {
      return FIT.contains(anim) ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_tfit">(anim) : anim;
   }
}
