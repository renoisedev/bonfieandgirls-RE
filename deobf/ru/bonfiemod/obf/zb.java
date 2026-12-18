package ru.bonfiemod.obf;

import java.lang.invoke.StringConcatFactory;
import java.util.Map;
import java.util.Set;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;

public final class zb {
   private static final Map<String, String> LOOPS = Map.ofEntries(
      Map.entry("animation.bonfie.lean_side", "animation.bonfie_overhaul.fit_lean_side"),
      Map.entry("animation.novel.crying", "animation.bonfie_overhaul.fit_loop_crying"),
      Map.entry("animation.novel.cute", "animation.bonfie_overhaul.fit_loop_cute"),
      Map.entry("animation.novel.happy", "animation.bonfie_overhaul.fit_loop_happy"),
      Map.entry("animation.novel.passionate", "animation.bonfie_overhaul.fit_loop_passionate"),
      Map.entry("animation.novel.thoughtful", "animation.bonfie_overhaul.fit_loop_thoughtful")
   );
   private static final Set<String> FIT = Set.of("eat", "kiss", "lean_side", "novel_touch_chest", "scratch_self", "sit");

   public static String rename(String anim) {
      return FIT.contains(anim) ? StringConcatFactory.makeConcatWithConstants<"makeConcatWithConstants","\u0001\u0002","_ofit">(anim) : anim;
   }

   public static String loop(String clip) {
      return LOOPS.getOrDefault(clip, clip);
   }

   public static <T extends GeoAnimatable> AnimationController<T> withClips(AnimationController<T> c) {
      return c.triggerableAnim("eat_ofit", RawAnimation.begin().thenPlay("animation.bonfie_overhaul.fit_eat"))
         .triggerableAnim("kiss_ofit", RawAnimation.begin().thenPlay("animation.bonfie_overhaul.fit_kiss"))
         .triggerableAnim("lean_side_ofit", RawAnimation.begin().thenPlay("animation.bonfie_overhaul.fit_lean_side"))
         .triggerableAnim("novel_touch_chest_ofit", RawAnimation.begin().thenPlay("animation.bonfie_overhaul.fit_novel_touch_chest"))
         .triggerableAnim("scratch_self_ofit", RawAnimation.begin().thenPlay("animation.bonfie_overhaul.fit_scratch_self"))
         .triggerableAnim("sit_ofit", RawAnimation.begin().thenPlay("animation.bonfie_overhaul.fit_sit"));
   }

   private zb() {
   }
}
